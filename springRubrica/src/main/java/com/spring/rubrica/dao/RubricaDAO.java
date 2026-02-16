package com.spring.rubrica.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import 
java.util.Map;

import org.springframework.stereotype.Repository;

import com.spring.rubrica.entities.Rubrica;

@Repository
public class RubricaDAO {

	private Map<Integer, Rubrica> mappa = new HashMap<>();

	public void insert(Rubrica rubrica) {
		if(mappa.containsKey(rubrica.getId())) {
			throw new RuntimeException("rubrica non inseribile");
		} else {
			mappa.put(rubrica.getId(), rubrica);
		}
	}
	
	public List<Rubrica> selectAll(){
		if(mappa.values() == null || mappa.values().isEmpty()) {
			throw new RuntimeException("Non ci sono valori");
		}
		return new ArrayList<>(mappa.values());
	}

	public Rubrica selectById(Integer id) {
		if(mappa.get(id) == null) {
			throw new RuntimeException("rubrica non esistente");
		} else {
			return mappa.get(id);
		}
	}
	
	public Rubrica delete(Integer id) {
		Rubrica rubrica = mappa.remove(id);
		if (rubrica == null) {
			throw new RuntimeException("Rubrica non esistente");
		} else {
			return rubrica;	
		}
	}	
}
 