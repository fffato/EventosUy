package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Set;

import org.junit.jupiter.api.Test;

import datatypes.DTInstitucion;

public class DTInstitucionTest {

	@Test
	public void testConstructorYGetters() {
		ArrayList<String> asistentes = new ArrayList<>();
		asistentes.add("asistente1");
		asistentes.add("asistente2");

		DTInstitucion institucion = new DTInstitucion(1, "Instituto Test", "www.instituto.com", "Descripción de prueba",
				asistentes, "noimage.png");

		assertEquals(1, institucion.getId());
		assertEquals("Instituto Test", institucion.getNombre());
		assertEquals("www.instituto.com", institucion.getWebsite());
		assertEquals("Descripción de prueba", institucion.getDescripcion());
		assertTrue(institucion.getAsistentes().contains("asistente1"));
		assertTrue(institucion.getAsistentes().contains("asistente2"));
		assertEquals(2, institucion.getAsistentes().size());
	}

	@Test
	public void testAsistentesVacio() {
		DTInstitucion institucion = new DTInstitucion(2, "Instituto Vacío", "www.vacio.com", "Sin asistentes", new ArrayList<>(),
				"noimage.png");

		assertEquals(0, institucion.getAsistentes().size());
	}
}
