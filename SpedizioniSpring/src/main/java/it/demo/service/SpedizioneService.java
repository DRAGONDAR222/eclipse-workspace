package it.demo.service;

import it.demo.dto.RiepilogoSpedizioneDTO;
import it.demo.dto.SpedizioneDto;

public interface SpedizioneService {

	public SpedizioneDto registra(Integer destinazione_id);
	
	public SpedizioneDto AggiungiCollo(Integer spedizione_id, String descrizione, Integer pesoGr) ;

	public RiepilogoSpedizioneDTO riepilogo(Integer spedizione_id);
	
	public SpedizioneDto chiudi(Integer spedizione_id, String stato);
	
	public SpedizioneDto elimina(Integer spedizione_id);
		
	
}
