package it.demo.exception;

public class OggettoNonValidoException  extends RuntimeException{

private static final long serialVersionUID = 1L;
	
	public OggettoNonValidoException(String message) {
		super(message);
	}	
}
