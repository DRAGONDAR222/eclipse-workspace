package it.demo.mapper;

import it.demo.dto.ColloDTO;
import it.demo.dto.SpedizioneDto;
import it.demo.entity.Destinazione;
import it.demo.entity.Spedizione;

public class SpedizioneMapper {
	
	public static Spedizione toEntity(SpedizioneDto spedizioneDto, Destinazione destinazione) {
		Spedizione spedizione = new Spedizione();
		spedizione.setStato(spedizioneDto.getStato());
		spedizione.setDestinazione(destinazione);
		for (ColloDTO colloDto : spedizioneDto.getColli()) {
			spedizione.addCollo(ColloMapper.toEntity(colloDto, spedizione));
		}
		return spedizione;
	}
	
	public static SpedizioneDto toDto(Spedizione spedizione) {
		SpedizioneDto spedizioneDto = new SpedizioneDto();
		spedizioneDto.setStato(spedizione.getStato());
		spedizioneDto.setId(spedizione.getId());
		spedizioneDto.setDestinazione_id(spedizione.getDestinazione().getId());
		spedizioneDto.setColli(spedizione.getColli().stream()
				.map(ColloMapper::toDto).toList());
		return spedizioneDto;
		
	}

}
