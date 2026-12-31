package br.com.reboque.service;

import br.com.reboque.dto.ClienteAtualizadoDto;
import br.com.reboque.dto.ClienteDto;
import br.com.reboque.dto.ClienteResponseDto;
import br.com.reboque.entity.Cliente;
import br.com.reboque.exceptions.ClienteJaAtivoException;
import br.com.reboque.exceptions.ClienteJaInativoException;
import br.com.reboque.exceptions.ClientenaoEncontradoException;
import br.com.reboque.exceptions.RecursoDuplicadoException;
import br.com.reboque.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public ClienteResponseDto salvarCliente(ClienteDto clienteDto){
        var cliente = modelMapper.map(clienteDto, Cliente.class);
        cliente.setTelefone(cliente.getTelefone().replaceAll("\\D", ""));
        if (clienteRepository.existsByTelefone(cliente.getTelefone())) {
            throw new RecursoDuplicadoException(
                    "Telefone já cadastrado."
            );
        }

        if (clienteRepository.existsByRg(cliente.getRg())) {
            throw new RecursoDuplicadoException(
                    "RG já cadastrado."
            );
        }
        cliente.setAtivo(true);
        var novoCliente = clienteRepository.save(cliente);
        return modelMapper.map(novoCliente,ClienteResponseDto.class);
    }

    private Cliente buscarClienteAtivoOuLancarExcecao(Long id) {
        return clienteRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new ClientenaoEncontradoException(
                        "Cliente ativo não encontrado."
                ));
    }
    @Transactional(readOnly = true)
    public ClienteResponseDto buscarPorId(Long id){
        var cliente = clienteRepository.findByIdAndAtivoTrue(id).orElseThrow(
                ()->new ClientenaoEncontradoException(
                        "Este cliente não foi encontrado !"
                ));
        return modelMapper.map(cliente,ClienteResponseDto.class);
    }

    @Transactional
    public ClienteResponseDto atualizarCliente(Long id, ClienteAtualizadoDto clienteDto){
        var cliente =buscarClienteAtivoOuLancarExcecao(id);
        modelMapper.map(clienteDto,cliente);
        return modelMapper.map(cliente, ClienteResponseDto.class);
    }

    @Transactional(readOnly = true)
    public ClienteResponseDto buscarPorRg(String rg){
        var cliente = clienteRepository.findByRgAndAtivoTrue(rg).orElseThrow(
                ()-> new ClientenaoEncontradoException(
                        "Este cliente ão foi encontrado !"
                ));
        return modelMapper.map(cliente, ClienteResponseDto.class);
    }



    @Transactional(readOnly = true)
    public Page<ClienteResponseDto>listarClietes(Pageable pageable){
        return clienteRepository.findAllByAtivoTrue(pageable).map(cliente ->
                modelMapper.map(cliente,ClienteResponseDto.class));
    }

    @Transactional
    public void desativarCliente(Long id) {
        var cliente = buscarClienteAtivoOuLancarExcecao(id);

        if (Boolean.FALSE.equals(cliente.getAtivo())) {
            throw new ClienteJaInativoException(
                    "Este cliente já está inativo."
            );
        }

        cliente.desativarCliente();
    }

    @Transactional
    public void ativarCliente(Long id) {
        var cliente = buscarOuLancarExcessao(id);

        if (Boolean.TRUE.equals(cliente.getAtivo())) {
            throw new ClienteJaAtivoException(
                    "Este cliente já está ativo."
            );
        }

        cliente.ativarCliente();
    }

    private Cliente buscarOuLancarExcessao(Long id) {
        return clienteRepository.findById(id).orElseThrow(
                ()-> new ClientenaoEncontradoException(
                        "Este cliente não foi encontrado !"
                ));
    }
}
