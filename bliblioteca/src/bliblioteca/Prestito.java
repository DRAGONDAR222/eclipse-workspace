package bliblioteca;

import java.util.Date;

public class Prestito {

	Date dataInizio;
	Date dataFine;
	Pubblicazione pubblicazione;
	Double prezzoFinale;
	public Prestito(Date dataInizio, Date dataFine, Pubblicazione pubblicazione, Double prezzoFinale) {
		super();
		this.dataInizio = dataInizio;
		this.dataFine = dataFine;
		this.pubblicazione = pubblicazione;
		this.prezzoFinale = prezzoFinale;
	}
	
}
