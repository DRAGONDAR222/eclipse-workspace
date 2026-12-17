package it.demo.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.demo.dao.DestinazioneDao;
import it.demo.dto.RiepilogoDestinazioneDTO;
import it.demo.entity.Destinazione;
import it.demo.exception.OggettoNonEsistenteException;
import jakarta.transaction.Transactional;

@Transactional
@Service
public class DestinazioneServiceImpl implements DestinazioneService {

	@Autowired
	DestinazioneDao destinazioneRepository;
	
	@Override
	public List<RiepilogoDestinazioneDTO> riepilogo() {
	    return destinazioneRepository.riepilogoSpedizioni();
	}

	
	private Destinazione trovaDestinazione(Integer id) {
	    Destinazione destinazione = destinazioneRepository.findById(id).orElse(null);
	    if (destinazione == null) {
	        throw new OggettoNonEsistenteException("Destinazione con id " + id + " non trovata");
	    }
	    return destinazione;
	}

}
