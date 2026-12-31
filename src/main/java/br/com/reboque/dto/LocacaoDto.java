package br.com.reboque.dto;

import br.com.reboque.entity.Cliente;
import br.com.reboque.entity.Reboque;
import br.com.reboque.enums.StatusLocacao;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LocacaoDto {

    @NotNull(message = "A data de início é obrigatória.")
    private LocalDate dataInicio;

    @NotNull(message = "A data de fim é obrigatória.")
    private LocalDate dataFim;

    @NotNull(message = "O ID do cliente é obrigatório.")
    private Long clienteId;

    @NotNull(message = "O ID do reboque é obrigatório.")
    private Long reboqueId;

    @Size(max = 500, message = "Observações deve ter no máximo 500 caracteres.")
    private String observacoes;
}
