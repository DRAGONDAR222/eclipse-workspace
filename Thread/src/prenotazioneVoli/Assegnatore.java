package prenotazioneVoli;

public class Assegnatore {
	Integer posti;

	public Assegnatore(Integer posti) {
		super();
		this.posti = posti;
	}

	public Integer getPosti() {
		return posti;
	}


	public void setPosti(Integer posti) {
		this.posti = posti;
	}
	
	public synchronized void assegnaPosti(String cliente, int numPosti) {
	    try {
	        if (numPosti > this.getPosti()) {
	            System.out.println(cliente + " aspetta " + numPosti + " posti...");
	            wait(2000);

	            if (numPosti > this.getPosti()) {
	                throw new PostiNonDispException();
	            }
	        }

	        this.setPosti(this.getPosti() - numPosti);
	        System.out.println("cliente: " + cliente + " posti assegnati: " + numPosti);

	    } catch (InterruptedException e) {   // gestisco il wait()
	        e.printStackTrace();
	    } catch (PostiNonDispException e) {  // gestisco il caso in cui non basta il wait()
	        System.out.println("non ci sono " + numPosti + " posti disponibili per " + cliente);
	    }
	}

	
	public int getTotalePosti() {
		return this.getPosti();
	}

}
