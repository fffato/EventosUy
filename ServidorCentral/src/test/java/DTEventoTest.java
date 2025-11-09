package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.time.LocalDate;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import datatypes.DTEvento;
import datatypes.EstadoEvento;

class DTEventoTest {

	@Test
	void testCreargetersYseters() {
		ArrayList<String> categorias = new ArrayList<>();
		categorias.add("categoria1");
		categorias.add("categoria2");
		
		ArrayList<String> ediciones = new ArrayList<>();
		ediciones.add("edicion1");
		ediciones.add("edicion2");
		
		LocalDate fechaAlta = LocalDate.of(2020, 4, 5);
		DTEvento dte = new DTEvento("inteligencia artificial", "para aprender", "IA", fechaAlta, categorias, ediciones,
				"noimage.png", EstadoEvento.ENCURSO, 0);
		assertEquals("inteligencia artificial", dte.getNombre());
		assertEquals("para aprender", dte.getDescripcion());
		assertEquals("IA", dte.getSigla());
		assertEquals(fechaAlta, dte.getFechaAlta());
		assertEquals(categorias, dte.getCategorias());
		assertEquals(ediciones, dte.getEdiciones());

		assertEquals("inteligencia artificial", dte.toString());

	}

	@Test
	void testEqualsAndHashCode() {
		// Dos objetos con los mismos datos
		ArrayList categorias1 = new ArrayList<String>();
		categorias1.add("Aprendizaje"); 
		categorias1.add("Robotica"); 
		
		DTEvento e1 = new DTEvento("IA", "Para aprender", "IA", LocalDate.of(2025, 8, 23),
				categorias1, new ArrayList<>(), "noimage.png", EstadoEvento.ENCURSO, 0);

		DTEvento e2 = new DTEvento("IA", "Para aprender", "IA", LocalDate.of(2025, 8, 23),
				categorias1, new ArrayList<>(), "noimage.png", EstadoEvento.ENCURSO, 0);

		ArrayList categorias2 = new ArrayList<String>();
		categorias2.add("Academico");
		
		DTEvento e3 = new DTEvento("Conferencia", "Charla completa", "CLP", LocalDate.of(2015, 8, 23),
				categorias2, new ArrayList<>(), "noimage.png", EstadoEvento.ENCURSO, 0);

		assertEquals(e1, e1);

		assertEquals(e1, e2);
		assertEquals(e2, e1);

		DTEvento e2igual = new DTEvento("IA", "Para aprender", "IA", LocalDate.of(2025, 8, 23),
				categorias1, new ArrayList<>(), "noimage.png", EstadoEvento.ENCURSO, 0);
		assertEquals(e1, e2);

		assertEquals(e2, e2igual);

		assertEquals(e1, e2igual);

		assertNotEquals(e1, e3);

		assertNotEquals(e1, null);
		assertNotEquals(e1, "prueba");
	}

	@Test
	void testHashCodeConsistencia() {
		ArrayList<String> categorias = new ArrayList<String>();
		categorias.add("Aprendizaje");
		categorias.add("Robotica");
		
		DTEvento e1 = new DTEvento("IA", "Para aprender", "IA", LocalDate.of(2025, 8, 23),
				categorias, new ArrayList<>(), "noimage.png", EstadoEvento.ENCURSO, 0);

		DTEvento e2 = new DTEvento("IA", "Para aprender", "IA", LocalDate.of(2025, 8, 23),
				categorias, new ArrayList<>(), "noimage.png", EstadoEvento.ENCURSO, 0);

		// Si dos objetos son iguales, deben tener el mismo hashCode
		assertEquals(e1, e2);
		assertEquals(e1.hashCode(), e2.hashCode());

		// hashCode consistente: debe devolver siempre lo mismo
		int hash1 = e1.hashCode();
		int hash2 = e1.hashCode();
		assertEquals(hash1, hash2);

	}

}
