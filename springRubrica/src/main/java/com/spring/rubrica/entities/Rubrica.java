package com.spring.rubrica.entities;

import java.util.HashSet;
import java.util.stream.Collectors;

import com.spring.rubrica.service.DTOConverter;

public class Rubrica {

	int id;
	String nome;
	int anno;
	HashSet<Contatto> set;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Rubrica(int id, String nome, int anno) {
		super();
		this.id = id;
		this.nome = nome;
		this.anno = anno;
		this.set = new HashSet<Contatto>();
	}
	public String getNome() {
		return nome;
	}
	public Rubrica(int id, String nome, int anno, HashSet<Contatto> set) {
		super();
		this.id = id;
		this.nome = nome;
		this.anno = anno;
		this.set = set;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getAnno() {
		return anno;
	}
	public void setAnno(int anno) {
		this.anno = anno;
	}
	public HashSet<Contatto> getLista() {
		return set;
	}
	public void setLista(HashSet<Contatto> set) {
		this.set = set;
	}
	public void setListaDaDto(HashSet<ContattoDTO> set) {
	    this.set=set.stream()
	            .map(DTOConverter::daDtoAdEntity)
	            .collect(Collectors.toCollection(HashSet::new));
	}
	public void addContatto(Contatto c) {
		this.set.add(c);
	}
	public void addcontatto(ContattoDTO cdto) {
		Contatto c = DTOConverter.daDtoAdEntity(cdto);
		this.set.add(c);
	}
}
