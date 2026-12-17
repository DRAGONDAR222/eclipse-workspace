package it.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.demo.dto.ColloDTO;
import it.demo.dto.RiepilogoSpedizioneDTO;
import it.demo.dto.SpedizioneDto;
import it.demo.service.SpedizioneService;

@RestController
@RequestMapping("/spedizioni")
public class SpedizioniController {

	@Autowired
	SpedizioneService service;

	@PostMapping
	public ResponseEntity<SpedizioneDto> registra(@RequestParam Integer destinazione_id) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.registra(destinazione_id));
	}

	@PostMapping("/{id}/colli")
	public ResponseEntity<SpedizioneDto> aggiungiCollo(@PathVariable Integer id, @RequestBody ColloDTO dto) {
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(service.AggiungiCollo(id, dto.getDescrizione(), dto.getPesoGr()));
	}

	@GetMapping("/{id}/riepilogo")
	public ResponseEntity<RiepilogoSpedizioneDTO> riepilogo(@PathVariable Integer id) {
		return ResponseEntity.ok(service.riepilogo(id));
	}

	@PatchMapping("/{id}")
	public ResponseEntity<SpedizioneDto> chiudi(@PathVariable Integer id, @RequestBody SpedizioneDto dto) {
		return ResponseEntity.ok(service.chiudi(id, dto.getStato()));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> elimina(@PathVariable Integer id) {
		service.elimina(id);
		return ResponseEntity.noContent().build();
	}
}
