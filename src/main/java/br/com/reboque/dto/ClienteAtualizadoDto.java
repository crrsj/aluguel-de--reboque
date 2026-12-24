package br.com.reboque.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClienteAtualizadoDto {
    private Long id;

    private LocalDateTime dataCadastro;

    private String nome;

    private String telefone;

    private String rg;
}
