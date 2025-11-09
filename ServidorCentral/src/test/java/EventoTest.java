package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import datatypes.DTEvento;
import datatypes.EstadoEvento;
import logica.Evento;

class EventoTest {

	@Test
	void testGetnombre() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		assertEquals("Inteligencia artificial", ev.getNombre());
	}

	@Test
	void testGetsigla() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		assertEquals("IA", ev.getSigla());
	}

	@Test
	void testGetdescripcion() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		assertEquals("Para aprender de inteligencia artificial", ev.getDescripcion());
	}

	@Test
	void testGetFecha() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		assertEquals(fecha, ev.getFechaAlta());
	}

	@Test
	void testGetCategorias() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		assertEquals(categorias, ev.getCategorias());
	}

	@Test
	void testSetnombre() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		ev.setNombre("Inteligencia Artificial 2.0");
		assertEquals("Inteligencia Artificial 2.0", ev.getNombre());

	}

	@Test
	void testSetDescripcion() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		ev.setDescripcion("Aprende a utilizar la IA");
		assertEquals("Aprende a utilizar la IA", ev.getDescripcion());
	}

	@Test
	void testSetFecha() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		ev.setFechaAlta(LocalDate.of(2020, 4, 3));
		assertEquals(LocalDate.of(2020, 4, 3), ev.getFechaAlta());
	}

	@Test
	void testSetcategorias() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		categorias.add("Integracion");
		ev.setCategorias(categorias);
		assertEquals(categorias, ev.getCategorias());
	}

	@Test
	void testSetSiglaSetGetEdiciones() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		ev.setSigla("IA 2.0");
		assertEquals("IA 2.0", ev.getSigla());
		Set<String> ediciones = new HashSet<>();
		ediciones.add("edicion1");
		ediciones.add("edicion2");
		ev.setEdiciones(ediciones);
		assertEquals(ediciones, ev.getEdiciones());
	}

	@Test
	void testToString() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("Inteligencia artificial", "Para aprender de inteligencia artificial", "IA", fecha,
				categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		assertEquals("Inteligencia artificial", ev.toString());
	}

	@Test
	void testGetDt() {
		Set<String> categorias = new HashSet<>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		Evento ev = new Evento("IA", "Para aprender", "IA", fecha, categorias, "noimage.png", EstadoEvento.ENCURSO, 0);
		DTEvento dte = ev.getDT();
		ArrayList<String> ediciones = new ArrayList<>();
		DTEvento dteEsperado = new DTEvento("IA", "Para aprender", "IA", fecha, new ArrayList<>(categorias), ediciones, "noimage.png", EstadoEvento.ENCURSO, 0);
		assertEquals(dte, dteEsperado);
	}

}
