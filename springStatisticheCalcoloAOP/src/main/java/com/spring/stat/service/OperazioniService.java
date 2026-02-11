package com.spring.stat.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.stat.dao.CalcolatriceDAO;

@Service
public class OperazioniService {
	
	@Autowired
	private CalcolatriceDAO dao;

	public void somma(double a, double b) {
		dao.eseguiOperazione(a, b, "somma");
	}
	public void sottrai(double a, double b) {
		dao.eseguiOperazione(a, b, "sottrazione");
	}
	public void moltiplica(double a, double b) {
		dao.eseguiOperazione(a, b, "moltiplicazione");
	}
	public void dividi(double a, double b) {
		dao.eseguiOperazione(a, b, "divisione");
	}
}
