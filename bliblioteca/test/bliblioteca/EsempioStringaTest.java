package bliblioteca;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class EsempioStringaTest {

//	@Test
//	void test() {
//		fail("Not yet implemented");
//	}
	
	@Test
	void testContaOccorrenze() {
		EsempiStringa es = new EsempiStringa();
		String testo = "roberto sta facendo jav con cloud";
		int occ=6;
		assertEquals(occ,es.contaOccorrenze(testo, "o"),"il numero di occorrenza atteso");
	}
	
}
