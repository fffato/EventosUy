package test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import datatypes.DTEvento;
import org.junit.jupiter.api.Test;

class DTEventoTest {

	@Test
	void testCreargetersYseters() {
		Set<String> categorias = new HashSet<>();
		categorias.add("categoria1");
		categorias.add("categoria2");
		Set<String> ediciones = new HashSet<>();
		ediciones.add("edicion1");
		ediciones.add("edicion2");
		LocalDate fechaAlta = LocalDate.of(2020, 4, 5);
		DTEvento dte = new DTEvento("inteligencia artificial", "para aprender", "IA", fechaAlta, categorias,ediciones);
		assertEquals("inteligencia artificial", dte.getNombre());
		assertEquals("para aprender", dte.getDescripcion());
		assertEquals("IA", dte.getSigla());
		assertEquals(fechaAlta, dte.getFechaAlta());
		assertEquals(categorias, dte.getCategorias());
		assertEquals(ediciones, dte.getEdiciones());
		
	}

}
