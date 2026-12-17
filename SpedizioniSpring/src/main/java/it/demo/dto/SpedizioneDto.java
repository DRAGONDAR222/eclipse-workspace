package it.demo.dto;

import java.util.ArrayList;
import java.util.List;


public class SpedizioneDto {

	private Integer id;
	private String stato;
	private Integer destinazione_id;
	private List<ColloDTO> colli =  new ArrayList<ColloDTO>();
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getStato() {
		return stato;
	}
	public void setStato(String stato) {
		this.stato = stato;
	}
	public Integer getDestinazione_id() {
		return destinazione_id;
	}
	public void setDestinazione_id(Integer destinazione_id) {
		this.destinazione_id = destinazione_id;
	}
	public List<ColloDTO> getColli() {
		return colli;
	}
	public void setColli(List<ColloDTO> colli) {
		this.colli = colli;
	}
	
	
	public SpedizioneDto() {
		// TODO Auto-generated constructor stub
	}
}
