package com.spring.utenti.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.utenti.dao.DAOUtenteMappa;
import com.spring.utenti.entity.Utente;


@Service
public class UtenteService {
	
	@Autowired
	private DAOUtenteMappa dao;
		
	public boolean registra(Utente utente) {
//		System.out.println("registrazione effettuata " + utente);
		return dao.insert(utente);
	}
	
	public Utente cercaPerID(int idUtente) {
//		return new Utente("mario","rossi","red@mail.com","112233",idUtente);
		return dao.selectById(idUtente);
	}
	
	public Utente cancellaUtente(int idUtente) {
		return dao.delete(idUtente);
	}
	
	public List<Utente> ritornaUtenti(){
		return dao.selectAll();
	}
	
	public Utente modificaMail(String mail,int idUtente) {
		Utente ut = dao.selectById(idUtente);
		ut.setMail(mail);
		return ut;
	}
	
	public int contaUtenti(){
		int count = 0;
		for (Utente ut : dao.selectAll() ) {
			count += 1;
		}
		return count;
	}
	
	public List<String> getNomiUtenti(){
		List<String> nomi = new ArrayList<String>();
		for (Utente ut : dao.selectAll() ) {
			nomi.add( ut.getNome());
		}
		return nomi;
	}
	
	public List<Utente> cercaPerNome(String nome) {
		List<Utente> utenti= new ArrayList<Utente>();
		for (Utente ut : dao.selectAll() ) {
			utenti.add(ut);
		}
		return utenti;
	}
	
}
