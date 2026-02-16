package com.spring.rubrica.entities;

public class ErroreDTO {
	public String message;

	public String getMessage() {
		return message;
	}

	public ErroreDTO(String message) {
		super();
		this.message = message;
	}
	
	public ErroreDTO() {
		
	}

	public void setMessage(String message) {
		this.message = message;
	}
}
