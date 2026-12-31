package br.com.reboque.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReboqueAtualizadoDto {

    @Positive(message = "Capacidade de carga deve ser maior que zero.")
    private BigDecimal capacidadeCarga;

    @Positive(message = "Comprimento deve ser maior que zero.")
    private BigDecimal comprimento;

    @Positive(message = "Largura deve ser maior que zero.")
    private BigDecimal largura;

    @Positive(message = "Altura deve ser maior que zero.")
    private BigDecimal altura;

    @Size(min = 7, max = 8, message = "Placa inválida.")
    private String placa;

    @Positive(message = "Valor da diária deve ser maior que zero.")
    private BigDecimal valorDiaria;

    @Size(max = 500, message = "Observações deve ter no máximo 500 caracteres.")
    private String observacoes;



}
