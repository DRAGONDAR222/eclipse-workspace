package simulazioneDB;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;



public class Studente implements Serializable{

	@Override
	public int hashCode() {
		return Objects.hash(Matricola, corsoLaurea, dataImmatricolazione, nome);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Studente other = (Studente) obj;
		return Objects.equals(Matricola, other.Matricola) && Objects.equals(corsoLaurea, other.corsoLaurea)
				&& Objects.equals(dataImmatricolazione, other.dataImmatricolazione) && Objects.equals(nome, other.nome);
	}
	String Matricola;
	String nome;
	String corsoLaurea;
	Date dataImmatricolazione;
	
	public Studente(
			String Matricola,
			String nome,
			String corsoLaurea,
			Date dataImmatricolazione) {
		
		this.setMatricola(Matricola);
		this.setCorsoLaurea(corsoLaurea);
		this.setNome(nome);
		this.setDataImmatricolazione(dataImmatricolazione);
				
	}
	
	public String getMatricola() {
		return Matricola;
	}
	public void setMatricola(String matricola) {
		Matricola = matricola;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCorsoLaurea() {
		return corsoLaurea;
	}
	public void setCorsoLaurea(String corsoLaurea) {
		this.corsoLaurea = corsoLaurea;
	}
	public Date getDataImmatricolazione() {
		return dataImmatricolazione;
	}
	public void setDataImmatricolazione(Date dataImmatricolazione) {
		this.dataImmatricolazione = dataImmatricolazione;
	}
	
	
	
}
