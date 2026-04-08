package com.spring.azienda.dto;

public class PostoAutoDTO {
	Integer id;
	String posizione;

	public PostoAutoDTO() {
		// TODO Auto-generated constructor stub
	}

	public PostoAutoDTO(Integer id, String posizione) {
		super();
		this.id = id;
		this.posizione = posizione;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPosizione() {
		return posizione;
	}

	public void setPosizione(String posizione) {
		this.posizione = posizione;
	}
}
