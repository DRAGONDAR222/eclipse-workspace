package com.spring.ripasso.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.ripasso.dao.InterfaceLibroDAO;
import com.spring.ripasso.dto.LibroDTO;
import com.spring.ripasso.entity.Libro;
import com.spring.ripasso.exception.LibroNonValidoException;
import com.spring.ripasso.exception.LibroNotFoundException;
import com.spring.ripasso.mapper.LibroMapper;

@Service
public class LibroService implements InterfaceLibroService {
	// Implementa la logica di business lavorando solo con DTO.
	// Converte i DTO in entità tramite il mapper e delega al DAO.

	@Autowired
	private InterfaceLibroDAO dao;

	@Override
	public LibroDTO registra(LibroDTO dto) {
		// Valida i dati del DTO ricevuto dal controller.
		// Converte in entità, salva dal DAO e restituisce il DTO creato.
		valida(dto);
		Libro salvato = dao.insert(LibroMapper.toEntity(dto));
		return LibroMapper.toDTO(salvato);
	}

	@Override
	public List<LibroDTO> elenco() {
		// Recupera dal DAO tutte le entità Libro.
		// Converte ogni entità in DTO e restituisce la lista.
		return dao.findAll().stream()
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
		// Verifica che l'entità esista e valida i dati del DTO.
		// Aggiorna i campi dell'entità, salva e restituisce il DTO.
		Libro esistente = trova(id);
		valida(dto);
		Libro aggiornato = LibroMapper.toEntity(dto);
		esistente.setTitolo(aggiornato.getTitolo());
		esistente.setAutore(aggiornato.getAutore());
		esistente.setPrezzo(aggiornato.getPrezzo());
		return LibroMapper.toDTO(dao.update(esistente));
	}

	@Override
	public LibroDTO cancella(Integer id) {
		// Verifica che l'entità esista prima della rimozione.
		// Elimina dal DAO e restituisce il DTO del libro rimosso.
		trova(id);
		return LibroMapper.toDTO(dao.delete(id));
	}

	private Libro trova(Integer id) {
		// Recupera il libro dal DAO usando l'id indicato.
		// Lancia LibroNotFoundException (404) se non esiste.
		Libro libro = dao.findById(id);
		if (libro == null) {
			throw new LibroNotFoundException("Libro con id " + id + " non trovato");
		}
		return libro;
	}

	private void valida(LibroDTO dto) {
		// Controlla che il titolo del DTO sia presente e non vuoto.
		// Se manca lancia LibroNonValidoException (400).
		if (dto.getTitolo() == null || dto.getTitolo().isBlank()) {
			throw new LibroNonValidoException("Il titolo e' obbligatorio");
		}
	}
}
