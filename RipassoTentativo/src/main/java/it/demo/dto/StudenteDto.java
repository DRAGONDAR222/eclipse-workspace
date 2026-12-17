package it.demo.dto;


public class StudenteDto {
	
	private Integer id;
	private Integer eta;
	private String nome;
	private Integer universitaId;
	
	
	public StudenteDto() {
		// TODO Auto-generated constructor stub
	}

	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getEta() {
		return eta;
	}
	public void setEta(Integer eta) {
		this.eta = eta;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Integer getUniversitaId() {
		return universitaId;
	}
	public void setUniversitaId(Integer universitaId) {
		this.universitaId = universitaId;
	}

}
