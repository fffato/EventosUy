package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import datatypes.DTCategoria;
import logica.Categoria;

class CategoriaTest {

	@Test
	void testSetNombreGet() {
		Categoria c = new Categoria("Inicial");
		assertEquals("Inicial", c.getNombre());
		c.setNombre("Aprendizaje");
		assertEquals("Aprendizaje", c.getNombre());
	}

	@Test
	void testGetEventos() {
		List<String> events = new ArrayList<>();
		events.add("IA");
		events.add("Conferencia");
		events.add("Evento");
		Categoria c = new Categoria("Categoria 1");
		c.setEventos(events);
		assertEquals(events, c.getEventos());

	}

	@Test
	void testToString() {
		Categoria c = new Categoria("categoria1");
		assertEquals("categoria1", c.toString());
	}

	@Test
	void testGetDt() {
		Categoria c = new Categoria("categoria");
		ArrayList<String> events = new ArrayList<>();
		events.add("IA");
		events.add("Conferencia");
		events.add("Evento");
		c.setEventos(events);
		DTCategoria esperado = new DTCategoria("categoria", events);
		assertEquals(esperado, c.getDT());
	}
}
