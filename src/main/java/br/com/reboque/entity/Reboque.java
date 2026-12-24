package br.com.reboque.entity;

import br.com.reboque.enums.StatusReboque;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@Entity
@Table(name = "tb_reboques")
@AllArgsConstructor
@NoArgsConstructor
public class Reboque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal capacidadeCarga;
    @Column(precision = 5, scale = 2)
    private BigDecimal comprimento;
    @Column(precision = 5, scale = 2)
    private BigDecimal largura;
    @Column(precision = 5, scale = 2)
    private BigDecimal altura;
    @Column(unique = true)
    private String placa;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valorDiaria;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusReboque status;
    @Column(length = 500)
    private String observacoes;
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
    @OneToMany(mappedBy = "reboque")
    private List<Manutencao> manutencoes = new ArrayList<>();

    public void alugar() {
        if (this.status != StatusReboque.DISPONIVEL) {
            throw new IllegalStateException(
                    "Reboque não está disponível para aluguel."
            );
        }

        this.status = StatusReboque.ALUGADO;
    }

    public void devolver() {
        if (this.status != StatusReboque.ALUGADO) {
            throw new IllegalStateException(
                    "Reboque não está alugado."
            );
        }

        this.status = StatusReboque.DISPONIVEL;
    }
}