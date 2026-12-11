package com.spring.ripasso;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RipassoApplication {
	// Configura l'applicazione Spring Boot e attiva la scansione dei componenti.
	// Rileva dao, service, controller e handler sotto il package com.spring.ripasso.

	public static void main(String[] args) {
		// Avvia il contesto Spring con questa classe di configurazione.
		// Passa a SpringApplication gli argomenti ricevuti dalla riga di comando.
		SpringApplication.run(RipassoApplication.class, args);
	}

}
