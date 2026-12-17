package it.demo.dto;

import java.util.ArrayList;
import java.util.List;


public class DestinazioneDTO {

	private Integer id;
	private String denominazione;
	private List<SpedizioneDto> spedizioni = new ArrayList<SpedizioneDto>();
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getDenominazione() {
		return denominazione;
	}
	public void setDenominazione(String denominazione) {
		this.denominazione = denominazione;
	}
	public List<SpedizioneDto> getSpedizioni() {
		return spedizioni;
	}
	public void setSpedizioni(List<SpedizioneDto> spedizioni) {
		this.spedizioni = spedizioni;
	}
 
	public DestinazioneDTO() {
		// TODO Auto-generated constructor stub
	}
}
