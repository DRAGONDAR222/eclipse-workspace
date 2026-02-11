package bankAccount;

import java.util.ArrayList;

public class BankAccount {
	String intestatario;
	int numero;
	int saldo;
	ArrayList<Movimento> movimeti;
	
	public BankAccount(
		String intestatario,
		int numero,
		int saldo) {
		
		this.setIntestatario(intestatario);
		this.setMovimeti(new ArrayList<Movimento>());
		this.setNumero(numero);
		this.setSaldo(saldo);
	}
	
	public BankAccount(
		String intestatario,
		int numero) {
			
		this.setIntestatario(intestatario);
		this.setSaldo(0);
		this.setNumero(numero);
		this.setMovimeti(new ArrayList<Movimento>());
	}
	
	public String getIntestatario() {
		return intestatario;
	}

	protected void setIntestatario(String intestatario) {
		this.intestatario = intestatario;
	}

	public int getNumero() {
		return numero;
	}

	protected void setNumero(int numero) {
		this.numero = numero;
	}

	public int getSaldo() {
		return saldo;
	}

	protected void setSaldo(int saldo) {
		this.saldo = saldo;
	}

	public ArrayList<Movimento> getMovimeti() {
		return movimeti;
	}

	protected void setMovimeti(ArrayList<Movimento> movimeti) {
		this.movimeti = movimeti;
	}
	
	public void gestisciMovimento(Movimento m) {
	    if (m.getOperazione() == TipoMovimento.PRELIEVO && m.getImporto() < this.getSaldo()) {
	        this.setSaldo(this.getSaldo() - m.getImporto());
	    } else if (m.getOperazione() == TipoMovimento.VERSAMENTO) {
	        this.setSaldo(this.getSaldo() + m.getImporto());
	    } else if (m.getOperazione() == TipoMovimento.PRELIEVO) {
	        throw new IllegalArgumentException("Importo superiore al saldo disponibile");
	    } else {
	        throw new IllegalStateException("Operazione non riconosciuta");
	    }
	}

	
	public boolean checkBalance() {
	    int sum = 0;
	    for (Movimento movimento : movimeti) {
	        if (movimento.getOperazione() == TipoMovimento.PRELIEVO) {
	            sum += movimento.getImporto();
	        } else if (movimento.getOperazione() == TipoMovimento.VERSAMENTO) {
	            sum -= movimento.getImporto();
	        } else {
	            throw new IllegalStateException("Operazione non riconosciuta nei movimenti");
	        }
	    }
	    return sum == this.getSaldo();
	}


	@Override
	public String toString() {
		return "BankAccount [intestatario=" + intestatario + ", numero=" + numero + ", saldo=" + saldo + ", movimeti="
				+ movimeti + "]";
	}
	
	public String ListaToString() {
		String result = "Lista movimenti: \n";
		for (Movimento movimento : movimeti) {
			result += movimento.toString();
		}
		
		return result;
	}
	
	
	
	
	
	
	
}
