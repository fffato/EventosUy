package test;
import logica.Categoria;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import logica.ManejadorCategoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTCategoria;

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
		m.Agregar(c);
		assertTrue(m.Existe("cat1"));
		assertFalse(m.Existe("categoriainexixtente"));
		
		
	}
	@Test
	void testBuscarBorrarClearGet() {
		Categoria c = new Categoria("categoria");
		m.Agregar(c);
		Categoria c2 = new Categoria("categoria2");
		m.Agregar(c2);
		DTCategoria resu = m.Buscar("categoria");
		assertNotNull(resu);//prueba el buscar
		Map<String,DTCategoria> esperado = new HashMap<>();
		esperado.put("categoria",c.getDT());
		esperado.put("categoria2", c2.getDT());
		assertEquals(esperado,m.Get());
		m.Eliminar("categoria");
		assertNull(m.Buscar("categoria"));//prueba el eliminar
		m.clear();
		assertTrue(m.Get().isEmpty());//prueba el clear
		
	}
	@Test
	void testCrearYSetEventos() {
		m.Crear("categoria1"); 
		m.Crear("categoria2");
		m.Crear("categoria3");
		DTCategoria c = m.Buscar("categoria1");
		assertNotNull(c);
		assertTrue(m.Existe("categoria3"));
		List<String> events = new ArrayList<>();
		events.add("conferencia");
		events.add("bienvenida");
		m.AgregarEventos(events, "categoria2");
		assertEquals(events,m.ObtenerEventosCat("categoria2"));
		
	}
	

}
