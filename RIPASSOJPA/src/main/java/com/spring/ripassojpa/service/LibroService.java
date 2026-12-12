package com.spring.ripassojpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.ripassojpa.dto.LibroDTO;
import com.spring.ripassojpa.entity.Autore;
import com.spring.ripassojpa.entity.Libro;
import com.spring.ripassojpa.exception.AutoreNotFoundException;
import com.spring.ripassojpa.exception.LibroNonValidoException;
import com.spring.ripassojpa.exception.LibroNotFoundException;
import com.spring.ripassojpa.mapper.LibroMapper;
import com.spring.ripassojpa.repository.AutoreRepository;
import com.spring.ripassojpa.repository.LibroRepository;

@Service
public class LibroService implements InterfaceLibroService {
	// Implementa la logica di business lavorando solo con DTO.
	// Usa i repository JPA per leggere e scrivere le entità.

	@Autowired
	private LibroRepository libroRepository;

	@Autowired
	private AutoreRepository autoreRepository;

	@Override
	public LibroDTO registra(LibroDTO dto) {
		// Valida i dati e carica l'autore indicato dal DTO.
		// Converte in entità, salva e restituisce il DTO creato.
		valida(dto);
		Autore autore = trovaAutore(dto.getAutoreId());
		Libro libro = LibroMapper.toEntity(dto);
		libro.setAutore(autore);
		return LibroMapper.toDTO(libroRepository.save(libro));
	}

	@Override
	public List<LibroDTO> elenco() {
		// Recupera dal repository tutte le entità Libro.
		// Converte ogni entità in DTO e restituisce la lista.
		return libroRepository.findAll().stream()
				.map(LibroMapper::toDTO)
				.toList();
	}

	@Override
	public LibroDTO cerca(Integer id) {
		// Recupera l'entità tramite il metodo privato trova.
		// Converte l'entità trovata in DTO per il controller.
		return LibroMapper.toDTO(trova(id));
	}

	@Override
	public LibroDTO modifica(Integer id, LibroDTO dto) {
		// Verifica che il libro esista e valida i dati del DTO.
		// Aggiorna i campi, salva e restituisce il DTO aggiornato.
		Libro libro = trova(id);
		valida(dto);
		Autore autore = trovaAutore(dto.getAutoreId());
		libro.setTitolo(dto.getTitolo());
		libro.setPrezzo(dto.getPrezzo());
		libro.setAutore(autore);
		return LibroMapper.toDTO(libroRepository.save(libro));
	}

	@Override
	public LibroDTO cancella(Integer id) {
		// Verifica che il libro esista e prepara il DTO di risposta.
		// Elimina l'entità dal database e restituisce il DTO rimosso.
		Libro libro = trova(id);
		LibroDTO dto = LibroMapper.toDTO(libro);
		libroRepository.delete(libro);
		return dto;
	}

	private Libro trova(Integer id) {
		// Cerca il libro nel database tramite il repository JPA.
		// Lancia LibroNotFoundException (404) se non esiste.
		return libroRepository.findById(id)
				.orElseThrow(() -> new LibroNotFoundException("Libro con id " + id + " non trovato"));
	}

	private Autore trovaAutore(Integer id) {
		// Cerca l'autore indicato nel DTO tramite il repository JPA.
		// Lancia AutoreNotFoundException (404) se non esiste.
		return autoreRepository.findById(id)
				.orElseThrow(() -> new AutoreNotFoundException("Autore con id " + id + " non trovato"));
	}

	private void valida(LibroDTO dto) {
		// Controlla che titolo e autoreId siano presenti.
		// Se manca uno dei due lancia LibroNonValidoException (400).
		if (dto.getTitolo() == null || dto.getTitolo().isBlank()) {
			throw new LibroNonValidoException("Il titolo e' obbligatorio");
		}
		if (dto.getAutoreId() == null) {
			throw new LibroNonValidoException("L'autore e' obbligatorio");
		}
	}
}
