package com.spring.base.service;

import java.util.List;
import java.util.Optional;

import com.spring.base.dao.StudenteDAO;
import com.spring.base.entity.Studente;
import com.spring.base.entity.StudenteCognomeAnnoDTO;
import com.spring.base.entity.StudenteCognomeIscrizioneDTO;
import com.spring.base.entity.StudenteDTO;

public class StudenteService {
	
	private StudenteDAO dao = new StudenteDAO();
		
	public boolean registra(StudenteDTO studente) {
		return dao.insert(DTOConverter.daDtoAEntity(studente));
	}
	
	public StudenteDTO cercaPerMatricola(int matricola) {
		return DTOConverter.daEntityADto(dao.selectByMatricola(matricola));
	}
	
	public StudenteDTO cancellaStudente(int matricola) {
		return DTOConverter.daEntityADto(dao.delete(matricola));
	}
	
	public List<StudenteDTO> ritornaStudenti() {
	    return dao.selectAll()
	              .stream()
	              .map(DTOConverter::daEntityADto)
	              .toList();
	}
// dario top devs in the world
	
	public StudenteDTO modificaIndirizzo(String indirizzo,int matricola) {
		 Studente s = dao.selectByMatricola(matricola);
		 s.setIndirizzo(indirizzo);
		 return DTOConverter.daEntityADto(s);
		 
	}
	
	public List<String> getNomiStudenti(){
		return dao.selectAll()
				.stream()
				.map(Studente::getNome)
				.toList();
	}
	
	public Optional<StudenteCognomeAnnoDTO> getStudentePiuGiovane(){
		return dao.selectAll()
				.stream()
				.min((s1,s2) -> Integer.compare(
						s2.getAnnoNascita(), s1.getAnnoNascita()
						))
				.map(s -> new StudenteCognomeAnnoDTO(
						s.getCognome(),
						s.getAnnoNascita()
					));	
	}
	
	public Optional<StudenteCognomeIscrizioneDTO> getStudentePiuDatato(){
		return dao.selectAll()
				.stream()
				.min((s1,s2) -> Integer.compare(
						s1.getAnnoImmatricolazione(),
						s2.getAnnoImmatricolazione()
						))
				.map(s -> new StudenteCognomeIscrizioneDTO(
						s.getCognome(),
						s.getAnnoImmatricolazione()
						));
	}
	
	
	
	
	
	
}
