package it.demo.entity;

import java.util.Date;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Positive;

@Entity
public class Movimento {
@Id
Integer idMovimento;
@Positive
Integer importo;
Date dataOperazione;
@ManyToOne
@JoinColumn(name = "conto_id", nullable = false)
private ContoCorrente contoCorrente;

@Override
public String toString() {
	return "Movimento [idMovimento=" + idMovimento + ", tipo=" + tipo + ", importo=" + importo + ", dataOperazione="
			+ dataOperazione + "]";
}
public Movimento() {}

public Movimento(Integer idMovimento, tipoMovimento tipo, @Positive Integer importo, Date dataOperazione,
                 ContoCorrente contoCorrente) {
    this.idMovimento = idMovimento;
    this.tipo = tipo;
    this.importo = importo;
    this.dataOperazione = dataOperazione;
    this.contoCorrente = contoCorrente;
}

public Movimento(Integer idMovimento, tipoMovimento tipo, @Positive Integer importo, Date dataOperazione) {
	super();
	this.idMovimento = idMovimento;
	this.tipo = tipo;
	this.importo = importo;
	this.dataOperazione = dataOperazione;
}
tipoMovimento tipo;
public Integer getIdMovimento() {
	return idMovimento;
}
public void setIdMovimento(Integer idMovimento) {
	this.idMovimento = idMovimento;
}
public tipoMovimento getTipo() {
	return tipo;
}
public void setTipo(tipoMovimento tipo) {
	this.tipo = tipo;
}
public Integer getImporto() {
	return importo;
}
public void setImporto(Integer importo) {
	this.importo = importo;
}
public Date getDataOperazione() {
	return dataOperazione;
}
public void setDataOperazione(Date dataOperazione) {
	this.dataOperazione = dataOperazione;
}

}
