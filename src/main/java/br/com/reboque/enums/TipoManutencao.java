package br.com.reboque.enums;

public enum TipoManutencao {
    PREVENTIVA("Preventiva"),
    CORRETIVA("Corretiva");

    private final String descricao;

    TipoManutencao(String descricao){
        this.descricao = descricao;
    }
}
