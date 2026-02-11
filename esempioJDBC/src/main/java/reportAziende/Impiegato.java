package reportAziende;

public class Impiegato {
	
	int matricola;
	String nome;
	double salarioMensile;
	double bonusAnnuale;
	Integer Mansione;
	public Impiegato(int matricola, String nome, double salarioMensile, double bonusAnnuale, Integer mansione) {
		super();
		this.matricola = matricola;
		this.nome = nome;
		this.salarioMensile = salarioMensile;
		this.bonusAnnuale = bonusAnnuale;
		Mansione = mansione;
	}
	@Override
	public String toString() {
		return "Impiegato [matricola=" + matricola + ", nome=" + nome + ", salarioMensile=" + salarioMensile
				+ ", bonusAnnuale=" + bonusAnnuale + ", Mansione=" + Mansione + "]";
	}
	public int getMatricola() {
		return matricola;
	}
	public String getNome() {
		return nome;
	}
	public double getSalarioMensile() {
		return salarioMensile;
	}
	public double getBonusAnnuale() {
		return bonusAnnuale;
	}
	public Integer getMansione() {
		return Mansione;
	}
	
	

}

