package com.spring.stat.entity;

import org.springframework.stereotype.Component;

@Component
public class Calcolatrice {

	
	public static Double somma(double a, double b) {
		return (a + b); 
	}
	
	public static Double sottrai(double a, double b) {
		return (a - b);
	}
	
	public static Double moltiplica(double a, double b) {
		return (a * b);
	}
	
	public static Double dividi(double a, double b) {
		Double result = null;
		try{
		  result = (a / b);
		} catch(Exception e) {
			e.getMessage();
		}
		return result;
	}
	
}

	