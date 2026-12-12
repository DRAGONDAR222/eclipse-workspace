package com.spring.apprubrica.service;

import java.util.List;

import com.spring.apprubrica.dto.IntestazioneRubricaDTO;
import com.spring.apprubrica.dto.ProprietariRubricheDTO;
import com.spring.apprubrica.dto.ProprietarioNumeroContattiDTO;
import com.spring.apprubrica.dto.RubricaDTO;
import com.spring.apprubrica.dto.RubricaPiuVecchiaDTO;

public interface InterfaceRubricaService {
	// Contratto del livello di servizio per le rubriche.
	// Il controller dipende da questa interfaccia, non dall'implementazione.

	RubricaDTO registra(RubricaDTO dto);
	// Valida il DTO e salva una nuova rubrica vuota.
	// Restituisce il DTO creato con l'id generato.

	List<RubricaDTO> elenco();
	// Restituisce tutte le rubriche con i rispettivi contatti.
	// Ogni entità viene convertita in DTO dal mapper.

	RubricaDTO cerca(Integer id);
	// Cerca una rubrica tramite il suo identificativo.
	// Lancia RubricaNotFoundException se la rubrica non esiste.

	RubricaDTO cancella(Integer id);
	// Elimina la rubrica e, in cascade, tutti i suoi contatti.
	// Restituisce il DTO della rubrica rimossa.

	IntestazioneRubricaDTO intestazione(Integer id);
	// Restituisce solo proprietario e anno di creazione.
	// Usa l'entità trovata tramite il repository.

	RubricaDTO modificaProprietario(Integer id, String nomeProprietario);
	// Aggiorna il nome del proprietario della rubrica.
	// Restituisce la rubrica aggiornata.

	RubricaDTO modificaAnno(Integer id, Integer annoCreazione);
	// Aggiorna l'anno di creazione della rubrica.
	// Restituisce la rubrica aggiornata.

	ProprietariRubricheDTO proprietari();
	// Restituisce i nomi di tutti i proprietari e il totale.
	// Il totale corrisponde al numero di rubriche.

	RubricaPiuVecchiaDTO piuVecchia();
	// Restituisce proprietario e anno della rubrica più vecchia.
	// Lancia 404 se non esiste nessuna rubrica.

	List<Integer> anniCreazione();
	// Restituisce gli anni di creazione in ordine crescente.
	// Gli anni duplicati vengono restituiti una sola volta.

	ProprietarioNumeroContattiDTO proprietarioNumeroContatti(Integer id);
	// Restituisce proprietario e numero di contatti della rubrica.
	// Lancia 404 se la rubrica non esiste.
}
