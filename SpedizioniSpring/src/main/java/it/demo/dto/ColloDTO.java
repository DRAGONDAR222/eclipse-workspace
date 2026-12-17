package it.demo.dto;



public class ColloDTO {

	private Integer id;
	private String descrizione;
	private Integer pesoGr;
	private Integer spedizione_id;
	
	public ColloDTO() {
		// TODO Auto-generated constructor stub
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public Integer getPesoGr() {
		return pesoGr;
	}

	public void setPesoGr(Integer pesoGr) {
		this.pesoGr = pesoGr;
	}

	public Integer getSpedizione_id() {
		return spedizione_id;
	}

	public void setSpedizione_id(Integer spedizione_id) {
		this.spedizione_id = spedizione_id;
	}
}
