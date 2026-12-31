package br.com.reboque.service;


import br.com.reboque.dto.LocacaoDto;
import br.com.reboque.dto.LocacaoResponseDto;
import br.com.reboque.entity.Locacao;
import br.com.reboque.exceptions.ClienteNaoEncontradoException;
import br.com.reboque.exceptions.LocacaoNaoEncontradaException;
import br.com.reboque.exceptions.ReboqueNaoEncontradoException;
import br.com.reboque.repository.ClienteRepository;
import br.com.reboque.repository.LocacaoRepository;
import br.com.reboque.repository.ReboqueRepository;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class LocacaoService {
    private final LocacaoRepository locacaoRepository;
    private final ClienteRepository clienteRepository;
    private final ReboqueRepository reboqueRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public LocacaoResponseDto criarLocacao(LocacaoDto dto) {
        validarPeriodo(dto);

        var cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado."));

        if (Boolean.FALSE.equals(cliente.getAtivo())) {
            throw new IllegalStateException("Não é possível criar locação para um cliente inativo.");
        }

        var reboque = reboqueRepository.findById(dto.getReboqueId())
                .orElseThrow(() -> new ReboqueNaoEncontradoException("Reboque não encontrado."));

        // Chama a regra de domínio que você já colocou no Reboque
        // (garante que está DISPONIVEL e muda para ALUGADO)
        reboque.alugar();

        long dias = ChronoUnit.DAYS.between(dto.getDataInicio(), dto.getDataFim());
        if (dias == 0) {
            dias = 1; // cobra no mínimo 1 diária se retirada e devolução forem no mesmo dia
        }

        BigDecimal valorDiaria = reboque.getValorDiaria();
        BigDecimal valorTotal = valorDiaria.multiply(BigDecimal.valueOf(dias));

        var locacao = new Locacao();
        locacao.setDataInicio(dto.getDataInicio());
        locacao.setDataFim(dto.getDataFim());
        locacao.setValorDiaria(valorDiaria);
        locacao.setValorTotal(valorTotal);
        locacao.setCliente(cliente);
        locacao.setReboque(reboque);
        locacao.setObservacoes(dto.getObservacoes());

        var salva = locacaoRepository.save(locacao);
        return modelMapper.map(salva, LocacaoResponseDto.class);
    }

    @Transactional(readOnly = true)
    public LocacaoResponseDto buscarPorId(Long id) {
        var locacao = buscarOuLancarExcecao(id);
        return modelMapper.map(locacao, LocacaoResponseDto.class);
    }

    @Transactional(readOnly = true)
    public Page<LocacaoDto> listarTodas(Pageable pageable) {
        return locacaoRepository.findAll(pageable)
                .map(locacao -> modelMapper.map(locacao, LocacaoDto.class));
    }

    @Transactional
    public LocacaoDto finalizarLocacao(Long id) {
        var locacao = buscarOuLancarExcecao(id);

        // Chama a regra de domínio no Reboque (muda de ALUGADO para DISPONIVEL)
        locacao.getReboque().devolver();

        // Se a sua entidade Locacao tiver um status (ex.: ATIVA / FINALIZADA), atualize aqui:
        locacao.finalizar();

        return modelMapper.map(locacao, LocacaoDto.class);
    }

    private void validarPeriodo(LocacaoDto dto) {
        if (dto.getDataFim().isBefore(dto.getDataInicio())) {
            throw new IllegalArgumentException("A data de fim não pode ser anterior à data de início.");
        }
    }

    private Locacao buscarOuLancarExcecao(Long id) {
        return locacaoRepository.findById(id)
                .orElseThrow(() -> new LocacaoNaoEncontradaException("Locação não encontrada."));
    }

}
