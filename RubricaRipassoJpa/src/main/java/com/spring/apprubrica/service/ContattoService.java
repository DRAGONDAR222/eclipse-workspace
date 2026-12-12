package com.spring.apprubrica.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.apprubrica.dao.ContattoRepository;
import com.spring.apprubrica.dao.RubricaRepository;
import com.spring.apprubrica.dto.ContattoDTO;
import com.spring.apprubrica.dto.NomeCognomeDTO;
import com.spring.apprubrica.entity.Contatto;
import com.spring.apprubrica.entity.Rubrica;
import com.spring.apprubrica.exception.ContattoDuplicatoException;
import com.spring.apprubrica.exception.ContattoNotFoundException;
import com.spring.apprubrica.exception.DatiNonValidiException;
import com.spring.apprubrica.exception.RubricaNotFoundException;
import com.spring.apprubrica.mapper.ContattoMapper;

@Service
public class ContattoService implements InterfaceContattoService {
	// Implementa la logica di business dei contatti.
	// Usa solo i metodi CRUD di JpaRepository e semplici cicli Java.

	@Autowired
	private ContattoRepository contattoRepository;

	@Autowired
	private RubricaRepository rubricaRepository;

	@Override
	public ContattoDTO registra(Integer rubricaId, ContattoDTO dto) {
		// Verifica la rubrica, valida il contatto e applica i default.
		// Controlla il duplicato, collega la rubrica e salva.
		Rubrica rubrica = trovaRubrica(rubricaId);
		Contatto contatto = prepara(dto);
		verificaDuplicato(rubricaId, contatto.getNome(), contatto.getCognome(), null);
		contatto.setRubrica(rubrica);
		return ContattoMapper.toDTO(contattoRepository.save(contatto));
	}

	@Override
	public ContattoDTO cerca(Integer rubricaId, Integer contattoId) {
		// Verifica la rubrica e cerca il contatto al suo interno.
		// Converte l'entità trovata in DTO per il controller.
		trovaRubrica(rubricaId);
		return ContattoMapper.toDTO(trovaContatto(rubricaId, contattoId));
	}

	@Override
	public List<ContattoDTO> elenco(Integer rubricaId) {
		// Verifica che la rubrica esista.
		// Recupera i suoi contatti e li converte in DTO.
		trovaRubrica(rubricaId);
		List<ContattoDTO> risultato = new ArrayList<>();
		for (Contatto contatto : contattiDellaRubrica(rubricaId)) {
			risultato.add(ContattoMapper.toDTO(contatto));
		}
		return risultato;
	}

	@Override
	public ContattoDTO modifica(Integer rubricaId, Integer contattoId, ContattoDTO dto) {
		// Verifica rubrica e contatto, poi valida i nuovi dati.
		// Controlla il duplicato escludendo il contatto corrente e salva.
		trovaRubrica(rubricaId);
		Contatto esistente = trovaContatto(rubricaId, contattoId);
		Contatto nuovo = prepara(dto);
		verificaDuplicato(rubricaId, nuovo.getNome(), nuovo.getCognome(), contattoId);
		esistente.setNome(nuovo.getNome());
		esistente.setCognome(nuovo.getCognome());
		esistente.setNumero(nuovo.getNumero());
		esistente.setGruppo(nuovo.getGruppo());
		esistente.setDataNascita(nuovo.getDataNascita());
		esistente.setPreferito(nuovo.isPreferito());
		return ContattoMapper.toDTO(contattoRepository.save(esistente));
	}

	@Override
	public ContattoDTO cancella(Integer rubricaId, Integer contattoId) {
		// Verifica rubrica e contatto e prepara il DTO di risposta.
		// Elimina l'entità dal database e restituisce il DTO rimosso.
		trovaRubrica(rubricaId);
		Contatto contatto = trovaContatto(rubricaId, contattoId);
		ContattoDTO dto = ContattoMapper.toDTO(contatto);
		contattoRepository.delete(contatto);
		return dto;
	}

	@Override
	public long conta(Integer rubricaId) {
		// Verifica che la rubrica esista.
		// Restituisce il numero di contatti registrati.
		trovaRubrica(rubricaId);
		return contattiDellaRubrica(rubricaId).size();
	}

	@Override
	public ContattoDTO cercaPerNumero(Integer rubricaId, String numero) {
		// Verifica rubrica e validità del numero cercato.
		// Restituisce il primo contatto con quel numero o lancia 404.
		trovaRubrica(rubricaId);
		validaTesto(numero, "Il numero da cercare e' obbligatorio");
		for (Contatto contatto : contattiDellaRubrica(rubricaId)) {
			if (contatto.getNumero().equals(numero)) {
				return ContattoMapper.toDTO(contatto);
			}
		}
		throw new ContattoNotFoundException("Nessun contatto con numero " + numero);
	}

	@Override
	public List<NomeCognomeDTO> cercaPerGruppo(Integer rubricaId, String gruppo) {
		// Verifica la rubrica e normalizza il gruppo richiesto.
		// Restituisce nome e cognome dei contatti del gruppo.
		trovaRubrica(rubricaId);
		String gruppoNormalizzato = normalizzaGruppo(gruppo);
		List<NomeCognomeDTO> risultato = new ArrayList<>();
		for (Contatto contatto : contattiDellaRubrica(rubricaId)) {
			if (gruppoNormalizzato.equals(contatto.getGruppo())) {
				risultato.add(new NomeCognomeDTO(contatto.getNome(), contatto.getCognome()));
			}
		}
		return risultato;
	}

