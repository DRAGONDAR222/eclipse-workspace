package it.demo.exception;

public class StudenteNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public StudenteNotFoundException(String message) {
		super(message);
	}
}
