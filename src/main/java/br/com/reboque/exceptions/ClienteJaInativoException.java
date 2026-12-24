package br.com.reboque.exceptions;

public class ClienteJaInativoException extends RuntimeException{
  public ClienteJaInativoException(String mensagem){
      super(mensagem);
  }
}
