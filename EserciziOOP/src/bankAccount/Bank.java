package bankAccount;

import java.util.ArrayList;
import java.util.Date;

public class Bank {

	String nome;
	int capitale;
	ArrayList<BankAccount> conti;
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getCapitale() {
		return capitale;
	}
	private void setCapitale(int capitale) {
		this.capitale = capitale;
	}
	public ArrayList<BankAccount> getConti() {
		return conti;
	}
	private void setConti(ArrayList<BankAccount> conti) {
		this.conti = conti;
	}
	
	public Bank(
		String nome,
		int capitale) {
		
		this.setCapitale(capitale);
		this.setNome(nome);
		this.setConti(new ArrayList<BankAccount>());
	}
	
	public void open(BankAccount conto) {
		this.conti.add(conto);
	}
	
	public void close(BankAccount conto) {
		this.conti.remove(conto);
	}
	
	public void trasferisci(int ammontare, BankAccount ordinante, BankAccount beneficiario, Date data_operazione) {
		ordinante.gestisciMovimento(new Movimento(TipoMovimento.PRELIEVO, data_operazione, ammontare));
		beneficiario.gestisciMovimento(new Movimento(TipoMovimento.VERSAMENTO, data_operazione, ammontare));
	}
	
	public int calcolaPatrimonio() {
		int result = 0;
		for (BankAccount conto : conti) {
			result += conto.getSaldo();
		}
		
		return result += this.getCapitale();
	}
		
}
	
