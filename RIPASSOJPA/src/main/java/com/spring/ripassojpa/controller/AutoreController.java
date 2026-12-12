package com.spring.ripassojpa.controller;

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

import com.spring.ripassojpa.dto.AutoreDTO;
import com.spring.ripassojpa.service.InterfaceAutoreService;

@RestController
@RequestMapping("/autori")
public class AutoreController {
	// Espone gli endpoint REST per gli autori sotto il path /autori.
	// Usa ResponseEntity in ogni metodo per controllare status e corpo.

	@Autowired
	private InterfaceAutoreService service;

	@GetMapping
	public ResponseEntity<List<AutoreDTO>> elenco() {
		// Risponde a GET /autori chiedendo l'elenco al service.
		// Avvolge la lista dei DTO in una risposta 200 OK.
		return ResponseEntity.ok(service.elenco());
	}

	@GetMapping("/{id}")
	public ResponseEntity<AutoreDTO> cerca(@PathVariable Integer id) {
		// Risponde a GET /autori/{id} leggendo l'id dal percorso.
		// Avvolge il DTO trovato in una risposta 200 OK.
		return ResponseEntity.ok(service.cerca(id));
	}

	@PostMapping
	public ResponseEntity<AutoreDTO> crea(@RequestBody AutoreDTO dto) {
		// Risponde a POST /autori leggendo il DTO dal body JSON.
		// Restituisce 201 Created con il DTO dell'autore salvato.
		return ResponseEntity.status(HttpStatus.CREATED).body(service.registra(dto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<AutoreDTO> modifica(@PathVariable Integer id, @RequestBody AutoreDTO dto) {
		// Risponde a PUT /autori/{id} con id dal percorso e DTO dal body.
		// Avvolge il DTO aggiornato in una risposta 200 OK.
		return ResponseEntity.ok(service.modifica(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancella(@PathVariable Integer id) {
		// Risponde a DELETE /autori/{id} eliminando l'autore indicato.
		// Restituisce 204 No Content; 409 se l'autore ha libri collegati.
		service.cancella(id);
		return ResponseEntity.noContent().build();
	}
}
