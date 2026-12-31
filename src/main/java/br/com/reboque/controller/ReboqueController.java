package br.com.reboque.controller;

import br.com.reboque.dto.ReboqueAtualizadoDto;
import br.com.reboque.dto.ReboqueDto;

import br.com.reboque.enums.StatusReboque;
import br.com.reboque.service.ReboqueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/reboques")
@RequiredArgsConstructor
public class ReboqueController {


    private final ReboqueService reboqueService;


    @PostMapping
    public ResponseEntity<ReboqueDto> salvarReboque(@RequestBody ReboqueDto reboqueDto) {
        var reboque = reboqueService.salvarReboque(reboqueDto);
        var uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(reboque.getId()).toUri();
        return ResponseEntity.created(uri).body(reboque);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReboqueDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(reboqueService.buscarPorId(id));
    }

    @GetMapping("/disponiveis")
    public ResponseEntity<Page<ReboqueDto>> listarDisponiveis(Pageable pageable) {
        return ResponseEntity.ok(reboqueService.listarDisponiveis(pageable));
    }

    @GetMapping
    public ResponseEntity<Page<ReboqueDto>> listarPorStatus(
            @RequestParam(required = false) StatusReboque status,
            Pageable pageable) {
        if (status != null) {
            return ResponseEntity.ok(reboqueService.listarPorStatus(status, pageable));
        }
        return ResponseEntity.ok(reboqueService.listarTodos(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReboqueDto> atualizarReboque(
            @PathVariable Long id,
            @RequestBody @Valid ReboqueAtualizadoDto dto) {
        return ResponseEntity.ok(reboqueService.atualizarReboque(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirReboque(@PathVariable Long id) {
        reboqueService.excluirReboque(id);
        return ResponseEntity.noContent().build();
    }
}
