package prenotazioneVoli;

public class Cliente extends Thread{

	String nome;
	Integer numPosti;
	Assegnatore assegnatore;
	
	public Cliente(String nome, Integer numPosti, Assegnatore assegnatore) {
		super();
		this.nome = nome;
		this.numPosti = numPosti;
		this.assegnatore = assegnatore;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Integer getNumPosti() {
		return numPosti;
	}
	public void setNumPosti(Integer numPosti) {
		this.numPosti = numPosti;
	}
	public Assegnatore getAssegnatore() {
		return assegnatore;
	}
	public void setAssegnatore(Assegnatore assegnatore) {
		this.assegnatore = assegnatore;
	}
	
	@Override
	public void run() {
		Integer num_p = (int) (Math.random() * 10);
		assegnatore.assegnaPosti(nome, num_p);
		
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
	}
}
