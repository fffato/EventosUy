package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import datatypes.DTCategoria;

class DTCategoriaTest {

	@Test
	void testCreadorGeters() {
		ArrayList<String> events = new ArrayList<>();
		events.add("evento1");
		DTCategoria dtc = new DTCategoria("categoria1", events);
		assertEquals("categoria1", dtc.getNombre());
		assertEquals(events, dtc.getEventos());

	}

	@Test
	void testToStringEqualsHash() {
		ArrayList<String> events = new ArrayList<>();
		events.add("evento1");
		events.add("evento2");
		DTCategoria dtc = new DTCategoria("categoria1", events);
		DTCategoria dtc2 = new DTCategoria("categoria1", events);
		assertEquals(dtc, dtc);
		assertEquals(dtc, dtc2);
		events.add("evento3");
		DTCategoria dtc3 = new DTCategoria("categoria1", events);
		assertNotEquals(dtc, dtc3);
		assertNotEquals(dtc, null);
		assertEquals(dtc.hashCode(), dtc.hashCode());
		assertNotEquals(dtc.hashCode(), dtc3.hashCode());
		String esperado = "categoria1";
		assertEquals(esperado, dtc.toString());

	}

}
