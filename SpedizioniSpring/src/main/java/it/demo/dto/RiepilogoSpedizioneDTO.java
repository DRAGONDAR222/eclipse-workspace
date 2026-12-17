package it.demo.dto;

public class RiepilogoSpedizioneDTO {
	private Integer id;
	private Integer numeroColli;
	private Integer pesoTotaleGr;
	
	public RiepilogoSpedizioneDTO() {
		// TODO Auto-generated constructor stub
	}

	
	public RiepilogoSpedizioneDTO(Integer id, Integer numeroColli, Integer pesoTotaleGr) {
		super();
		this.id = id;
		this.numeroColli = numeroColli;
		this.pesoTotaleGr = pesoTotaleGr;
	}


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getNumeroColli() {
		return numeroColli;
	}

	public void setNumeroColli(Integer numeroColli) {
		this.numeroColli = numeroColli;
	}

	public Integer getPesoTotaleGr() {
		return pesoTotaleGr;
	}

	public void setPesoTotaleGr(Integer pesoTotaleGr) {
		this.pesoTotaleGr = pesoTotaleGr;
	}
	
	
}
