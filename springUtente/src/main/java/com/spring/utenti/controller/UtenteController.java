package com.spring.utenti.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.utenti.entity.ErroreDTO;
import com.spring.utenti.entity.Utente;
import com.spring.utenti.service.UtenteService;

@RestController
@RequestMapping(path="/utenti")
public class UtenteController {

	@Autowired
	private UtenteService service;
	
	@GetMapping(path="/salva", consumes="application/json")
	public void salva(@RequestBody Utente utente) {
		 service.registra(utente);
	}
	
	@GetMapping(path="/cerca/{idUtente}", produces = "application/json")
	public Utente visualizza(@PathVariable int idUtente) {
		return service.cercaPerID(idUtente);
	}
	
	@GetMapping(path="/cancella/{idUtente}", produces = "application/json")
	public Utente cancella(@PathVariable int idUtente) {
		return service.cancellaUtente(idUtente);
	}
	
	@GetMapping(path="all",produces = "application/json")
	public List<Utente> visualizzaUtenti(){
		return service.ritornaUtenti();
	}
	
	@GetMapping(path="modificaMail/{idUtente}",produces = "application/json")
	public Utente modificaMail(@PathVariable int idUtente, String mail) {
		return service.modificaMail(mail, idUtente);
	}
	
	@GetMapping(path="numUtenti",produces = "application/json")
	public int getNumeroUtenti() {
		return service.contaUtenti();
	}
	
	@GetMapping(path="nomiUtenti",produces ="application/json")
	public List<String> getNomiUtenti(){
		return service.getNomiUtenti();
	}
	
	@GetMapping(path="cercaPerNome/{nome}",produces="application/json")
	public List<Utente> cercaPerNome(@PathVariable String nome){
		return service.cercaPerNome(nome);
	}
	
	// --------------- gestore degli errori ------------------------------------------
	
	@ExceptionHandler
	public ResponseEntity<ErroreDTO>  handler(RuntimeException ex){
		ErroreDTO errore = new ErroreDTO();
		errore.setMessage(ex.getMessage());
	
		return new ResponseEntity<ErroreDTO>(errore, HttpStatus.BAD_REQUEST);
	} 
	
}

