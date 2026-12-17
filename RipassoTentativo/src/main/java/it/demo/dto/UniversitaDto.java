package it.demo.dto;

import java.util.ArrayList;
import java.util.List;


public class UniversitaDto {
	
	private Integer id;
	private String nome;
	private List<StudenteDto> studenti = new ArrayList<>();
	
	public UniversitaDto() {
		// TODO Auto-generated constructor stub
	}
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<StudenteDto> getStudenti() {
		return studenti;
	}

	public void setStudenti(List<StudenteDto> studenti) {
		this.studenti = studenti;
	}


}
