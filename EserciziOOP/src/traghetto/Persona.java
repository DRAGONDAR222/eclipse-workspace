package traghetto;

public class Persona implements Tariffabile{
	
	String nome;
	String cognome;
	
	public Persona(String nome, String cognome){
		this.setCognome(cognome);
		this.setNome(nome);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	@Override
	public double calcolaTariffa() {
		// TODO Auto-generated method stub
		return 2.5;
	}

}
