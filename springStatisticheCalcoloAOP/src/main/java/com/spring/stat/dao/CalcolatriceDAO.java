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

    public Integer getOccorrenze(String operazione) {
        return  occorrenze.getOrDefault(operazione, 0); 
    }

    public Integer getTotaleOccorrenze() {
        return occorrenze.values().stream().reduce(0, Integer::sum);
    }
	    
    public Double eseguiOperazione(double a, double b, String operazione) throws ArithmeticException {
        switch (operazione.toLowerCase()) {
            case "somma":
                 return Calcolatrice.somma(a, b);
            case "sottrazione":
            	return Calcolatrice.sottrai(a, b);
            case "moltiplicazione":
            	return Calcolatrice.moltiplica(a, b);
            case "divisione":
            	return Calcolatrice.dividi(a, b);
            default:
                throw new ArithmeticException("Operazione non valida: " + operazione);
        }
    }
}
