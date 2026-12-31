package br.com.reboque.exceptions;

public class LocacaoNaoEncontradaException extends RuntimeException {
    public LocacaoNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}
