package com.spring.apprubrica.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.apprubrica.dto.ContattoDTO;
import com.spring.apprubrica.dto.NomeCognomeDTO;
import com.spring.apprubrica.service.InterfaceContattoService;

@RestController
@RequestMapping("/rubriche/{idRubrica}/contatti")
public class ContattoController {
	// Espone gli endpoint REST per i contatti di una rubrica.
	// Il path contiene l'id della rubrica a cui appartengono.

	@Autowired
	private InterfaceContattoService service;

	@GetMapping
	public ResponseEntity<List<ContattoDTO>> elenco(@PathVariable Integer idRubrica) {
		// Risponde con tutti i contatti della rubrica indicata.
		// Avvolge la lista dei DTO in una risposta 200 OK.
		return ResponseEntity.ok(service.elenco(idRubrica));
	}

	@GetMapping("/count")
	public ResponseEntity<Long> conta(@PathVariable Integer idRubrica) {
		// Risponde con il numero di contatti registrati.
		// Avvolge il conteggio in una risposta 200 OK.
		return ResponseEntity.ok(service.conta(idRubrica));
	}

	@GetMapping("/preferiti")
	public ResponseEntity<List<ContattoDTO>> preferiti(@PathVariable Integer idRubrica) {
		// Risponde con tutti i contatti preferiti della rubrica.
		// Avvolge la lista dei DTO in una risposta 200 OK.
		return ResponseEntity.ok(service.preferiti(idRubrica));
	}

	@GetMapping("/numero/{numero}")
	public ResponseEntity<ContattoDTO> cercaPerNumero(@PathVariable Integer idRubrica,
			@PathVariable String numero) {
		// Risponde con il contatto che ha il numero indicato.
		// Avvolge il DTO trovato in una risposta 200 OK.
		return ResponseEntity.ok(service.cercaPerNumero(idRubrica, numero));
	}

	@GetMapping("/gruppo/{gruppo}")
	public ResponseEntity<List<NomeCognomeDTO>> cercaPerGruppo(@PathVariable Integer idRubrica,
			@PathVariable String gruppo) {
		// Risponde con nome e cognome dei contatti del gruppo.
		// Avvolge la lista delle proiezioni in una risposta 200 OK.
		return ResponseEntity.ok(service.cercaPerGruppo(idRubrica, gruppo));
	}

	@GetMapping("/gruppo/{gruppo}/count")
	public ResponseEntity<Long> contaGruppo(@PathVariable Integer idRubrica, @PathVariable String gruppo) {
		// Risponde con il numero di contatti del gruppo indicato.
		// Avvolge il conteggio in una risposta 200 OK.
		return ResponseEntity.ok(service.contaGruppo(idRubrica, gruppo));
	}

	@GetMapping("/{idContatto}")
	public ResponseEntity<ContattoDTO> cerca(@PathVariable Integer idRubrica,
			@PathVariable Integer idContatto) {
		// Risponde con il contatto indicato della rubrica.
		// Avvolge il DTO trovato in una risposta 200 OK.
		return ResponseEntity.ok(service.cerca(idRubrica, idContatto));
	}

	@PostMapping
	public ResponseEntity<ContattoDTO> crea(@PathVariable Integer idRubrica, @RequestBody ContattoDTO dto) {
		// Risponde a POST inserendo un nuovo contatto nella rubrica.
		// Restituisce 201 Created con il DTO del contatto salvato.
		return ResponseEntity.status(HttpStatus.CREATED).body(service.registra(idRubrica, dto));
	}

	@PutMapping("/{idContatto}")
	public ResponseEntity<ContattoDTO> modifica(@PathVariable Integer idRubrica,
			@PathVariable Integer idContatto, @RequestBody ContattoDTO dto) {
		// Risponde a PUT aggiornando tutti i campi del contatto.
		// Avvolge il DTO aggiornato in una risposta 200 OK.
		return ResponseEntity.ok(service.modifica(idRubrica, idContatto, dto));
	}

	@PutMapping("/{idContatto}/preferito")
	public ResponseEntity<ContattoDTO> rendiPreferito(@PathVariable Integer idRubrica,
			@PathVariable Integer idContatto) {
		// Risponde impostando il contatto come preferito.
		// Avvolge il DTO aggiornato in una risposta 200 OK.
		return ResponseEntity.ok(service.rendiPreferito(idRubrica, idContatto));
	}

	@DeleteMapping("/gruppo/{gruppo}")
	public ResponseEntity<Void> cancellaGruppo(@PathVariable Integer idRubrica, @PathVariable String gruppo) {
		// Risponde a DELETE eliminando tutti i contatti del gruppo.
		// Restituisce 204 No Content se l'operazione riesce.
		service.cancellaGruppo(idRubrica, gruppo);
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping("/{idContatto}")
	public ResponseEntity<Void> cancella(@PathVariable Integer idRubrica, @PathVariable Integer idContatto) {
		// Risponde a DELETE eliminando il contatto indicato.
		// Restituisce 204 No Content se l'operazione riesce.
		service.cancella(idRubrica, idContatto);
		return ResponseEntity.noContent().build();
	}
}
