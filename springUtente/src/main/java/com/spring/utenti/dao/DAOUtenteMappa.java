package com.spring.utenti.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import 
java.util.Map
;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Repository;

import com.spring.utenti.entity.Utente;

@Repository
public class DAOUtenteMappa {

	private Map<Integer, Utente> mappa = new HashMap<>();

	public void insert(Utente utente) {
		if(mappa.containsKey(utente.getIdUtente()))
			throw new RuntimeException("untente non inseribile");
		else {
		mappa.put(utente.getIdUtente(), utente);
		}

	}
	public List<Utente> selectAll(){
		if(mappa.values() == null || mappa.values().isEmpty()) {
			throw new RuntimeException("Non ci sono valori");
		}
		return new ArrayList<>(mappa.values());
	}

	public Utente selectById(Integer idUtente) {
		if(mappa.get(idUtente) == null) {
			throw new RuntimeException("utente non esistente");
		} else {
			return mappa.get(idUtente);
		}
	}
	
	public Utente delete(Integer idUtente) {
		Utente utente = mappa.remove(idUtente);
		if (utente == null) {
			throw new RuntimeException("Utente non esistente");
		} else {
			return utente;	
		}
	}
} 