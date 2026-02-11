
public class Casino {

	String nome;
	int capitale;
	
	public Casino(String nome,int capitale) {
		this.nome = nome;
		this.capitale = capitale;
	}
	
	public String getNome() {
		return this.nome;
	}
	
	public int getCapitale() {
		return this.capitale;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void setCapitale(int capitale) {
		this.capitale = capitale;
	}
	
	public boolean valutaPuntate(int[] puntate) {
		
		int somma = 0;
		for (int i : puntate) {
			somma += i;
		}
		
		if (somma <= capitale) {
			this.incassa(somma);
			return true;
		}
		else {
			this.paga(somma);
			return false;
		}
				
	}
	
	private void incassa(int importo) {
		this.capitale += importo;
	}
	
	private void paga(int importo) {
		this.capitale -= (importo * Dado.RICARICO);
	}
	
}


