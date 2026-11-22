package it.demo.catalogo.dto;



public class ProdottoDTO {


	private int idProdotto;
	private String nomeProdotto;
	private int quantita;
	private double prezzo;
	
	private int versione;
	
	public ProdottoDTO(int idProdotto, String nomeProdotto, int quantità, double prezzo, int versione) {
		super();
		this.idProdotto = idProdotto;
		this.nomeProdotto = nomeProdotto;
		this.quantita = quantità;
		this.prezzo = prezzo;
		this.versione = versione;
	}


	public int getIdProdotto() {
		return idProdotto;
	}


	public void setIdProdotto(int idProdotto) {
		this.idProdotto = idProdotto;
	}


	public String getNomeProdotto() {
		return nomeProdotto;
	}


	public void setNomeProdotto(String nomeProdotto) {
		this.nomeProdotto = nomeProdotto;
	}


	public int getQuantità() {
		return quantita;
	}


	public void setQuantità(int quantità) {
		this.quantita = quantità;
	}


	public double getPrezzo() {
		return prezzo;
	}


	public void setPrezzo(double prezzo) {
		this.prezzo = prezzo;
	}


	public int getVersione() {
		return versione;
	}


	public void setVersione(int versione) {
		this.versione = versione;
	}


	public ProdottoDTO() {}



}
