package com.spring.ripassojpa.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.spring.ripassojpa.dto.AutoreDTO;
import com.spring.ripassojpa.dto.LibroDTO;
import com.spring.ripassojpa.service.InterfaceAutoreService;
import com.spring.ripassojpa.service.InterfaceLibroService;

@Component
public class DataInitializer implements CommandLineRunner {
	// Popola il database all'avvio con autori e libri di esempio.
	// Evita di reinserire i dati se la tabella dei libri è già piena.

	@Autowired
	private InterfaceAutoreService autoreService;

	@Autowired
	private InterfaceLibroService libroService;

	@Override
	public void run(String... args) {
		// Controlla se il database contiene già libri o autori.
		// In caso affermativo non inserisce nulla e termina.
		if (!libroService.elenco().isEmpty() || !autoreService.elenco().isEmpty()) {
			return;
		}

		// Inserisce due autori di esempio tramite il service.
		// Salva i DTO restituiti per usare gli id generati dal database.
		AutoreDTO eco = autoreService.registra(new AutoreDTO(null, "Umberto Eco", "Italia"));
		AutoreDTO orwell = autoreService.registra(new AutoreDTO(null, "George Orwell", "Regno Unito"));

		// Inserisce tre libri collegati agli autori appena creati.
		// Il service verifica che l'autoreId esista prima del salvataggio.
		libroService.registra(new LibroDTO(null, "Il nome della rosa", 14.5, eco.getId(), null));
		libroService.registra(new LibroDTO(null, "1984", 12.0, orwell.getId(), null));
		libroService.registra(new LibroDTO(null, "Il piccolo principe", 9.9, orwell.getId(), null));
	}
}
