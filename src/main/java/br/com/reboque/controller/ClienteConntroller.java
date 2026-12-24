package br.com.reboque.controller;


import br.com.reboque.dto.ClienteAtualizadoDto;
import br.com.reboque.dto.ClienteDto;
import br.com.reboque.dto.ClienteResponseDto;
import br.com.reboque.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteConntroller {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ClienteResponseDto>salvarCliente(@RequestBody ClienteDto clienteDto){
        var cliente = clienteService.salvarCliente(clienteDto);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(cliente.getId()).toUri();
        return ResponseEntity.created(uri).body(cliente);
    }

    @GetMapping
    public ResponseEntity<Page<ClienteResponseDto>>listarClientes(Pageable pageable){
        Page<ClienteResponseDto> clietes = clienteService.listarClietes(pageable);
        return ResponseEntity.ok(clietes);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDto>buscarClietePorId(@PathVariable Long id){
        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDto>atualizarCliente(@PathVariable Long id,
                                                              @RequestBody ClienteAtualizadoDto clienteDto){
        return ResponseEntity.ok(clienteService.atualizarCliente(id, clienteDto));
    }

    @GetMapping("/rg")
    public ResponseEntity<ClienteResponseDto>buscarPorRg(@RequestParam String rg){
        return ResponseEntity.ok(clienteService.buscarPorRg(rg));
    }


    @PatchMapping("/{id}/desativar")
    public ResponseEntity<Void>desativarCliente(@PathVariable Long id){
        clienteService.desativarCliente(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/ativar")
    public ResponseEntity<Void> ativarCliente(@PathVariable Long id) {
        clienteService.ativarCliente(id);
        return ResponseEntity.noContent().build();
    }
}
