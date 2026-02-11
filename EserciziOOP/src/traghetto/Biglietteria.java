package traghetto;

import java.util.ArrayList;

public class Biglietteria {
	double cassa;
	ArrayList<Tariffabile> FIFO;
	
	public Biglietteria(double cassa) {
		this.setCassa(cassa);
		this.setFIFO(new ArrayList<Tariffabile>());
	}

	public double getCassa() {
		return cassa;
	}

	public void setCassa(double cassa) {
		this.cassa = cassa;
	}

	public ArrayList<Tariffabile> getFIFO() {
		return FIFO;
	}

	protected void setFIFO(ArrayList<Tariffabile> fIFO) {
		FIFO = fIFO;
	}
	
	public void aggiungiCoda(Tariffabile t) {
		this.getFIFO().add(t);
	}
	
	public Tariffabile riceviPagamento() throws VoidException {
        if (this.getFIFO() == null) {
            throw new VoidException("Operazione nulla");
        }
		Tariffabile ultimo = this.getFIFO().get(0);
		double pagamento = ultimo.calcolaTariffa();
		
		this.setCassa(this.getCassa() + pagamento);
		
		this.FIFO.remove(ultimo);
		return ultimo;
	}
	
	
	
}


