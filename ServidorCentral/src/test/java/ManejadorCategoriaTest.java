package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTCategoria;
import logica.Categoria;
import logica.ManejadorCategoria;

class ManejadorCategoriaTest {
	private ManejadorCategoria m;

	@BeforeEach
	void setUp() {
		m = ManejadorCategoria.getInstance();
		m.clear();

	}

	@Test
	void testAgregarExiste() {
		Categoria c = new Categoria("cat1");
		m.agregar(c);
		assertTrue(m.existe("cat1"));
		assertFalse(m.existe("categoriainexixtente"));

	}

	@Test
	void testBuscarBorrarClearGet() {
		Categoria c = new Categoria("categoria");
		m.agregar(c);
		Categoria c2 = new Categoria("categoria2");
		m.agregar(c2);
		DTCategoria resu = m.buscar("categoria");
		assertNotNull(resu); // prueba el buscar
		Map<String, DTCategoria> esperado = new HashMap<>();
		esperado.put("categoria", c.getDT());
		esperado.put("categoria2", c2.getDT());
		assertEquals(esperado, m.get());
		m.eliminar("categoria");
		assertNull(m.buscar("categoria")); // prueba el eliminar
		m.clear();
		assertTrue(m.get().isEmpty()); // prueba el clear

	}

	@Test
	void testCrearYSetEventos() {
		m.crear("categoria1");
		m.crear("categoria2");
		m.crear("categoria3");
		DTCategoria c = m.buscar("categoria1");
		assertNotNull(c);
		assertTrue(m.existe("categoria3"));
		List<String> events = new ArrayList<>();
		events.add("conferencia");
		events.add("bienvenida");
		m.agregarEventos(events, "categoria2");
		assertEquals(events, m.obtenerEventosCat("categoria2"));

	}

}
