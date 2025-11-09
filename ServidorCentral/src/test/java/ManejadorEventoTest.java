package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTEvento;
import datatypes.EstadoEvento;
import logica.Evento;
import logica.ManejadorEvento;

class ManejadorEventoTest {

	private ManejadorEvento m;

	@BeforeEach
	void setUp() {
		m = ManejadorEvento.getInstance();
		m.clear();
	}

	@Test
	void testAgregarYobtener() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		m.agregar(ev);
		DTEvento resu = m.obtener("Inteligencia artificial");
		assertNotNull(resu);
		assertEquals("Inteligencia artificial", resu.getNombre());

	}

	@Test
	void testBorrar() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);

		m.agregar(ev);

		Set<String> cat = new HashSet<>();
		cat.add("Academico");
		LocalDate fecha2 = LocalDate.of(2015, 8, 23);
		Evento eve = new Evento("Conferencia", "Charla de java", "CCJ", fecha2, cat, "noimage.png", EstadoEvento.ENCURSO, 0);

		m.agregar(eve);

		m.borrar("Inteligencia artificial");
		assertNull(m.obtener("Inteligencia artificial"));
		assertNotNull(m.obtener("Conferencia"));

	}

	@Test
	void testGet() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);

		m.agregar(ev);

		Set<String> cat = new HashSet<>();
		cat.add("Academico");
		LocalDate fecha2 = LocalDate.of(2015, 8, 23);
		Evento eve = new Evento("Conferencia", "Charla completa de lenguages de programacion", "CLP", fecha2, cat,
				"noimage.png", EstadoEvento.ENCURSO, 0);

		m.agregar(eve);

		Map<String, DTEvento> map = new HashMap<>();
		map.put("Inteligencia artificial", ev.getDT());
		map.put("Conferencia", eve.getDT());
		assertEquals(map, m.get());
	}

	@Test
	void testExiste() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		m.agregar(ev);
		assertTrue(m.existe("Inteligencia artificial"));
		assertFalse(m.existe("Conferencia"));

	}

	@Test
	void testclear() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		m.agregar(ev);
		Set<String> cat = new HashSet<>();
		cat.add("Academico");
		LocalDate fecha2 = LocalDate.of(2015, 8, 23);
		Evento eve = new Evento("Conferencia", "Charla completa de lenguages de programacion", "CLP", fecha2, cat,
				"noimage.png", EstadoEvento.ENCURSO, 0);
		m.agregar(eve);
		m.clear();
		assertFalse(m.existe("Inteligencia artificial")); // chequeo que no exista en el manejador el Evento
		assertTrue(m.get().isEmpty()); // chequeo que realmente quedó vacio el map
	}

	@Test
	void testAgregarYGetCategoriasEvento() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		m.agregar(ev);
		assertEquals(categorias, ev.getCategorias());
		Set<String> cats = new HashSet<>();
		cats.add("Aprendizaje");
		cats.add("Interactivo");
		m.agregarCategoriasAEvento("Inteligencia artificial", cats);
		assertEquals(Set.of("Academico", "Robotica", "Aprendizaje", "Interactivo"),
				m.getCategoriasDeEvento("Inteligencia artificial"));

	}

	@Test
	void testAgregarYGetEdicionesEvento() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		m.agregar(ev);
		Set<String> ediciones = new HashSet<>();
		ediciones.add("edicion1");
		ediciones.add("edicion2");
		m.agregarEdicionesAEvento("Inteligencia artificial", ediciones);
		assertEquals(ediciones, m.getEdicionesDeEvento("Inteligencia artificial"));
	}

	@Test
	void testCrear() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Academico");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		m.crear("Inteligencia Art", "Aprende de forma facil la IA", "IA", fecha, categorias, "noimage.png", EstadoEvento.ENCURSO);
		assertEquals(Set.of("Academico", "Robotica"), m.getCategoriasDeEvento("Inteligencia Art"));
		assertTrue(m.existe("Inteligencia Art"));

	}

}
