package br.com.reboque.service;


import br.com.reboque.dto.ReboqueAtualizadoDto;
import br.com.reboque.dto.ReboqueDto;
import br.com.reboque.dto.ReboqueResponseDto;
import br.com.reboque.entity.Reboque;
import br.com.reboque.enums.StatusReboque;
import br.com.reboque.exceptions.ReboqueNaoEncontradoException;
import br.com.reboque.exceptions.RecursoDuplicadoException;
import br.com.reboque.repository.ClienteRepository;
import br.com.reboque.repository.ReboqueRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReboqueService {

    private final ModelMapper modelMapper;
    private final ReboqueRepository reboqueRepository;

    @Transactional
    public ReboqueResponseDto salvarReboque(ReboqueDto reboqueDto){
        var reboque = modelMapper.map(reboqueDto, Reboque.class);
        if (reboque.getPlaca() != null && !reboque.getPlaca().isBlank()) {
            reboque.setPlaca(reboque.getPlaca().trim().toUpperCase());
            if (reboqueRepository.existsByPlaca(reboque.getPlaca())) {
                throw new RecursoDuplicadoException("Placa já cadastrada.");
            }
        }

        reboque.setStatus(StatusReboque.DISPONIVEL); // sempre nasce livre
        var novoReboque = reboqueRepository.save(reboque);
        return modelMapper.map(novoReboque,ReboqueResponseDto.class);
    }

    /*

    public void enviarParaManutencao() {
        if (this.status != StatusReboque.DISPONIVEL) {
            throw new IllegalStateException(
                    "Apenas reboques disponíveis podem ir para manutenção."
            );
        }
        this.status = StatusReboque.EM_MANUTENCAO;
    }

    public void finalizarManutencao() {
        if (this.status != StatusReboque.EM_MANUTENCAO) {
            throw new IllegalStateException(
                    "O reboque não está em manutenção."
            );
        }
        this.status = StatusReboque.DISPONIVEL;
    }


     */

    @Transactional(readOnly = true)
    public ReboqueResponseDto buscarPorId(Long id) {
        var reboque = buscarOuLancarExcecao(id);
        return modelMapper.map(reboque, ReboqueResponseDto.class);
    }

    @Transactional(readOnly = true)
    public Page<ReboqueResponseDto> listarDisponiveis(Pageable pageable) {
        return reboqueRepository.findAllByStatus(StatusReboque.DISPONIVEL, pageable)
                .map(reboque -> modelMapper.map(reboque, ReboqueResponseDto.class));
    }

    @Transactional
    public ReboqueResponseDto atualizarReboque(Long id, ReboqueAtualizadoDto dto) {
        var reboque = buscarOuLancarExcecao(id);

        if (dto.getPlaca() != null && !dto.getPlaca().isBlank()) {
            String placaNormalizada = dto.getPlaca().trim().toUpperCase();
            if (reboqueRepository.existsByPlacaAndIdNot(placaNormalizada, id)) {
                throw new RecursoDuplicadoException("Placa já cadastrada.");
            }
            dto.setPlaca(placaNormalizada);
        }

        modelMapper.map(dto, reboque);
        return modelMapper.map(reboque, ReboqueResponseDto.class);
    }

    private Reboque buscarOuLancarExcecao(Long id) {
        return reboqueRepository.findById(id)
                .orElseThrow(() -> new ReboqueNaoEncontradoException("Reboque não encontrado."));
    }

    @Transactional(readOnly = true)
    public Page<ReboqueResponseDto> listarPorStatus(StatusReboque status, Pageable pageable) {
        return reboqueRepository.findAllByStatus(status, pageable)
                .map(reboque -> modelMapper.map(reboque, ReboqueResponseDto.class));
    }

    @Transactional
    public void excluirReboque(Long id) {
        var reboque = buscarOuLancarExcecao(id);

        if (reboque.getStatus() == StatusReboque.ALUGADO) {
            throw new IllegalStateException("Não é possível excluir um reboque alugado.");
        }

        reboqueRepository.delete(reboque);
    }

    @Transactional(readOnly = true)
    public Page<ReboqueResponseDto> listarTodos(Pageable pageable) {
        return reboqueRepository.findAll(pageable)
                .map(reboque -> modelMapper.map(reboque, ReboqueResponseDto.class));
    }
}
