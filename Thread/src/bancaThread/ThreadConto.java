package bancaThread;

public class ThreadConto extends Thread {

	Integer numero;
	Banca banca;
	Integer saldo;
	
	public ThreadConto(Integer numero, Banca banca, Integer saldo) {
		super();
		this.numero = numero;
		this.banca = banca;
		this.saldo = saldo;
	}
	
	@Override
		public void run() {
			while(true) {
				Integer num_b = (int) (Math.random() * 10);
				banca.bonifico(this.numero, num_b, 500);
				System.out.println("importo di " + 500 + " da " + this.numero + " a " + num_b);

	            try {
	                Thread.sleep(300);
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
			}
	}
	
	
}
