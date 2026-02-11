package interfacce;

import java.util.Comparator;

import azienda.Impiegato;

public class ImpiegatoCompData implements Comparator<Impiegato> {

	@Override
	public int compare(Impiegato o1, Impiegato o2) {
		// criterio che induce l'ordinamento per salario
		if (o1.getDataAssunzione().compareTo(o2.getDataAssunzione()) > 0){
			return 1;
		}
		else if (o2.getDataAssunzione().compareTo(o1.getDataAssunzione()) > 0) {
			return -1;
		}
		else
			return 0;
	}
}