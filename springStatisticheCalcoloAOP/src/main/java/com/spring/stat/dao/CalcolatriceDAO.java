package com.spring.stat.dao;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.spring.stat.entity.Calcolatrice;

@Repository
public class CalcolatriceDAO {

	private Map<String, Integer> occorrenze = new HashMap<>();
	
	public CalcolatriceDAO() {
        occorrenze.put("somma", 0);
        occorrenze.put("sottrazione", 0);
        occorrenze.put("moltiplicazione", 0);
        occorrenze.put("divisione", 0);
	}
	
    public void incrementa(String operazione) {
        occorrenze.put(operazione, occorrenze.getOrDefault(operazione, 0) + 1);
    }

    public void getOccorrenze(String operazione) {
        System.out.println(operazione + ": " + occorrenze.getOrDefault(operazione, 0)); 
    }

    public void getTotaleOccorrenze() {
        System.out.println("all: " + occorrenze.values().stream().reduce(0, Integer::sum));
    }
	    
    public void eseguiOperazione(double a, double b, String operazione) throws ArithmeticException {
        switch (operazione.toLowerCase()) {
            case "somma":
                 Calcolatrice.somma(a, b);
            case "sottrazione":
            	Calcolatrice.sottrai(a, b);
            case "moltiplicazione":
            	Calcolatrice.moltiplica(a, b);
            case "divisione":
            	Calcolatrice.dividi(a, b);
            default:
                throw new IllegalArgumentException("Operazione non valida: " + operazione);
        }
    }
}
