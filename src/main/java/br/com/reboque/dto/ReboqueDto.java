package br.com.reboque.dto;


import br.com.reboque.entity.Cliente;
import br.com.reboque.entity.Manutencao;
import br.com.reboque.enums.StatusReboque;
import jakarta.persistence.*;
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

    private Long id;

    private BigDecimal capacidadeCarga;

    private BigDecimal comprimento;

    private BigDecimal largura;

    private BigDecimal altura;

    private String placa;

    private BigDecimal valorDiaria;

    private StatusReboque status;

    private String observacoes;

    private List<ManutencaoDto> manutencoes = new ArrayList<>();
}
