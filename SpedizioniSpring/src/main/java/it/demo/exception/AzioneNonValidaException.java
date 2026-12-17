package it.demo.exception;

public class AzioneNonValidaException extends RuntimeException {

private static final long serialVersionUID = 1L;
	
	public AzioneNonValidaException(String message) {
		super(message);
	}	
}
