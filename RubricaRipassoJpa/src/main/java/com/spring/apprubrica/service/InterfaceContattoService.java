package com.spring.apprubrica.service;

import java.util.List;

import com.spring.apprubrica.dto.ContattoDTO;
import com.spring.apprubrica.dto.NomeCognomeDTO;

public interface InterfaceContattoService {
	// Contratto del livello di servizio per i contatti.
	// Ogni operazione è limitata alla rubrica indicata.

	ContattoDTO registra(Integer rubricaId, ContattoDTO dto);
	// Valida il contatto, applica i default e lo salva nella rubrica.
	// Lancia 409 se nome e cognome sono già presenti.

	ContattoDTO cerca(Integer rubricaId, Integer contattoId);
	// Cerca un contatto appartenente alla rubrica indicata.
	// Lancia ContattoNotFoundException se non esiste.

	List<ContattoDTO> elenco(Integer rubricaId);
	// Restituisce tutti i contatti della rubrica.
	// Lancia 404 se la rubrica non esiste.

	ContattoDTO modifica(Integer rubricaId, Integer contattoId, ContattoDTO dto);
	// Aggiorna tutti i campi del contatto tranne la chiave primaria.
	// Restituisce il DTO aggiornato.

	ContattoDTO cancella(Integer rubricaId, Integer contattoId);
	// Elimina il contatto dalla rubrica.
	// Restituisce il DTO del contatto rimosso.

	long conta(Integer rubricaId);
	// Conta i contatti registrati nella rubrica.
	// Usa il count del repository.

	ContattoDTO cercaPerNumero(Integer rubricaId, String numero);
	// Cerca il primo contatto con il numero indicato.
	// Lancia 404 se nessun contatto ha quel numero.

	List<NomeCognomeDTO> cercaPerGruppo(Integer rubricaId, String gruppo);
	// Restituisce nome e cognome dei contatti del gruppo.
	// Lancia 404 se la rubrica non esiste.

	long contaGruppo(Integer rubricaId, String gruppo);
	// Conta i contatti appartenenti al gruppo indicato.
	// Lancia 404 se la rubrica non esiste.

	long cancellaGruppo(Integer rubricaId, String gruppo);
	// Elimina tutti i contatti del gruppo nella rubrica.
	// Restituisce il numero di contatti rimossi.

	ContattoDTO rendiPreferito(Integer rubricaId, Integer contattoId);
	// Imposta a true il campo preferito del contatto.
	// Restituisce il contatto aggiornato.

	List<ContattoDTO> preferiti(Integer rubricaId);
	// Restituisce tutti i contatti preferiti della rubrica.
	// Lancia 404 se la rubrica non esiste.
}
