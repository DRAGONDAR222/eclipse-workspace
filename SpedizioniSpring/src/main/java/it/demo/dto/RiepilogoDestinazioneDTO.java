package it.demo.dto;

public class RiepilogoDestinazioneDTO {
	
	private String denominazione; 
	private Long numeroSpedizioniChiuse;
	private Long pesoTotale;
	
	public RiepilogoDestinazioneDTO() {
		// TODO Auto-generated constructor stub
	}
	
	
	public RiepilogoDestinazioneDTO(String denominazione, Long numeroSpedizioniChiuse, Long pesoTotale) {
		super();
		this.denominazione = denominazione;
		this.numeroSpedizioniChiuse = numeroSpedizioniChiuse;
		this.pesoTotale = pesoTotale;
	}

	
	public String getDenominazione() {
		return denominazione;
	}
	public void setDenominazione(String denominazione) {
		this.denominazione = denominazione;
	}
	public Long getNumeroSpedizioniChiuse() {
		return numeroSpedizioniChiuse;
	}
	public void setNumeroSpedizioniChiuse(Long numeroSpedizioniChiuse) {
		this.numeroSpedizioniChiuse = numeroSpedizioniChiuse;
	}
	public Long getPesoTotale() {
		return pesoTotale;
	}
	public void setPesoTotale(Long pesoTotale) {
		this.pesoTotale = pesoTotale;
	}
	

}
