package it.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.demo.dao.StudenteRepository;
import it.demo.dao.UniversitaRepository;
import it.demo.dto.StudenteDto;
import it.demo.entity.Studente;
import it.demo.entity.Universita;
import it.demo.exception.StudenteNotFoundException;
import it.demo.exception.UniversitaNotFoundException;
import it.demo.mapper.StudenteMapper;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class StudenteServiceImpl implements StudenteService {
	
	@Autowired
	private StudenteRepository studenteRepository;
	
	@Autowired
	private UniversitaRepository universitaRepository;

	
	@Override
	public StudenteDto registra(Integer universitaId, StudenteDto dto) {
	    Universita universita = trovaUniversita(universitaId);
	    return StudenteMapper.toDto(studenteRepository.save(StudenteMapper.toEntity(dto, universita)));
	}

	@Override
	public StudenteDto cerca(Integer UniversitaId, Integer StudenteId) {
		return StudenteMapper.toDto(trovaStudente(UniversitaId, StudenteId));
	}

	@Override
	public List<StudenteDto> elenco(Integer UniversitaId) {
		return studenteRepository.findAll().stream()
				.filter(studente -> studente.getUniversita().getId().equals(UniversitaId))
				.map(StudenteMapper::toDto).toList();
	}

	@Override
	public StudenteDto modifica(Integer UniversitaId, Integer StudenteId, StudenteDto dto) {
		Studente studente = trovaStudente(UniversitaId, StudenteId);
		studente.setNome(dto.getNome());
		studente.setEta(dto.getEta());
		return StudenteMapper.toDto(studenteRepository.save(studente));
	}

	@Override
	public StudenteDto cancella(Integer UniversitaId, Integer StudenteId) {
		Studente studente = trovaStudente(UniversitaId, StudenteId);
		StudenteDto dto = StudenteMapper.toDto(studente);
		studenteRepository.delete(studente);
		return dto;
	}
		
		
	private Universita trovaUniversita(Integer id) {
	    Universita universita = universitaRepository.findById(id).orElse(null);
	    if (universita == null) {
	        throw new UniversitaNotFoundException("Universita con id " + id + " non trovata");
	    }
	    return universita;
	}
	

	private Studente trovaStudente(Integer universitaId, Integer studenteId) {
	    Studente studente = studenteRepository.findById(studenteId).orElse(null);
	    if (studente == null || studente.getUniversita() == null
	            || !studente.getUniversita().getId().equals(universitaId)) {
	        throw new StudenteNotFoundException("Studente con id " + studenteId + " non trovato");
	    }
	    return studente;
	}

}
