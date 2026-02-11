package bankAccount;

public class SavingAccount extends BankAccount {

	int interesse;
	int max_prelievi;
	
	public SavingAccount(
		int interesse,
		int max_prelievi,
		String intestatario,
		int numero,
		int saldo) {
		
		super(intestatario, numero, saldo);
		this.setInteresse(interesse);
		this.setMax_prelievi(max_prelievi);
	}
	
	public SavingAccount(
			int interesse,
			int max_prelievi,
			String intestatario,
			int numero) {
			
			super(intestatario, numero);
			this.setSaldo(0);
			this.setInteresse(interesse);
			this.setMax_prelievi(max_prelievi);
		}

	public int getInteresse() {
		return interesse;
	}

	public void setInteresse(int interesse) {
		this.interesse = interesse;
	}

	public int getMax_prelievi() {
		return max_prelievi;
	}

	public void setMax_prelievi(int max_prelievi) {
		this.max_prelievi = max_prelievi;
	}
	
	public void gestisciMovimento(Movimento m) {

	    if (m.getOperazione() == TipoMovimento.PRELIEVO && m.getImporto() < this.getSaldo()) {
	        
	        int sum_prelievi = 0;
	        for (Movimento movimento : movimeti) {
	            if (movimento.getData() == m.getData()) {
	                sum_prelievi += 1;
	            }
	        }

	        if (sum_prelievi < this.getMax_prelievi()) {
	            this.setSaldo(this.getSaldo() - m.getImporto());
	        } else {
	            throw new IllegalStateException("Numero massimo di prelievi giornalieri superato");
	        }

	    } else if (m.getOperazione() == TipoMovimento.VERSAMENTO) {
	        this.setSaldo(this.getSaldo() + m.getImporto());
	    } else if (m.getOperazione() == TipoMovimento.PRELIEVO) {
	        throw new IllegalArgumentException("Importo superiore al saldo disponibile");
	    }
	}

	public void aggiungiInteresse() {
	    if (this.getSaldo() < 0) {
	        throw new IllegalStateException("Saldo negativo, impossibile aggiungere interesse");
	    }
	    this.setSaldo(this.getSaldo() + (this.getSaldo() * this.getInteresse() / 100));
	}
	
}

