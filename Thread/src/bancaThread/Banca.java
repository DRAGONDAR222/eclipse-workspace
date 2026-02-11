package bancaThread;

import java.util.ArrayList;
import java.util.Iterator;

public class Banca {
	
	private ArrayList<ThreadConto> conti;
	
	
	public Banca() {
		super();
		this.conti = new ArrayList<ThreadConto>();

		for (int i = 0; i < 10; i++) {
		    this.conti.add(new ThreadConto(i, this, 5000));
		}
	}

	public ArrayList<ThreadConto> getConti() {
		return conti;
	}

	public void bonifico(int ccOrdinante, int ccBeneficiario,int importo) {
		
		ThreadConto o = this.conti.get(ccOrdinante);
		ThreadConto b = this.conti.get(ccBeneficiario);
		
		if (o.banca.equals(this) && b.banca.equals(this)){
			if (o.saldo >= importo) {
				o.saldo -= importo;
				b.saldo += importo;
			}
		}
	}
	
	public int getPatrimonio() {
		int sum = 0;
		for (ThreadConto threadConto : conti) {
			sum += threadConto.saldo;
		}
		return sum;
		
	}
}
