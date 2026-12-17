package it.demo.mapper;

import it.demo.dto.ColloDTO;
import it.demo.entity.Collo;
import it.demo.entity.Spedizione;

public class ColloMapper {
	
	public static Collo toEntity(ColloDTO colloDto, Spedizione spedizione) {
		Collo collo = new Collo();
		collo.setDescrizione(colloDto.getDescrizione());
		collo.setPesoGr(colloDto.getPesoGr());
		collo.setSpedizione(spedizione);
		return collo;
	}
	
	public static ColloDTO toDto(Collo collo) {
		ColloDTO colloDto = new ColloDTO();
		colloDto.setId(collo.getId());
		colloDto.setDescrizione(collo.getDescrizione());
		colloDto.setPesoGr(collo.getPesoGr());
		colloDto.setSpedizione_id(collo.getSpedizione().getId());
		return colloDto;	
	}

}
