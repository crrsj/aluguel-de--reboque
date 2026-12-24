package br.com.reboque.dto;

import br.com.reboque.entity.Locacao;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClienteResponseDto {


    private Long id;

    private LocalDateTime dataCadastro;

    private String nome;

    private String telefone;

    private Boolean ativo = true;

    private List<Locacao> locacoes = new ArrayList<>();
}
