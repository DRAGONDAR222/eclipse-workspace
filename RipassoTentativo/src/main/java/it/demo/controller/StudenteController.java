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

import it.demo.dto.StudenteDto;
import it.demo.service.StudenteService;

@RestController
@RequestMapping("/universita/{universitaId}/studenti")
public class StudenteController {

	@Autowired
	private StudenteService service;

	@GetMapping
	public ResponseEntity<List<StudenteDto>> elenco(@PathVariable Integer universitaId) {
		return ResponseEntity.ok(service.elenco(universitaId));
	}

	@GetMapping("/{id}")
	public ResponseEntity<StudenteDto> cerca(@PathVariable Integer universitaId, @PathVariable Integer id) {
		return ResponseEntity.ok(service.cerca(universitaId, id));
	}

	@PostMapping
	public ResponseEntity<StudenteDto> registra(@PathVariable Integer universitaId, @RequestBody StudenteDto dto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.registra(universitaId, dto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<StudenteDto> modifica(@PathVariable Integer universitaId, @PathVariable Integer id,
			@RequestBody StudenteDto dto) {
		return ResponseEntity.ok(service.modifica(universitaId, id, dto));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancella(@PathVariable Integer universitaId, @PathVariable Integer id) {
		service.cancella(universitaId, id);
		return ResponseEntity.noContent().build();
	}
}
