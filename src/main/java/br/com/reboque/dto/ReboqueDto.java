package br.com.reboque.dto;


import br.com.reboque.entity.Cliente;
import br.com.reboque.entity.Manutencao;
import br.com.reboque.enums.StatusReboque;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReboqueDto {
    @NotNull(message = "A capacidade de carga é obrigatória.")
    @DecimalMin(value = "0.01", message = "A capacidade de carga deve ser maior que zero.")
    private BigDecimal capacidadeCarga;

    @Positive(message = "O comprimento deve ser maior que zero.")
    private BigDecimal comprimento;

    @Positive(message = "A largura deve ser maior que zero.")
    private BigDecimal largura;

    @Positive(message = "A altura deve ser maior que zero.")
    private BigDecimal altura;

    @NotBlank(message = "A placa é obrigatória.")
    @Pattern(
            regexp = "^[A-Z]{3}-?[0-9][A-Z0-9][0-9]{2}$",
            message = "Placa inválida. Use o padrão antigo (ABC-1234) ou Mercosul (ABC1D23)."
    )
    private String placa;

    @NotNull(message = "O valor da diária é obrigatório.")
    @DecimalMin(value = "0.01", message = "O valor da diária deve ser maior que zero.")
    private BigDecimal valorDiaria;

    @Size(max = 500, message = "Observações deve ter no máximo 500 caracteres.")
    private String observacoes;
}
