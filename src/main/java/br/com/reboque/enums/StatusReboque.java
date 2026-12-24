package br.com.reboque.enums;

import lombok.Getter;

@Getter
public enum StatusReboque {
    DISPONIVEL("Disponível"),
    ALUGADO("Alugado"),
    EM_MANUTENCAO("Em manutenção"),
    INATIVO("Inativo");

    private final String descricao;

    StatusReboque(String descricao){
        this.descricao = descricao;
    }
}


