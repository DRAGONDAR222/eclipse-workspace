package it.demo.exception;

public class UniversitaNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public UniversitaNotFoundException(String message) {
		super(message);
	}
}
