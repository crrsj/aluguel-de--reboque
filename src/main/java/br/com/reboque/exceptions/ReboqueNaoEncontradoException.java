package br.com.reboque.exceptions;

public class ReboqueNaoEncontradoException extends RuntimeException {
    public ReboqueNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
