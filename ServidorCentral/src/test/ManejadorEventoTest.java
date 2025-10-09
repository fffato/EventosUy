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

import datatypes.DTEvento;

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
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias, "noimage.png");
		m.Agregar(ev);
		DTEvento resu = m.Obtener("Inteligencia artificial");
		assertNotNull(resu);
		assertEquals("Inteligencia artificial", resu.getNombre());
		
		
	}
	
	@Test
	void testBorrar() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias, "noimage.png");
		
		m.Agregar(ev);
		
		Set<String> cat = new HashSet<>();
		cat.add("Academico");
		LocalDate fecha2 = LocalDate.of(2015, 8, 23);
		Evento eve = new Evento("Conferencia", "Charla de java", "CCJ", fecha2, cat, "noimage.png");
		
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
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias, "noimage.png");
		
		m.Agregar(ev);
		
		Set<String> cat = new HashSet<>();
		cat.add("Academico");
		LocalDate fecha2 = LocalDate.of(2015, 8, 23);
		Evento eve = new Evento("Conferencia", "Charla completa de lenguages de programacion", "CLP", fecha2, cat, "noimage.png");
		
		m.Agregar(eve);
		
		Map<String, DTEvento> map =  new HashMap<>();
		map.put("Inteligencia artificial", ev.getDT());
		map.put("Conferencia", eve.getDT());
		assertEquals(map, m.Get());
	}
	@Test
	void testExiste() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias, "noimage.png");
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
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias, "noimage.png");
		m.Agregar(ev);
		Set<String> cat = new HashSet<>();
		cat.add("Academico");
		LocalDate fecha2 = LocalDate.of(2015, 8, 23);
		Evento eve = new Evento("Conferencia", "Charla completa de lenguages de programacion", "CLP", fecha2, cat, "noimage.png");
		m.Agregar(eve);
		m.Clear();
		assertFalse(m.Existe("Inteligencia artificial")); //chequeo que no exista en el manejador el Evento
		assertTrue(m.Get().isEmpty()); //chequeo que realmente quedó vacio el map
	}
	@Test 
	void testAgregarYGetCategoriasEvento() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias, "noimage.png");
		m.Agregar(ev);
		assertEquals(categorias, ev.getCategorias());
		Set<String> cats = new HashSet<>();
		cats.add("Aprendizaje");
		cats.add("Interactivo");
		m.AgregarCategoriasAEvento("Inteligencia artificial", cats);
		assertEquals(Set.of("Academico","Robotica","Aprendizaje","Interactivo"),m.GetCategoriasDeEvento("Inteligencia artificial"));
		
	
	}
	@Test 
	void testAgregarYGetEdicionesEvento() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial","Para aprender de inteligencia artificial","IA",fecha, categorias, "noimage.png");
		m.Agregar(ev);
		Set<String> ediciones = new HashSet<>();
		ediciones.add("edicion1");
		ediciones.add("edicion2");
		m.AgregarEdicionesAEvento("Inteligencia artificial", ediciones);
		assertEquals(ediciones,m.GetEdicionesDeEvento("Inteligencia artificial"));
	}
	@Test 
	void testCrear() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		m.Crear("Inteligencia Art", "Aprende de forma facil la IA", "IA", fecha, categorias, "noimage.png");
		assertEquals(Set.of("Academico", "Robotica"),m.GetCategoriasDeEvento("Inteligencia Art"));
		assertTrue(m.Existe("Inteligencia Art"));
		
	}
	
}
