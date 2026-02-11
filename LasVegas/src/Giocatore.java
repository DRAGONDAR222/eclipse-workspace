
public class Giocatore {

	String nome;
	int budget;
	int puntata;
	int numeroGiocato;
	
	public Giocatore(String nome, int budget_iniziale) {
		this.nome = nome;
		this.budget = budget_iniziale;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public int getBudget() {
		return this.budget;
	}
	
	public void punta(int puntata, int numero) {
		this.puntata = puntata;
		this.budget -= puntata;
		this.numeroGiocato = numero;
		
	}
	
	public void incassa() {
		this.budget += (this.puntata * Dado.RICARICO);
	}
	
	public void reset() {
		this.puntata = 0;
		this.numeroGiocato = 0;
	}
	
	public void ricaricaBudget(int importo) {
		this.budget += importo;
	}
	
	public void recuperaPuntata() {
		this.budget += this.puntata;
	}
	
	
	
	
}
