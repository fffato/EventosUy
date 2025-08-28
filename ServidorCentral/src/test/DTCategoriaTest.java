package test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import datatypes.DTCategoria;

class DTCategoriaTest {
 
	@Test
	void testCreadorGeters() {
		List<String> events = new ArrayList<>();
		events.add("evento1");
		DTCategoria dtc = new DTCategoria("categoria1",events);
		assertEquals("categoria1", dtc.getNombre());
		assertEquals(events,dtc.getEventos());
		
		
	}
	@Test 
	void testToStringEqualsHash() {
		List<String> events = new ArrayList<>();
		events.add("evento1");
		events.add("evento2");
		DTCategoria dtc = new DTCategoria("categoria1",events);
		DTCategoria dtc2 = new DTCategoria("categoria1",events);
		assertEquals(dtc,dtc);
		assertEquals(dtc,dtc2);
		events.add("evento3");
		DTCategoria dtc3 = new DTCategoria("categoria1",events);
		assertNotEquals(dtc, dtc3);
		assertNotEquals(dtc, null);
		assertEquals(dtc.hashCode(),dtc.hashCode());
		assertNotEquals(dtc.hashCode(),dtc3.hashCode());
		String esperado = "Nombre: categoria1 Eventos: [evento1, evento2]";
		assertEquals(esperado, dtc.toString());

		
	}

}
