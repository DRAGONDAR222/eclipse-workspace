package it.demo.catalogo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Version;

@Entity
public class Prodotto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idProdotto;
	private String nomeProdotto;
	private int quantita;
	private double prezzo;
	
	@Version
	private int versione;
	
	public Prodotto(int idProdotto, String nomeProdotto, int quantità, double prezzo, int versione) {
		super();
		this.idProdotto = idProdotto;
		this.nomeProdotto = nomeProdotto;
		this.quantita = quantità;
		this.prezzo = prezzo;
		this.versione = versione;
	}

	public Prodotto( String nomeProdotto, int quantità, double prezzo, int versione) {
		super();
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


	public Prodotto() {}



}
