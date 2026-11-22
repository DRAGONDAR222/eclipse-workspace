package com.spring.azienda.mapper;


import com.spring.azienda.dto.AziendaDTO;
import com.spring.azienda.dto.DipendenteDTO;
import com.spring.azienda.dto.PostoAutoDTO;
import com.spring.azienda.entity.Azienda;
import com.spring.azienda.entity.Dipendente;
import com.spring.azienda.entity.PostoAuto;

public class Mapper {
	
	public static AziendaDTO fromAziendaToAziendaDTO(Azienda a) {

	    return new AziendaDTO(
	            a.getId(),
	            a.getIntestazione(),
	            a.getCapitaleSociale(),
	            a.getDipendenti().stream()
	                .map(Mapper::fromDipendenteToDipendenteDTO)
	                .toList()
	    );
	
	}

	public static Azienda fromAziendaDTOToAzienda(AziendaDTO a) {
		
	    return new Azienda(
	            a.getId(),
	            a.getIntestazione(),
	            a.getCapitaleSociale(),
	            a.getDipendenti().stream()
	                .map(Mapper::fromDipendenteDTOToDipendente)
	                .toList()
	    );
	}

	
	public static PostoAutoDTO fromPostoAutoToPostoAutoDTO(PostoAuto p) {
		return new PostoAutoDTO(p.getId(),p.getPosizione());
	}
	
	public static PostoAuto fromPostoAutoDTOToPostoAuto(PostoAutoDTO p) {
		return new PostoAuto(p.getId(),p.getPosizione());
	}
	
	public static DipendenteDTO fromDipendenteToDipendenteDTO(Dipendente d) {
		return new DipendenteDTO(d.getMatricola(),d.getNome(),d.getCognome(),d.getSalario(),fromPostoAutoToPostoAutoDTO(d.getPostoAuto()));
	}
	
	public static Dipendente fromDipendenteDTOToDipendente(DipendenteDTO d) {
		return new Dipendente(d.getMatricola(),d.getNome(),d.getCognome(),d.getSalario(),fromPostoAutoDTOToPostoAuto(d.getPostoAuto()));
	}	
}
