package testCartoleria;

import java.time.LocalDate;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import cartoleria.*;


public class TestOrdine {
	
	// articoli
	
	@Mock
	private Cancelleria cancelleria1;
	
	@Mock
	private Cancelleria cancelleria2;
	
	// cliente
	
	@Mock
	private Cliente cliente;
	
	// ordine
		
	@InjectMocks
	private Ordine ordine;
	
	@BeforeEach
	void setup() {

	    ordine = new Ordine(LocalDate.now(), cliente); 
	    ordine.carica(cancelleria1);
	    ordine.carica(cancelleria2);
	}

	
	@Test
	void secondoChiudiNonRichiamaClientePaga() {
		
	    // Arrange

	    // Act
	    ordine.chiudi();
	    ordine.chiudi(); // richiamo il secondo chiudi per il verify
	
	    // Assert
	    Mockito.verify(cliente, Mockito.times(1));

	    
	    
		
		
		
		
		

	}

}
