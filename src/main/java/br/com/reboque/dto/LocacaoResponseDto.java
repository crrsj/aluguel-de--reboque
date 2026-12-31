package br.com.reboque.dto;

import br.com.reboque.enums.StatusLocacao;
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
public class LocacaoResponseDto {
    private Long id;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private BigDecimal valorDiaria;
    private BigDecimal valorTotal;
    private StatusLocacao status;
    private String statusDescricao;
    private String observacoes;

    private Long clienteId;
    private String clienteNome;

    private Long reboqueId;
    private String reboquePlaca;
}
