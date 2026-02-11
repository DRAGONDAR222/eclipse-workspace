package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import calcolo.Calcolatrice;

public class TestCalcolatrice {
	
	// mi procuro l'ogetto della classe da testare
	private Calcolatrice c = new Calcolatrice();
	
	// aggiungo i vari metodi di test che agiranno su c
	
	@Test
	public void sum_ok() {
		assertEquals(2, c.somma(1,1));
	}
	
//	@Test
//	public void sum_not_ok() {
//		assertEquals(22, c.somma(1,1));
//	}
	
	@Test
	public void divisione_ok() throws Exception{
		assertEquals(2.5, c.dividi(10, 4));
	}
	
	@Test
	public void divisione_ecc(){
		assertThrows(Exception.class, () -> c.dividi(10, 0));
	}
}
