package it.demo.mapper;

import it.demo.dto.DestinazioneDTO;
import it.demo.dto.SpedizioneDto;
import it.demo.entity.Destinazione;

public class DestinazioneMapper {
	
	public static Destinazione toEntity(DestinazioneDTO destinazioneDto) {
		Destinazione destinazione = new Destinazione();
		destinazione.setDenominazione(destinazioneDto.getDenominazione());
		for (SpedizioneDto spedizioneDto : destinazioneDto.getSpedizioni()) {
			destinazione.addSpedizione(SpedizioneMapper.toEntity(spedizioneDto,destinazione));
		}
		return destinazione;
	}
	
	public static DestinazioneDTO toDto(Destinazione destinazione) {
		DestinazioneDTO destinazioneDto = new DestinazioneDTO();
		destinazioneDto.setId(destinazione.getId());
		destinazioneDto.setDenominazione(destinazione.getDenominazione());
		destinazioneDto.setSpedizioni(destinazione.getSpedizioni().stream()
				.map(SpedizioneMapper::toDto).toList());
		return destinazioneDto;
	}

}
