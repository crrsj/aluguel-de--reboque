package br.com.reboque.exceptions;

public class ClienteJaAtivoException extends RuntimeException {
    public ClienteJaAtivoException(String mensagem) {
        super(mensagem);
    }
}
