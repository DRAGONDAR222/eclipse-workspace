package com.spring.rubrica.entities;

public class RubricaNomeAnnoDTO {
	String nome;
	int anno;
	public RubricaNomeAnnoDTO(String nome, int anno) {
		super();
		this.nome = nome;
		this.anno = anno;
	}
	public String getNome() {
		return nome;
	}
	public int getAnno() {
		return anno;
	}
}
