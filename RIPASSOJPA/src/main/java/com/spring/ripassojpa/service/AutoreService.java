package com.spring.ripassojpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.ripassojpa.dto.AutoreDTO;
import com.spring.ripassojpa.entity.Autore;
import com.spring.ripassojpa.exception.AutoreInUsoException;
import com.spring.ripassojpa.exception.AutoreNonValidoException;
import com.spring.ripassojpa.exception.AutoreNotFoundException;
import com.spring.ripassojpa.mapper.AutoreMapper;
import com.spring.ripassojpa.repository.AutoreRepository;
import com.spring.ripassojpa.repository.LibroRepository;

@Service
public class AutoreService implements InterfaceAutoreService {
	// Implementa la logica di business lavorando solo con DTO.
	// Usa i repository JPA per leggere e scrivere le entità.

	@Autowired
	private AutoreRepository autoreRepository;

	@Autowired
	private LibroRepository libroRepository;

	@Override
	public AutoreDTO registra(AutoreDTO dto) {
		// Valida i dati del DTO ricevuto dal controller.
		// Converte in entità, salva e restituisce il DTO creato.
		valida(dto);
		return AutoreMapper.toDTO(autoreRepository.save(AutoreMapper.toEntity(dto)));
	}

	@Override
	public List<AutoreDTO> elenco() {
		// Recupera dal repository tutte le entità Autore.
		// Converte ogni entità in DTO e restituisce la lista.
		return autoreRepository.findAll().stream()
				.map(AutoreMapper::toDTO)
				.toList();
	}

	@Override
	public AutoreDTO cerca(Integer id) {
		// Recupera l'entità tramite il metodo privato trova.
		// Converte l'entità trovata in DTO per il controller.
		return AutoreMapper.toDTO(trova(id));
	}

	@Override
	public AutoreDTO modifica(Integer id, AutoreDTO dto) {
		// Verifica che l'autore esista e valida i dati del DTO.
		// Aggiorna i campi, salva e restituisce il DTO aggiornato.
		Autore autore = trova(id);
		valida(dto);
		autore.setNome(dto.getNome());
		autore.setNazionalita(dto.getNazionalita());
		return AutoreMapper.toDTO(autoreRepository.save(autore));
	}

	@Override
	public AutoreDTO cancella(Integer id) {
		// Verifica che l'autore esista prima della rimozione.
		// Controlla i libri collegati e lancia 409 se ce ne sono.
		Autore autore = trova(id);
		if (libroRepository.existsByAutore_Id(id)) {
			throw new AutoreInUsoException("L'autore con id " + id + " ha libri collegati");
		}
		AutoreDTO dto = AutoreMapper.toDTO(autore);
		autoreRepository.delete(autore);
		return dto;
	}

	private Autore trova(Integer id) {
		// Cerca l'autore nel database tramite il repository JPA.
		// Lancia AutoreNotFoundException (404) se non esiste.
		return autoreRepository.findById(id)
				.orElseThrow(() -> new AutoreNotFoundException("Autore con id " + id + " non trovato"));
	}

	private void valida(AutoreDTO dto) {
		// Controlla che il nome dell'autore sia presente e non vuoto.
		// Se manca lancia AutoreNonValidoException (400).
		if (dto.getNome() == null || dto.getNome().isBlank()) {
			throw new AutoreNonValidoException("Il nome dell'autore e' obbligatorio");
		}
	}
}
