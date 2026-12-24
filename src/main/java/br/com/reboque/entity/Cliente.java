package br.com.reboque.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.engine.internal.Cascade;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_clientes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, updatable = false)
    private LocalDateTime dataCadastro;
    @Column(nullable = false)
    @Size(min = 3, max = 100)
    private String nome;
    @Pattern(
            regexp = "^\\d{10,11}$",
            message = "Informe o telefone com DDD, contendo 10 ou 11 números."
    )
    @Column(nullable = false,unique = true, length = 11)
    private String telefone;
    @Column(nullable = false,unique = true)
    @Pattern(
            regexp = "^[0-9]{7,10}[0-9Xx]$",
            message = "RG inválido. Informe entre 8 e 11 caracteres (apenas números, ou terminando com X).")
    private String rg;
    @Column(nullable = false)
    private Boolean ativo = true;
    @OneToMany(mappedBy = "cliente")
    private List<Locacao> locacoes = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        this.dataCadastro = LocalDateTime.now();
    }

    public void ativarCliente(){
        this.ativo = true;
    }

    public void desativarCliente(){
        this.ativo = Boolean.FALSE;
    }
}


