package com.spring.base.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.spring.base.dao.ProfessoreDAO;
import com.spring.base.entity.Professore;
import com.spring.base.entity.ProfessoreDTO;


public class ProfessoreService {
	private ProfessoreDAO dao = new ProfessoreDAO();
	
	public boolean registra(ProfessoreDTO professore) {
		return dao.insert(DTOConverter.daDtoAEntity(professore));
	}
	
	public ProfessoreDTO cercaPerId(int id) {
		return DTOConverter.daEntityADto(dao.selectById(id));
	}
	
	public ProfessoreDTO cancellaProfessore(int professore) {
		return DTOConverter.daEntityADto(dao.delete(professore));
	}
	
	public List<ProfessoreDTO> ritornaProfessori() {
	    return dao.selectAll()
	              .stream()
	              .map(DTOConverter::daEntityADto)
	              .toList();
	}
	
	public ProfessoreDTO modificaMateria(String materia,int id) {
		 Professore p = dao.selectById(id);
		 p.setMateria(materia);
		 return DTOConverter.daEntityADto(p);
	}
	
	public List<ProfessoreDTO> getProfessoriConMateria(String materia) {
		return dao.selectAll()
				.stream()
				.filter(p -> p.getMateria().equals(materia))
				.map(DTOConverter::daEntityADto)
				.toList();
	}
	
	public List<ProfessoreDTO> getProfessoriOrdinatiPerCognome(){
		return dao.selectAll()
				.stream()
				.sorted((p1,p2) -> p1.getCognome().compareTo(p2.getCognome()))
				.map(DTOConverter::daEntityADto)
				.toList();
	}
	
	// così evito duplicati
	
	public Set<String> getMaterie(){
		return dao.selectAll()
				.stream()
				.map(Professore::getMateria)
				.collect(Collectors.toSet());
	}
	
	
}
