package bancaThread;

public class ThreadPatrimonio  extends Thread{
	Banca banca;

	public ThreadPatrimonio(Banca banca) {
		super();
		this.banca = banca;
	}
	
	 @Override
	    public void run() {
	        while (true) {
	            System.out.println("Patrimonio totale: " + banca.getPatrimonio());

	            try {
	                Thread.sleep(500);
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }
	 }
}
