package com.spring.base.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import 
java.util.Map
;

import com.spring.base.entity.Professore;

public class ProfessoreDAO {

	private Map<Integer, Professore> mappa = new HashMap<>();

	public boolean insert(Professore professore) {
		if(mappa.containsKey(professore.getId()))
			return false;
		
		mappa.put(professore.getId(), professore);
		return true;

	}
	public List<Professore> selectAll(){
		return new ArrayList<>(mappa.values());
	}

	public Professore selectById(Integer id) {
		return mappa.get(id);
	}
	
	public Professore delete(Integer id) {
		Professore utente = mappa.remove(id);
		return utente;
	}
} 