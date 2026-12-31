package br.com.reboque.entity;

import br.com.reboque.enums.StatusLocacao;
import br.com.reboque.enums.StatusReboque;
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
@Entity
@Table(name= "tb_locacoes")
public class Locacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private LocalDate dataInicio;
    @Column(nullable = false)
    private LocalDate dataFim;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valorDiaria;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valorTotal;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reboque_id", nullable = false)
    private Reboque reboque;
    @Column(length = 500)
    private String observacoes;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public StatusLocacao status;

    @PrePersist
    public void prePersist() {
        if (this.status == null) {
            this.status = StatusLocacao.AGENDADA;
        }
    }

    public void iniciar() {
        if (this.status != StatusLocacao.AGENDADA) {
            throw new IllegalStateException("Apenas locações agendadas podem ser iniciadas.");
        }
        this.status = StatusLocacao.EM_ANDAMENTO;
    }

    public void finalizar() {
        if (this.status != StatusLocacao.EM_ANDAMENTO) {
            throw new IllegalStateException("Apenas locações em andamento podem ser finalizadas.");
        }
        this.status = StatusLocacao.FINALIZADA;
    }

    public void cancelar() {
        if (this.status == StatusLocacao.FINALIZADA || this.status == StatusLocacao.CANCELADA) {
            throw new IllegalStateException("Não é possível cancelar uma locação já finalizada ou cancelada.");
        }
        this.status = StatusLocacao.CANCELADA;
    }

}
