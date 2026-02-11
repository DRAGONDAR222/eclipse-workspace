package testCartoleria;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cartoleria.Privato;

public class TestPrivato {

	private Privato p;
	

    @BeforeEach
    void setUp() {
        p = new Privato("poitidico", 200);
    }
    
    @Test
	void testCostruttoreInizializzaValoriCorretti() {
    	
	    assertEquals(200, p.getCash());
	    assertEquals("poitidico", p.getAnagrafica());
    }
    
    @Test
    void testProvaPagamento() {
    	
		double cashPrima = p.getCash();
		
		p.paga(50);
    	assertEquals(cashPrima - 50,p.getCash());
    }
	
}
