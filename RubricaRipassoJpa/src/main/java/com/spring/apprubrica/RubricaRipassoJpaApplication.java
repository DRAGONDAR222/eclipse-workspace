package com.spring.apprubrica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RubricaRipassoJpaApplication {
	// Classe di avvio dell'applicazione Spring Boot.
	// Abilita la scansione dei componenti e la configurazione automatica.

	public static void main(String[] args) {
		// Avvia il contesto Spring Boot con i parametri ricevuti.
		// Da qui partono web server, JPA e i repository.
		SpringApplication.run(RubricaRipassoJpaApplication.class, args);
	}
}
