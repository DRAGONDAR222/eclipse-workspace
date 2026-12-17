package it.demo.exception;


public class OggettoNonEsistenteException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public OggettoNonEsistenteException(String message) {
		super(message);
	}	
}
