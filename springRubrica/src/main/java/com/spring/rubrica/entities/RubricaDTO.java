package com.spring.rubrica.entities;

import java.util.HashSet;
public class RubricaDTO {

	int id;
	String nome;
	int anno;
	HashSet<ContattoDTO> set;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	public RubricaDTO(int id, String nome, int anno, HashSet<ContattoDTO> set) {
		super();
		this.id = id;
		this.nome = nome;
		this.anno = anno;
		this.set = set;
	}
	public String getNome() {
		return nome;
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
	public HashSet<ContattoDTO> getLista() {
		return set;
	}
}
