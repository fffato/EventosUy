package test;
import logica.Categoria;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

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
		Set<String> events = new HashSet<>();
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
	assertEquals("Nombre: categoria1",c.toString());
	}
}
