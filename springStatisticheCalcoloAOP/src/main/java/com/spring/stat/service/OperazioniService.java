package com.spring.stat.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.stat.dao.CalcolatriceDAO;

@Service
public class OperazioniService {
	
	@Autowired
	private CalcolatriceDAO dao;

	public Double somma(double a, double b) {
		return dao.eseguiOperazione(a, b, "somma");
	}
	public Double sottrai(double a, double b) {
		return dao.eseguiOperazione(a, b, "sottrazione");
	}
	public Double moltiplica(double a, double b) {
		return dao.eseguiOperazione(a, b, "moltiplicazione");
	}
	public Double dividi(double a, double b) {
		return dao.eseguiOperazione(a, b, "divisione");
	}
}
