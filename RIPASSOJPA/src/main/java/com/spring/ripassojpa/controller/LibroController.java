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

import com.spring.ripassojpa.dto.LibroDTO;
import com.spring.ripassojpa.service.InterfaceLibroService;

@RestController
@RequestMapping("/libri")
public class LibroController {
	// Espone gli endpoint REST per i libri sotto il path /libri.
	// Usa ResponseEntity in ogni metodo per controllare status e corpo.

	@Autowired
	private InterfaceLibroService service;

	@GetMapping
	public ResponseEntity<List<LibroDTO>> elenco() {
		// Risponde a GET /libri chiedendo l'elenco al service.
		// Avvolge la lista dei DTO in una risposta 200 OK.
		return ResponseEntity.ok(service.elenco());
	}

	@GetMapping("/{id}")
	public ResponseEntity<LibroDTO> cerca(@PathVariable Integer id) {
		// Risponde a GET /libri/{id} leggendo l'id dal percorso.
		// Avvolge il DTO trovato in una risposta 200 OK.
		return ResponseEntity.ok(service.cerca(id));
	}

	@PostMapping
	public ResponseEntity<LibroDTO> crea(@RequestBody LibroDTO dto) {
		// Risponde a POST /libri leggendo il DTO dal body JSON.
		// Restituisce 201 Created con il DTO del libro salvato.
		return ResponseEntity.status(HttpStatus.CREATED).body(service.registra(dto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<LibroDTO> modifica(@PathVariable Integer id, @RequestBody LibroDTO dto) {
		// Risponde a PUT /libri/{id} con id dal percorso e DTO dal body.
		// Avvolge il DTO aggiornato in una risposta 200 OK.
		return ResponseEntity.ok(service.modifica(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancella(@PathVariable Integer id) {
		// Risponde a DELETE /libri/{id} eliminando il libro indicato.
		// Restituisce 204 No Content se l'operazione riesce.
		service.cancella(id);
		return ResponseEntity.noContent().build();
	}
}
