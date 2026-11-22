package it.demo.catalogo.service.client;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import it.demo.catalogo.dto.ProdottoDTO;
import it.demo.catalogo.service.CatalogoService;

@Service
public class CatalogoConsumer {

    private final CatalogoService catalogoService;

    public CatalogoConsumer(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    @KafkaListener(topics = "prodotti-topic", groupId = "catalogo-rd-group")
    public void consume(ProdottoDTO prodottoDTO) {
        System.out.println("Messaggio ricevuto da Kafka: " + prodottoDTO);
        // Qui aggiorni il DB locale con i dati ricevuti
        catalogoService.aggiornaProdotto(prodottoDTO);
    }
}