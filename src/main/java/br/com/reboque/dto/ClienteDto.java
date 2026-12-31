package br.com.reboque.dto;

import br.com.reboque.entity.Locacao;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
public class ClienteDto {
    @NotBlank(message = "O nome é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
    private String nome;

    @NotBlank(message = "O telefone é obrigatório.")
    @Pattern(
            regexp = "^\\d{10,11}$",
            message = "Informe o telefone com DDD, contendo 10 ou 11 números."
    )
    private String telefone;

    @NotBlank(message = "O RG é obrigatório.")
    @Pattern(
            regexp = "^[0-9]{7,10}[0-9Xx]$",
            message = "RG inválido. Informe entre 8 e 11 caracteres (apenas números, ou terminando com X)."
    )
    private String rg;

}
