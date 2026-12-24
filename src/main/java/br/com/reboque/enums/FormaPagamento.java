package br.com.reboque.enums;

public enum FormaPagamento {
    PIX("Pix"),
    DINHEIRO("Dinheiro"),
    CARTAO_CREDITO("Cartão de crédito"),
    CARTAO_DEBITO("Cartão de débito"),
    TRANSFERENCIA("Transferência");

    private final String descricao;


    FormaPagamento(String descricao){
        this.descricao = descricao;
    }
}
