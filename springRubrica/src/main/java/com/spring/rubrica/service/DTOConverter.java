package com.spring.rubrica.service;

import java.util.HashSet;
import java.util.stream.Collectors;

import com.spring.rubrica.entities.Contatto;
import com.spring.rubrica.entities.ContattoDTO;
import com.spring.rubrica.entities.Rubrica;
import com.spring.rubrica.entities.RubricaDTO;

public class DTOConverter {

	public static Rubrica daDtoAdEntity(RubricaDTO r) {
	    Rubrica rubrica = new Rubrica(r.getId(), r.getNome(), r.getAnno());
	    if (r.getLista() != null) {
	        rubrica.setLista(DTOConverter.daSetDtoASetEntity(r.getLista()));
	    }
	    return rubrica;
	}
	
	public static RubricaDTO daEntityADto(Rubrica r) {
		return new RubricaDTO(r.getId(),r.getNome(),r.getAnno(),DTOConverter.daSetEntityASetDto(r.getLista()));		
	}
	
	public static Contatto daDtoAdEntity(ContattoDTO c) {
		return new Contatto(c.getId(),c.getNome(),c.getCognome(), c.getNumero(),c.getGruppo(),c.getNascita(),c.isPreferito());
	}
	
	public static ContattoDTO daEntityADto(Contatto c) {
		return new ContattoDTO(c.getId(),c.getNome(),c.getCognome(), c.getNumero(),c.getGruppo(),c.getNascita(),c.isPreferito());
	}
	
	private static HashSet<Contatto> daSetDtoASetEntity(HashSet<ContattoDTO> setDto) {

	    return setDto.stream()
	            .map(DTOConverter::daDtoAdEntity)
	            .collect(Collectors.toCollection(HashSet::new));
	}
	public static HashSet<ContattoDTO> daSetEntityASetDto(HashSet<Contatto> setEntity) {

	    return setEntity.stream()
	            .map(DTOConverter::daEntityADto)
	            .collect(Collectors.toCollection(HashSet::new));
	}


}
