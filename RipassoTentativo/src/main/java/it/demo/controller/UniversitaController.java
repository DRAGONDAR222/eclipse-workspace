package it.demo.controller;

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

import it.demo.dto.UniversitaDto;
import it.demo.service.UniversitaService;

@RestController
@RequestMapping("/universita")
public class UniversitaController {

	@Autowired
	private UniversitaService service;

	@GetMapping
	public ResponseEntity<List<UniversitaDto>> elenco() {
		return ResponseEntity.ok(service.elenco());
	}

	@GetMapping("/{id}")
	public ResponseEntity<UniversitaDto> cerca(@PathVariable Integer id) {
		return ResponseEntity.ok(service.cerca(id));
	}

	@PostMapping
	public ResponseEntity<UniversitaDto> registra(@RequestBody UniversitaDto dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.registra(dto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<UniversitaDto> modifica(@PathVariable Integer id, @RequestBody UniversitaDto dto) {
		return ResponseEntity.ok(service.modifica(id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancella(@PathVariable Integer id) {
		service.cancella(id);
		return ResponseEntity.noContent().build();
	}
}
