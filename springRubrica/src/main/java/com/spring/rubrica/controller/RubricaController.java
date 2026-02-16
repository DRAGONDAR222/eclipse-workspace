package com.spring.rubrica.controller;

import java.util.List;
import java.util.Optional;
import java.util.HashSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.spring.rubrica.entities.*;
import com.spring.rubrica.service.RubricaService;

@RestController
@RequestMapping("/rubriche")
public class RubricaController {

    @Autowired
    private RubricaService service;

    @GetMapping(path = "/salva", consumes = "application/json")
    public void salva(@RequestBody RubricaDTO rubrica) {
        service.registra(rubrica);
    }

    @GetMapping("/cancella/{id}")
    public RubricaDTO cancella(@PathVariable int id) {
        return service.cancellaRubrica(id);
    }

    @GetMapping("/all")
    public List<RubricaDTO> visualizzaTutte() {
        return service.ritornaRubriche();
    }

    @GetMapping("/proprietarioAnno/{id}")
    public RubricaNomeAnnoDTO proprietarioAnno(@PathVariable int id) {
        return service.ritornaProprietarioEAnno(id).orElse(null);
    }

    @GetMapping("/modificaNome/{id}")
    public RubricaDTO modificaNome(@PathVariable int id, @RequestParam String nome) {
        RubricaDTO r = service.cercaPerId(id);
        return service.modificaNomeProprietario(r, nome);
    }

    @GetMapping("/modificaAnno/{id}")
    public RubricaDTO modificaAnno(@PathVariable int id, @RequestParam int anno) {
        RubricaDTO r = service.cercaPerId(id);
        return service.modificaAnno(r, anno);
    }

    @GetMapping("/nomiENumero")
    public NomiENumeroProprietariRubricheDTO nomiENumero() {
        return service.ritornaNomiENumero();
    }

    @GetMapping("/rubricaPiuVecchia")
    public Optional<RubricaNomeAnnoDTO> rubricaPiuVecchia() {
        return service.ritornaProprietarioEAnnoRubricaPiuVecchia();
    }

    @GetMapping("/anniCreazione")
    public List<Integer> anniCreazione() {
        return service.ritornaAnniCreazione();
    }

    @GetMapping(path = "/{rubricaId}/aggiungiContatto", consumes = "application/json")
    public RubricaDTO aggiungiContatto(@PathVariable int rubricaId, @RequestBody ContattoDTO contatto) {
        return service.aggiungiContatto(rubricaId, contatto);
    }

    @GetMapping("/{rubricaId}/contatto/{contattoId}")
    public ContattoDTO visualizzaContatto(@PathVariable int rubricaId, @PathVariable int contattoId) {
        return service.cercaContattoPerId(rubricaId, contattoId);
    }

	@GetMapping(path = "/{rubricaId}/modificaContatto", consumes = "application/json")
	public ContattoDTO modificaContatto(@PathVariable int rubricaId, @RequestBody ContattoDTO contatto) {
	    return service.modificaContatto(rubricaId, contatto);
	}

    @GetMapping("/{rubricaId}/cancellaContatto/{contattoId}")
    public boolean cancellaContatto(@PathVariable int rubricaId, @PathVariable int contattoId) {
        return service.cancellaContatto(rubricaId, contattoId);
    }

    @GetMapping("/{rubricaId}/contatti")
    public HashSet<ContattoDTO> tuttiContatti(@PathVariable int rubricaId) {
        return service.ritornaTuttiContatti(rubricaId);
    }

    @GetMapping("/{rubricaId}/numeroContatti")
    public int numeroContatti(@PathVariable int rubricaId) {
        return service.numeroContatti(rubricaId);
    }

    @GetMapping("/{rubricaId}/cercaPerNumero/{numero}")
    public ContattoDTO cercaPerNumero(@PathVariable int rubricaId, @PathVariable int numero) {
        return service.cercaContattoPerNumero(rubricaId, numero);
    }

    @GetMapping("/{rubricaId}/contattiDiGruppo")
    public List<ContattoNomeNumeroDTO> contattiDiGruppo(@PathVariable int rubricaId, @RequestParam String gruppo) {
        return service.contattiDiGruppo(rubricaId, gruppo);
    }

    @GetMapping("/{rubricaId}/numeroContattiDiGruppo")
    public long numeroContattiDiGruppo(@PathVariable int rubricaId, @RequestParam String gruppo) {
        return service.numeroContattiDiGruppo(rubricaId, gruppo);
    }

    @GetMapping("/{rubricaId}/cancellaGruppo")
    public boolean cancellaGruppo(@PathVariable int rubricaId, @RequestParam String gruppo) {
        return service.cancellaGruppo(rubricaId, gruppo);
    }

    @GetMapping("/{rubricaId}/rendiPreferito/{contattoId}")
    public boolean rendiPreferito(@PathVariable int rubricaId, @PathVariable int contattoId) {
        return service.rendiPreferito(rubricaId, contattoId);
    }

    @GetMapping("/{rubricaId}/contattiPreferiti")
    public List<ContattoDTO> contattiPreferiti(@PathVariable int rubricaId) {
        return service.contattiPreferiti(rubricaId);
    }

    @GetMapping("/{rubricaId}/nomeENumeroContatti")
    public RubricaNomeNumeroContattiDTO nomeENumeroContatti(@PathVariable int rubricaId) {
        return service.nomeENumeroContatti(rubricaId);
    }
    
	// --------------- gestore degli errori ------------------------------------------
	
	@ExceptionHandler
	public ResponseEntity<ErroreDTO>  handler(RuntimeException ex){
		ErroreDTO errore = new ErroreDTO();
		errore.setMessage(ex.getMessage());
	
		return new ResponseEntity<ErroreDTO>(errore, HttpStatus.BAD_REQUEST);
	} 
    
    
}
