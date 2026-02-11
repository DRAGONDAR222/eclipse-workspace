package com.spring.stat.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.spring.stat.dao.CalcolatriceDAO;

public class ReportService {

	@Autowired
	private CalcolatriceDAO dao;
	
	public void getOccorenza(String operazione) {
		dao.getOccorrenze(operazione);
	}

	public void getTutteOccorenze() {
		dao.getTotaleOccorrenze();
	}
}
