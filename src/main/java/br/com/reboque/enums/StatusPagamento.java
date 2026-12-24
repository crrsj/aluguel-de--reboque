package br.com.reboque.enums;


import lombok.Getter;

@Getter
public enum StatusPagamento {

    PENDENTE("Pendente"),
    APROVADO("Aprovado"),
    RECUSADO("Recusado"),
    ESTORNADO("Estornado");

    private final String descricao;

    StatusPagamento(String descricao){
        this.descricao = descricao;
    }
}
