package br.com.reboque.exceptions;

import br.com.reboque.dto.MensagemDeErro;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoDuplicadoException.class)
    public ResponseEntity<Map<String, String>> tratarDuplicidade(
            RecursoDuplicadoException ex) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(Map.of("erro", ex.getMessage()));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> tratarIntegridade(
            DataIntegrityViolationException ex) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(Map.of(
                        "erro",
                        "Não foi possível cadastrar o registro devido a uma violação de integridade dos dados."
                ));
    }

    @ExceptionHandler(ClientenaoEncontradoException.class)
    public ResponseEntity<MensagemDeErro>clienteNaoEncontrado(){
        var mensagem = new MensagemDeErro(HttpStatus.NOT_FOUND,"Cliente não encontrado.");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(mensagem);
    }

    @ExceptionHandler(ClienteJaInativoException.class)
    public ResponseEntity<MensagemDeErro>clienteJaInativo(){
    var mensagem = new MensagemDeErro(HttpStatus.CONFLICT,"Este cliente já está inativo.");
    return ResponseEntity.status(HttpStatus.CONFLICT).body(mensagem);
    }

    @ExceptionHandler(ClienteJaAtivoException.class)
    public ResponseEntity<MensagemDeErro>clienteJaAtivo(){
        var mensagem = new MensagemDeErro(HttpStatus.CONFLICT,"Este cliente já está ativo.");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(mensagem);
    }
}
