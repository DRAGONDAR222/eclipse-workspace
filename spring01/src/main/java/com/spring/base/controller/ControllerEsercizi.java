package com.spring.base.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/esercizi")
public class ControllerEsercizi {
	
	@GetMapping(path="/isNumeric")
	public  String isNumeric(String frase) {
	    for (int i = 0; i < frase.length(); i++) {
	        char c = frase.charAt(i);
			if(c < '0' || c > '9') {
				return "Testo non numerico";
			}
		}
		return "Testo numerico";
	}
	
	@GetMapping(path="/dataConvert")
	public String dataConvert(String data) {

	   if (data.charAt(2) != '/' || data.charAt(5) != '/') {
	        return "Formato non valido";
	    }
	   
		int giorno = Integer.parseInt(data.substring(0, 2));
		int mese = Integer.parseInt(data.substring(3, 5));
		int anno = Integer.parseInt(data.substring(6));
		
		return (giorno + "/" + mese + "/" + anno);
	}
	
	
	@GetMapping(path="/isPalindromo")
	public String isPalindromo(String input) {
		
		
		for (int i = 0; i < input.length(); i++) {
			if (input.charAt(i) != input.charAt(input.length() - (i +1))){
				return "NON palindromo";
			}
		}
			return "palindromo";}
	
//	
//	@GetMapping(path="/contaOccorrenze")
//	public String contaOccorrenze(String input) {
//	    for (int i = 0; i < input.length(); i++) {
//	        char c = input.charAt(i);
//	        
//	}
//	
	
	
	}
		
