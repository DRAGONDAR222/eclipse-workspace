package it.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.demo.dao.DestinazioneDao;
import it.demo.dao.SpedizioniDao;
import it.demo.dto.RiepilogoSpedizioneDTO;
import it.demo.dto.SpedizioneDto;
import it.demo.entity.Collo;
import it.demo.entity.Destinazione;
import it.demo.entity.Spedizione;
import it.demo.exception.AzioneNonValidaException;
import it.demo.exception.OggettoNonEsistenteException;
import it.demo.exception.OggettoNonValidoException;
import it.demo.mapper.SpedizioneMapper;
import jakarta.transaction.Transactional;


@Transactional
@Service
public class SpedizioneServiceImpl implements SpedizioneService {
	
	@Autowired
	DestinazioneDao destinazioneRepository;
	
	@Autowired
	SpedizioniDao spedizioneRepository;

	@Override
	public SpedizioneDto registra(Integer destinazione_id) {
		Destinazione destinazione = trovaDestinazione(destinazione_id);
		SpedizioneDto spedizioneDto = new SpedizioneDto();
		spedizioneDto.setDestinazione_id(destinazione_id);
		spedizioneDto.setStato("aperta");
		return SpedizioneMapper.toDto(spedizioneRepository.save(SpedizioneMapper.toEntity(spedizioneDto, destinazione)));
	}

	@Override
	public SpedizioneDto AggiungiCollo(Integer spedizione_id, String descrizione, Integer pesoGr) {
		Spedizione spedizione = trovaSpedizione(spedizione_id);
		if (!"aperta".equals(spedizione.getStato())) {
			throw new AzioneNonValidaException("la spedizione deve essere aperta");
		}
		if (pesoGr == null || pesoGr <= 0) {
			throw new OggettoNonValidoException("il peso deve essere positivo");
		}
		Collo collo =  new Collo();
		collo.setDescrizione(descrizione);
		collo.setPesoGr(pesoGr);
		spedizione.addCollo(collo);
		return SpedizioneMapper.toDto(spedizione);
	}

	@Override
	public RiepilogoSpedizioneDTO riepilogo(Integer spedizione_id) {
		RiepilogoSpedizioneDTO riepilogoSpedizioneDto = new RiepilogoSpedizioneDTO();
		Spedizione spedizione = trovaSpedizione(spedizione_id);
		riepilogoSpedizioneDto.setId(spedizione_id);
		riepilogoSpedizioneDto.setNumeroColli(spedizione.getColli().size());
		riepilogoSpedizioneDto.setPesoTotaleGr(spedizione.getColli().stream()
				.mapToInt(Collo::getPesoGr).sum());
		return riepilogoSpedizioneDto;
	}

	@Override
	public SpedizioneDto chiudi(Integer spedizione_id, String stato) {
		if (!"chiusa".equals(stato)) {
			throw new OggettoNonValidoException("lo stato deve essere chiusa");
		}
		Spedizione spedizione = trovaSpedizione(spedizione_id);
		if (spedizione.getColli().isEmpty()){
			throw new AzioneNonValidaException("la spedizione non ha colli");
		}
		
		if (!"aperta".equals(spedizione.getStato())){
			return SpedizioneMapper.toDto(spedizione);
		}
		spedizione.setStato(stato);
		return SpedizioneMapper.toDto(spedizione);
	}

	@Override
	public SpedizioneDto elimina(Integer spedizione_id) {
		Spedizione spedizione = trovaSpedizione(spedizione_id);
		if ("chiusa".equals(spedizione.getStato())) {
			throw new AzioneNonValidaException("la spedizione è chiusa");
		}
		spedizioneRepository.delete(spedizione);
		return null;
	}
	
	private Destinazione trovaDestinazione(Integer id) {
	    Destinazione destinazione = destinazioneRepository.findById(id).orElse(null);
	    if (destinazione == null) {
	        throw new OggettoNonEsistenteException("Destinazione con id " + id + " non trovata");
	    }
	    return destinazione;
	}
	
	private Spedizione trovaSpedizione(Integer id) {
	    Spedizione spedizione = spedizioneRepository.findById(id).orElse(null);
	    if (spedizione == null || spedizione.getDestinazione() == null) {
	        throw new OggettoNonEsistenteException("Spedizione con id " + id + " non trovata");
	    }
	    return spedizione;
	}
	
	

}
