package com.spring.rubrica.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import 
java.util.Map;

import com.spring.rubrica.entities.Rubrica;


public class RubricaDAO {

	private Map<Integer, Rubrica> mappa = new HashMap<>();

	public boolean insert(Rubrica rubrica) {
		if(mappa.containsKey(rubrica.getId()))
			return false;
		
		mappa.put(rubrica.getId(), rubrica);
		return true;
	}
	public List<Rubrica> selectAll(){
		return new ArrayList<>(mappa.values());
	}

	public Rubrica selectById(Integer id) {
		return mappa.get(id);
	}
	
	public Rubrica delete(Integer id) {
		Rubrica utente = mappa.remove(id);
		return utente;
	}
} 