	@Override
	public long contaGruppo(Integer rubricaId, String gruppo) {
		// Verifica la rubrica e normalizza il gruppo richiesto.
		// Restituisce il numero di contatti del gruppo.
		trovaRubrica(rubricaId);
		String gruppoNormalizzato = normalizzaGruppo(gruppo);
		long totale = 0;
		for (Contatto contatto : contattiDellaRubrica(rubricaId)) {
			if (gruppoNormalizzato.equals(contatto.getGruppo())) {
				totale++;
			}
		}
		return totale;
	}

	@Override
	public long cancellaGruppo(Integer rubricaId, String gruppo) {
		// Verifica la rubrica e normalizza il gruppo da cancellare.
		// Elimina tutti i contatti del gruppo e restituisce il conteggio.
		trovaRubrica(rubricaId);
		String gruppoNormalizzato = normalizzaGruppo(gruppo);
		List<Contatto> daCancellare = new ArrayList<>();
		for (Contatto contatto : contattiDellaRubrica(rubricaId)) {
			if (gruppoNormalizzato.equals(contatto.getGruppo())) {
				daCancellare.add(contatto);
			}
		}
		contattoRepository.deleteAll(daCancellare);
		return daCancellare.size();
	}

	@Override
	public ContattoDTO rendiPreferito(Integer rubricaId, Integer contattoId) {
		// Verifica rubrica e contatto indicati.
		// Imposta preferito a true, salva e restituisce il DTO.
		trovaRubrica(rubricaId);
		Contatto contatto = trovaContatto(rubricaId, contattoId);
		contatto.setPreferito(true);
		return ContattoMapper.toDTO(contattoRepository.save(contatto));
	}

	@Override
	public List<ContattoDTO> preferiti(Integer rubricaId) {
		// Verifica che la rubrica esista.
		// Restituisce i suoi contatti con preferito a true.
		trovaRubrica(rubricaId);
		List<ContattoDTO> risultato = new ArrayList<>();
		for (Contatto contatto : contattiDellaRubrica(rubricaId)) {
			if (contatto.isPreferito()) {
				risultato.add(ContattoMapper.toDTO(contatto));
			}
		}
		return risultato;
	}

	private Rubrica trovaRubrica(Integer id) {
		// Cerca la rubrica nel database tramite findById.
		// Lancia RubricaNotFoundException (404) se non esiste.
		Rubrica rubrica = rubricaRepository.findById(id).orElse(null);
		if (rubrica == null) {
			throw new RubricaNotFoundException("Rubrica con id " + id + " non trovata");
		}
		return rubrica;
	}

	private Contatto trovaContatto(Integer rubricaId, Integer contattoId) {
		// Cerca il contatto e controlla che appartenga alla rubrica.
		// Lancia ContattoNotFoundException (404) se non esiste.
		Contatto contatto = contattoRepository.findById(contattoId).orElse(null);
		if (contatto == null || contatto.getRubrica() == null
				|| !contatto.getRubrica().getId().equals(rubricaId)) {
			throw new ContattoNotFoundException("Contatto con id " + contattoId + " non trovato");
		}
		return contatto;
	}

	private Contatto prepara(ContattoDTO dto) {
		// Converte il DTO in entità e valida i campi obbligatori.
		// Applica gruppo "default" quando assente; preferito è primitivo.
		Contatto contatto = ContattoMapper.toEntity(dto);
		validaTesto(contatto.getNome(), "Il nome del contatto e' obbligatorio");
		validaTesto(contatto.getCognome(), "Il cognome del contatto e' obbligatorio");
		validaTesto(contatto.getNumero(), "Il numero del contatto e' obbligatorio");
		contatto.setGruppo(normalizzaGruppo(dto.getGruppo()));
		return contatto;
	}

	private void verificaDuplicato(Integer rubricaId, String nome, String cognome, Integer idDaEscludere) {
		// Scorre i contatti della rubrica cercando nome e cognome uguali.
		// In modifica salta il contatto corrente tramite idDaEscludere.
		for (Contatto contatto : contattiDellaRubrica(rubricaId)) {
			boolean stessoNome = contatto.getNome().equals(nome);
			boolean stessoCognome = contatto.getCognome().equals(cognome);
			boolean daEscludere = idDaEscludere != null && contatto.getId().equals(idDaEscludere);
			if (stessoNome && stessoCognome && !daEscludere) {
				throw new ContattoDuplicatoException(
						"Esiste gia' un contatto " + nome + " " + cognome + " in questa rubrica");
			}
		}
	}

	private List<Contatto> contattiDellaRubrica(Integer rubricaId) {
		// Scorre tutti i contatti e tiene solo quelli della rubrica.
		// Evita di dover ricordare query derivate con il nome lungo.
		List<Contatto> risultato = new ArrayList<>();
		for (Contatto contatto : contattoRepository.findAll()) {
			if (contatto.getRubrica() != null && contatto.getRubrica().getId().equals(rubricaId)) {
				risultato.add(contatto);
			}
		}
		return risultato;
	}

	private String normalizzaGruppo(String gruppo) {
		// Sostituisce un gruppo nullo o vuoto con "default".
		// Il valore restituito è sempre valorizzato.
		if (gruppo == null || gruppo.isBlank()) {
			return "default";
		}
		return gruppo;
	}

	private void validaTesto(String valore, String messaggio) {
		// Controlla che un campo di testo sia presente e non vuoto.
		// Se manca lancia DatiNonValidiException (400).
		if (valore == null || valore.isBlank()) {
			throw new DatiNonValidiException(messaggio);
		}
	}
}
