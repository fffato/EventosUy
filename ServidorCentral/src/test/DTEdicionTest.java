package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

import datatypes.DTEdicion;
import datatypes.EstadoEdicion;

class DTEdicionTest {

	@Test
	void testConstructorYGetters() {
		LocalDateTime ini = LocalDateTime.of(2025, 1, 10, 9, 0);
		LocalDateTime fin = LocalDateTime.of(2025, 1, 12, 18, 0);
		LocalDateTime fechaCreacion = LocalDateTime.now();
		DTEdicion dto = new DTEdicion("Jornadas", "J25", ini, fin, "Montevideo", "Uruguay", "Org A", fechaCreacion,
				new ArrayList<>(1), EstadoEdicion.INGRESADA, "noimage.png", "video");

		assertEquals("Jornadas", dto.getNombre());
		assertEquals("J25", dto.getSigla());
		assertEquals(ini, dto.getInicio());
		assertEquals(fin, dto.getFin());
		assertEquals("Montevideo", dto.getCiudad());
		assertEquals("Uruguay", dto.getPais());
		assertEquals("Org A", dto.getNombreOrganizador());
		assertEquals(fechaCreacion, dto.getFechaCreacion());
		assertEquals(dto.getTiposRegistro(), new ArrayList<>(1));
	}

	@Test
	void testToString() {
		DTEdicion dto = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0),
				LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), new ArrayList<>(1),
				EstadoEdicion.INGRESADA, "noimage.png", "video");
		String s = dto.toString();
		assertEquals("Jornadas", s);

	}

	@Test
	void testEqualsMismosDatos() {
		DTEdicion a = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0),
				LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), new ArrayList<>(1),
				EstadoEdicion.INGRESADA, "noimage.png", "video");
		DTEdicion b = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0),
				LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), new ArrayList<>(1),
				EstadoEdicion.INGRESADA, "noimage.png", "video");

		assertEquals(a, b);
		assertEquals(a.hashCode(), b.hashCode());
	}

	@Test
	void testNotEqualsCampoDistinto() {
		DTEdicion a = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0),
				LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), new ArrayList<>(1),
				EstadoEdicion.INGRESADA, "noimage.png", "video");
		DTEdicion b = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0),
				LocalDateTime.of(2025, 1, 12, 18, 0), "Buenos Aires", "Argentina", "Org B", LocalDateTime.now(),
				new ArrayList<>(2), EstadoEdicion.INGRESADA, "noimage.png", "video");

		assertNotEquals(a, b);
	}

	@Test
	void testUsoEnHashSet() {
		DTEdicion a = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0),
				LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), new ArrayList<>(1),
				EstadoEdicion.INGRESADA, "noimage.png", "video");
		DTEdicion b = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0),
				LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), new ArrayList<>(1),
				EstadoEdicion.INGRESADA, "noimage.png", "video");

		HashSet<DTEdicion> set = new HashSet<>();
		set.add(a);
		assertTrue(set.contains(b));
	}

	@Test
	void testGetTiposRegistroInicialVacio() {
		DTEdicion dto = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0),
				LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), new ArrayList<>(1),
				EstadoEdicion.INGRESADA, "noimage.png", "video");

		assertEquals(dto.getTiposRegistro(), new ArrayList<>(1));
	}

}
