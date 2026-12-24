package br.com.reboque.enums;


import lombok.Getter;

@Getter
public enum StatusLocacao {
    AGENDADA("Agendada"),
    EM_ANDAMENTO("Em andamento"),
    FINALIZADA("Finalizada"),
    CANCELADA("Cancelada");

    private final String descricao;

    StatusLocacao(String descricao){
        this.descricao = descricao;
    }
}
