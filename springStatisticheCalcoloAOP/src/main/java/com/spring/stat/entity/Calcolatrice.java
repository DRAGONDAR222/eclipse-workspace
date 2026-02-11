package com.spring.stat.entity;

import org.springframework.stereotype.Component;

@Component
public class Calcolatrice {

	
	public static void somma(double a, double b) {
		System.out.println("somma " + (a + b)); 
	}
	
	public static void sottrai(double a, double b) {
		System.out.println("sottrazione " + (a - b));
	}
	
	public static void moltiplica(double a, double b) {
		System.out.println("moltiplicazione " + (a * b));
	}
	
	public static void dividi(double a, double b) {
		try{
		System.out.println("divisione " + (a / b));
		} catch(Exception e) {
			System.out.println("la divisione non è possibile");
		}
	}
	
}

	