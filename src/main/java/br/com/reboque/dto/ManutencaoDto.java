package br.com.reboque.dto;

import br.com.reboque.entity.Reboque;
import br.com.reboque.enums.StatusManutencao;
import br.com.reboque.enums.TipoManutencao;
import jakarta.persistence.*;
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
public class ManutencaoDto {

    private Long id;

    private String descricao;

    private TipoManutencao tipo;

    private LocalDate dataInicio;

    private LocalDate dataConclusao;

    private BigDecimal valor;

    private StatusManutencao status;

    private String observacoes;

    private Reboque reboque;
}
