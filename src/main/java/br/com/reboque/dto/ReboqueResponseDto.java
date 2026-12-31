package br.com.reboque.dto;

import br.com.reboque.enums.StatusReboque;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReboqueResponseDto {

        private Long id;
        private BigDecimal capacidadeCarga;
        private BigDecimal comprimento;
        private BigDecimal largura;
        private BigDecimal altura;
        private String placa;
        private BigDecimal valorDiaria;
        private StatusReboque status;
        private String observacoes;

}
