package it.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.demo.dto.RiepilogoDestinazioneDTO;
import it.demo.service.DestinazioneService;

@RestController
@RequestMapping("/destinazioni")
public class DestinazioniController {

	@Autowired
	DestinazioneService service;

	@GetMapping("/riepilogo-spedizioni")
	public ResponseEntity<List<RiepilogoDestinazioneDTO>> riepilogoSpedizioni() {
		return ResponseEntity.ok(service.riepilogo());
	}
}
