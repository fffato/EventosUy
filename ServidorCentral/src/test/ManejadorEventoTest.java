package test;
import logica.Evento;
import logica.ManejadorEvento;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ManejadorEventoTest {
	
	private ManejadorEvento m;

	@BeforeEach
	void setUp() {
		m =  ManejadorEvento.getInstance();
		m.Clear();
	}

	@Test
	void testAgregarYobtener() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias);
		m.Agregar(ev);
		Evento resu = m.Obtener("Inteligencia artificial");
		assertNotNull(resu);
		assertEquals("Inteligencia artificial", resu.getNombre());
		
		
	}
	
	@Test
	void testBorrar() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias);
		
		m.Agregar(ev);
		
		Set<String> cat = new HashSet<>();
		cat.add("Academico");
		LocalDate fecha2 = LocalDate.of(2015, 8, 23);
		Evento eve = new Evento("Conferencia", "Charla de java", "CCJ", fecha2, cat);
		
		m.Agregar(eve);
		
		m.Borrar("Inteligencia artificial");
		assertNull(m.Obtener("Inteligencia artificial"));
		assertNotNull(m.Obtener("Conferencia"));
		
		
		
	}
	@Test
	void testGet() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias);
		
		m.Agregar(ev);
		
		Set<String> cat = new HashSet<>();
		cat.add("Academico");
		LocalDate fecha2 = LocalDate.of(2015, 8, 23);
		Evento eve = new Evento("Conferencia", "Charla completa de lenguages de programacion", "CLP", fecha2, cat);
		
		m.Agregar(eve);
		
		Map<String, Evento> map =  new HashMap<>();
		map.put("Inteligencia artificial", ev);
		map.put("Conferencia", eve);
		assertEquals(map, m.Get());
	}
	@Test
	void testExiste() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias);
		m.Agregar(ev);
		assertTrue( m.Existe("Inteligencia artificial"));
		assertFalse(m.Existe("Conferencia"));
		
	}
	@Test 
	void testclear() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias);
		m.Agregar(ev);
		Set<String> cat = new HashSet<>();
		cat.add("Academico");
		LocalDate fecha2 = LocalDate.of(2015, 8, 23);
		Evento eve = new Evento("Conferencia", "Charla completa de lenguages de programacion", "CLP", fecha2, cat);
		m.Agregar(eve);
		m.Clear();
		assertFalse(m.Existe("Inteligencia artificial")); //chequeo que no exista en el manejador el Evento
		assertTrue(m.Get().isEmpty()); //chequeo que realmente quedó vacio el map
	}
}
