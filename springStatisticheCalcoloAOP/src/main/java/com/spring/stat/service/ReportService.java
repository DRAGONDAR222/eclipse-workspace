package com.spring.stat.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.spring.stat.dao.CalcolatriceDAO;

public class ReportService {

	@Autowired
	private CalcolatriceDAO dao;
	
	public Integer getOccorenza(String operazione) {
		return dao.getOccorrenze(operazione);
	}

	public Integer getTutteOccorenze() {
		return dao.getTotaleOccorrenze();
	}
}
