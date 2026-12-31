package br.com.reboque.controller;

import br.com.reboque.dto.ReboqueAtualizadoDto;
import br.com.reboque.dto.ReboqueDto;

import br.com.reboque.dto.ReboqueResponseDto;
import br.com.reboque.enums.StatusReboque;
import br.com.reboque.service.ReboqueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/reboques")
@RequiredArgsConstructor
public class ReboqueController {


    private final ReboqueService reboqueService;


    @PostMapping
    public ResponseEntity<ReboqueResponseDto> salvarReboque(@RequestBody ReboqueDto reboqueDto) {
     return ResponseEntity.status(HttpStatus.CREATED).body(reboqueService.salvarReboque(reboqueDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReboqueResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(reboqueService.buscarPorId(id));
    }

    @GetMapping("/disponiveis")
    public ResponseEntity<Page<ReboqueResponseDto>> listarDisponiveis(Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(reboqueService.listarDisponiveis(pageable));
    }

    @GetMapping
    public ResponseEntity<Page<ReboqueResponseDto>> listarPorStatus(
            @RequestParam(required = false) StatusReboque status,
            Pageable pageable) {
        if (status != null) {
            return ResponseEntity.status(HttpStatus.OK).body(reboqueService.listarPorStatus(status,pageable));
        }
        return ResponseEntity.status(HttpStatus.OK).body(reboqueService.listarTodos(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReboqueResponseDto> atualizarReboque(
            @PathVariable Long id,
            @RequestBody @Valid ReboqueAtualizadoDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(reboqueService.atualizarReboque(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirReboque(@PathVariable Long id) {
        reboqueService.excluirReboque(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
