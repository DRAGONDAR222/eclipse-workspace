package it.demo.service;

import java.util.List;

import it.demo.dto.UniversitaDto;

public interface UniversitaService{

	UniversitaDto registra( UniversitaDto dto);
	
	UniversitaDto cerca(Integer UniversitaId);
	
	List<UniversitaDto> elenco();
	
	UniversitaDto modifica(Integer UniversitaId,  UniversitaDto dto);
	
	UniversitaDto cancella(Integer UniversitaId);
	
}
