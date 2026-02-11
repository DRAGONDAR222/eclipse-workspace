package gestioneUtenti;


public class Utente {
	
	String nome;
	String cognome;
	String username;
	String password;
	int anno;
	
	public Utente(String nome, String cognome, String username, String password, int anno) {
		super();
		this.username = username;
		this.nome = nome;
		this.cognome = cognome;
		this.password = password;
		this.anno = anno;
	}
	@Override
	public String toString() {
		return "Utente [nome=" + nome + ", cognome=" + cognome + ", username=" + username + ", password=" + password
				+ ", anno=" + anno + "]";
	}
	public String getNome() {
		return nome;
	}

	public String getCognome() {
		return cognome;
	}

	public String getUsername() {
		return username;
	}
	
	public String getPassword() {
		return password;
	}
	
	public int getAnno() {
		return anno;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
	

}
