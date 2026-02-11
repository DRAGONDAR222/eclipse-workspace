package com.spring.rubrica.entities;

import java.util.HashSet;

public class NomiENumeroProprietariRubricheDTO {

	HashSet<String> nomi;
	int num;
	public NomiENumeroProprietariRubricheDTO(HashSet<String> nomi, int num) {
		super();
		this.nomi = nomi;
		this.num = num;
	}
	public HashSet<String> getNomi() {
		return nomi;
	}
	public int getNum() {
		return num;
	}
}
