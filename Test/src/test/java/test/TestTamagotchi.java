package test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import tamagotchi.Tamagotchi;
import tamagotchi.Specie;


public class TestTamagotchi {

	
	private Tamagotchi t;
	

    @BeforeEach
    void setUp() {
        t = new Tamagotchi("poitidico", Specie.CANE);
    }
	
	@Test
	void testCostruttoreInizializzaValoriCorretti() {

	    assertEquals("poitidico", t.getName());
	    assertEquals(Specie.CANE, t.getSpecies());

	}
	
	@Test
	void testMetodoMangia() {
		
		double pesoPrima = t.getWeight();
		double altezzaPrima = t.getHeight();
		double energiaPrima = t.getEnergy();

		t.mangia();
		
		assertEquals(pesoPrima + 150, t.getWeight());
		assertEquals(altezzaPrima +1 , t.getHeight());
		assertEquals(energiaPrima +1, t.getEnergy());
		
	}
	
	@Test
	void testGiocaEnergiaZero() {
		
		t.setEnergy(0);
		
		double pesoPrima = t.getWeight();
		double altezzaPrima = t.getHeight();
		double energiaPrima = t.getEnergy();

		t.gioca();
		
		assertEquals(pesoPrima, t.getWeight());
		assertEquals(altezzaPrima , t.getHeight());
		assertEquals(energiaPrima, t.getEnergy());
		
	}
	
	@Test
	void testGiocaPesoMinimo() {
		
		t.setWeight(100);
		
		t.gioca();
		
		assertEquals(100,t.getWeight());
		
	}
	
	@Test
	void integrazione() {
		double pesoAtteso = (t.getWeight() + 150 - 100);
		double altezzaAttesa = t.getHeight() +1;
		double energiaAttesa = t.getEnergy() + 1 +1 -1;
		
		t.mangia();
		t.dorme();
		t.gioca();
		
		assertEquals(pesoAtteso, t.getWeight());
		assertEquals(altezzaAttesa , t.getHeight());
		assertEquals(energiaAttesa, t.getEnergy());
		
	}
	

	
}

