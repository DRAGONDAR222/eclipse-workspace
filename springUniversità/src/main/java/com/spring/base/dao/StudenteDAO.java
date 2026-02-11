package com.spring.base.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import 
java.util.Map
;

import com.spring.base.entity.Studente;

public class StudenteDAO {

	private Map<Integer, Studente> mappa = new HashMap<>();

	public boolean insert(Studente studente) {
		if(mappa.containsKey(studente.getMatricola()))
			return false;
		
		mappa.put(studente.getMatricola(), studente);
		return true;

	}
	public List<Studente> selectAll(){
		return new ArrayList<>(mappa.values());
	}

	public Studente selectByMatricola(Integer matricola) {
		return mappa.get(matricola);
	}
	
	public Studente delete(Integer matricola) {
		Studente utente = mappa.remove(matricola);
		return utente;
	}
} 