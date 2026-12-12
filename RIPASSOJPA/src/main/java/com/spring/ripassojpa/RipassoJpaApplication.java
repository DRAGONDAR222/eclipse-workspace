package com.spring.ripassojpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RipassoJpaApplication {
	// Classe di avvio dell'applicazione Spring Boot.
	// Abilita la scansione dei componenti e la configurazione automatica.

	public static void main(String[] args) {
		// Avvia il contesto Spring Boot con i parametri ricevuti.
		// Da qui partono web server, JPA e DataInitializer.
		SpringApplication.run(RipassoJpaApplication.class, args);
	}
}
