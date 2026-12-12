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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.spring.apprubrica.dto.IntestazioneRubricaDTO;
import com.spring.apprubrica.dto.ProprietariRubricheDTO;
import com.spring.apprubrica.dto.ProprietarioNumeroContattiDTO;
import com.spring.apprubrica.dto.RubricaDTO;
import com.spring.apprubrica.dto.RubricaPiuVecchiaDTO;
import com.spring.apprubrica.service.InterfaceRubricaService;

@RestController
@RequestMapping("/rubriche")
public class RubricaController {
	// Espone gli endpoint REST per le rubriche sotto il path /rubriche.
	// Usa ResponseEntity in ogni metodo per controllare status e corpo.

	@Autowired
	private InterfaceRubricaService service;

	@GetMapping
	public ResponseEntity<List<RubricaDTO>> elenco() {
		// Risponde a GET /rubriche chiedendo l'elenco al service.
		// Avvolge la lista dei DTO in una risposta 200 OK.
		return ResponseEntity.ok(service.elenco());
	}

	@GetMapping("/proprietari")
	public ResponseEntity<ProprietariRubricheDTO> proprietari() {
		// Risponde con i nomi dei proprietari e il totale delle rubriche.
		// Avvolge il DTO di riepilogo in una risposta 200 OK.
		return ResponseEntity.ok(service.proprietari());
	}

	@GetMapping("/piu-vecchia")
	public ResponseEntity<RubricaPiuVecchiaDTO> piuVecchia() {
		// Risponde con proprietario e anno della rubrica più vecchia.
		// Avvolge il DTO di proiezione in una risposta 200 OK.
		return ResponseEntity.ok(service.piuVecchia());
	}

	@GetMapping("/anni")
	public ResponseEntity<List<Integer>> anniCreazione() {
		// Risponde con gli anni di creazione in ordine crescente.
		// Avvolge la lista degli anni in una risposta 200 OK.
		return ResponseEntity.ok(service.anniCreazione());
	}

	@GetMapping("/{id}")
	public ResponseEntity<RubricaDTO> cerca(@PathVariable Integer id) {
		// Risponde a GET /rubriche/{id} leggendo l'id dal percorso.
		// Avvolge il DTO trovato in una risposta 200 OK.
		return ResponseEntity.ok(service.cerca(id));
	}

	@GetMapping("/{id}/intestazione")
	public ResponseEntity<IntestazioneRubricaDTO> intestazione(@PathVariable Integer id) {
		// Risponde con proprietario e anno della rubrica indicata.
		// Avvolge la proiezione in una risposta 200 OK.
		return ResponseEntity.ok(service.intestazione(id));
	}

	@GetMapping("/{id}/numero-contatti")
	public ResponseEntity<ProprietarioNumeroContattiDTO> numeroContatti(@PathVariable Integer id) {
		// Risponde con proprietario e numero di contatti della rubrica.
		// Avvolge la proiezione in una risposta 200 OK.
		return ResponseEntity.ok(service.proprietarioNumeroContatti(id));
	}

	@PostMapping
	public ResponseEntity<RubricaDTO> crea(@RequestBody RubricaDTO dto) {
		// Risponde a POST /rubriche leggendo il DTO dal body JSON.
		// Restituisce 201 Created con il DTO della rubrica salvata.
		return ResponseEntity.status(HttpStatus.CREATED).body(service.registra(dto));
	}

	@PutMapping("/{id}/proprietario")
	public ResponseEntity<RubricaDTO> modificaProprietario(@PathVariable Integer id,
			@RequestParam String nomeProprietario) {
		// Risponde a PUT /rubriche/{id}/proprietario col nuovo nome.
		// Avvolge il DTO aggiornato in una risposta 200 OK.
		return ResponseEntity.ok(service.modificaProprietario(id, nomeProprietario));
	}

	@PutMapping("/{id}/anno")
	public ResponseEntity<RubricaDTO> modificaAnno(@PathVariable Integer id, @RequestParam Integer annoCreazione) {
		// Risponde a PUT /rubriche/{id}/anno col nuovo anno.
		// Avvolge il DTO aggiornato in una risposta 200 OK.
		return ResponseEntity.ok(service.modificaAnno(id, annoCreazione));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancella(@PathVariable Integer id) {
		// Risponde a DELETE /rubriche/{id} eliminando la rubrica.
		// Restituisce 204 No Content se l'operazione riesce.
		service.cancella(id);
		return ResponseEntity.noContent().build();
	}
}
