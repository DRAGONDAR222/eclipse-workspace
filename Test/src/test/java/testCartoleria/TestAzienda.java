package testCartoleria;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cartoleria.Azienda;
import cartoleria.Privato;

public class TestAzienda {

	
	private Azienda a;
	
    @BeforeEach
    void setUp() {
        a = new Azienda("poitidico", 200);
    }
    
    @Test
	void testCostruttoreInizializzaValoriCorretti() {
    	
	    assertEquals(200, a.getSaldoCc());
	    assertEquals("poitidico", a.getAnagrafica());
    }
    
    @Test
    void testProvaPagamento() {
    	
		double cashPrima = a.getSaldoCc();
		
		a.paga(50);
    	assertEquals(cashPrima - (50 + 50/10),a.getSaldoCc());
    }
    
    
}


