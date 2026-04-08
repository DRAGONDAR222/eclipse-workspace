package it.demo.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Size;
import jakarta.persistence.JoinColumn;


@Entity
public class ContoCorrente {
	@Id
	Integer numeroConto;
	Double saldo;
	Date dataApertura;
	@Size(min = 1, max = 2)
    @ManyToMany
    @JoinTable(
        name = "conto_utente",
        joinColumns = @JoinColumn(name = "conto_id"),
        inverseJoinColumns = @JoinColumn(name = "utente_id")
    )
    private List<Utente> utenti = new ArrayList<>();
	@Size(min = 1)
	@OneToMany(mappedBy = "contoCorrente")
	private List<Movimento> movimenti = new ArrayList<>();
	
	
    public List<Utente> getUtenti() {
		return utenti;
	}

	public void setUtenti(List<Utente> utenti) {
		this.utenti = utenti;
	}

	public ContoCorrente() {
		// TODO Auto-generated constructor stub
	}
    
	public ContoCorrente(Integer numeroConto, Double saldo, Date dataApertura, List<Utente> utenti) {
	    this.numeroConto = numeroConto;
	    this.saldo = saldo;
	    this.dataApertura = dataApertura;
	    this.utenti = utenti;
	}
	
	public ContoCorrente(Integer numeroConto, Double saldo, Date dataApertura,
	            List<Utente> utenti, List<Movimento> movimenti) {
	this.numeroConto = numeroConto;
	this.saldo = saldo;
	this.dataApertura = dataApertura;
	this.utenti = utenti != null ? utenti : new ArrayList<>();
	this.movimenti = movimenti != null ? movimenti : new ArrayList<>();
	}
	
	@Override
	public String toString() {
		return "ContoCorrente [numeroConto=" + numeroConto + ", saldo=" + saldo + ", dataApertura=" + dataApertura
				+ "]";
	}
	public Integer getNumeroConto() {
		return numeroConto;
	}
	public void setNumeroConto(Integer numeroConto) {
		this.numeroConto = numeroConto;
	}
	public Double getSaldo() {
		return saldo;
	}
	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}
	public Date getDataApertura() {
		return dataApertura;
	}
	public void setDataApertura(Date dataApertura) {
		this.dataApertura = dataApertura;
	}

}
