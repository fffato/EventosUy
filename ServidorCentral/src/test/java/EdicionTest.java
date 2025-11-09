package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTEdicion;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;
import datatypes.EstadoEvento;
import logica.Edicion;
import logica.ManejadorEvento;
import logica.ManejadorTipoRegistro;
import logica.TipoRegistro;

class EdicionTest {
	
	private String evento = "ev";
	
	@BeforeEach
	void inicializar() {
		ManejadorEvento mjdrEvento = ManejadorEvento.getInstance();
		mjdrEvento.clear();
		mjdrEvento.crear(evento, "desc", "E", LocalDate.now(), Set.of("cat"), "img", EstadoEvento.ENCURSO);
	}

	@Test
	void testConstructorYGetters() {
		LocalDateTime inicio = LocalDateTime.of(2025, 5, 10, 9, 0);
		LocalDateTime fin = LocalDateTime.of(2025, 5, 12, 18, 0);
		LocalDateTime fechaCreacion = LocalDateTime.now();

		Edicion ed = new Edicion("Jornadas 2025", "J25", inicio, fin, "Montevideo", "Uruguay", "Org A", fechaCreacion,
				EstadoEdicion.INGRESADA, "noimage.png", "video", evento);

		assertEquals("Jornadas 2025", ed.getNombre());
		assertEquals("J25", ed.getSigla());
		assertEquals(inicio, ed.getInicio());
		assertEquals(fin, ed.getFin());
		assertEquals("Montevideo", ed.getCiudad());
		assertEquals("Uruguay", ed.getPais());
		assertEquals("Org A", ed.getNombreOrganizador());
		assertEquals(fechaCreacion, ed.getFechaCreacion());
	}

	@Test
	void testSetters() {
		LocalDateTime inicio = LocalDateTime.of(2025, 6, 1, 9, 0);
		LocalDateTime fin = LocalDateTime.of(2025, 6, 3, 18, 0);

		Edicion ed = new Edicion("Original", "O25", inicio, fin, "Ciudad A", "Pais A", "Org A", LocalDateTime.now(),
				EstadoEdicion.INGRESADA, "noimage.png", "video", evento);

		ed.setNombre("Nueva");
		ed.setSigla("N25");
		ed.setInicio(inicio.plusDays(1));
		ed.setFin(fin.plusDays(1));
		ed.setCiudad("Ciudad B");
		ed.setPais("Pais B");
		ed.setNombreOrganizador("Org B");

		assertEquals("Nueva", ed.getNombre());
		assertEquals("N25", ed.getSigla());
		assertEquals(inicio.plusDays(1), ed.getInicio());
		assertEquals(fin.plusDays(1), ed.getFin());
		assertEquals("Ciudad B", ed.getCiudad());
		assertEquals("Pais B", ed.getPais());
		assertEquals("Org B", ed.getNombreOrganizador());

	}

	@Test
	void testToString() {
		Edicion ed = new Edicion("Conf 2025", "C25", LocalDateTime.now(), LocalDateTime.now().plusDays(2), "MVD", "UY",
				"Org X", LocalDateTime.now(), EstadoEdicion.INGRESADA, "noimage.png", "video", evento);

		String s = ed.toString();
		assertTrue(s.contains("Edicion"));
		assertTrue(s.contains("Conf 2025"));
		assertTrue(s.contains("tipos:0"));
	}

	@Test
	void testIDs() {
		Edicion ed = new Edicion("Evento X", "X1", LocalDateTime.now(), LocalDateTime.now().plusDays(1), "Ciudad",
				"Pais", "Org X", LocalDateTime.now(), EstadoEdicion.INGRESADA, "noimage.png", "video", evento);

		assertTrue(ed.agregarTipoRegistroId(10));
		assertTrue(ed.agregarTipoRegistroId(20));
		assertFalse(ed.agregarTipoRegistroId(20)); // set no duplica
		assertTrue(ed.quitarTipoRegistroId(20));
		assertFalse(ed.getTiposRegistroIds().contains(20));
	}

	@Test
	void testGetTiposRegistroIdsValidos() {
		var mt = ManejadorTipoRegistro.getInstance();

		Edicion ed = new Edicion("Jornadas", "J25", LocalDateTime.now(), LocalDateTime.now().plusDays(2), "Montevideo",
				"Uruguay", "Org J", LocalDateTime.now(), EstadoEdicion.INGRESADA, "noimage.png", "video", evento);

		TipoRegistro trG = new TipoRegistro("General", "Acceso", new BigDecimal("1000.00"), 200, "Jornadas");
		mt.agregar(trG);
		TipoRegistro trE = new TipoRegistro("Estudiante", "Desc", new BigDecimal("500.50"), 120, "Jornadas");
		mt.agregar(trE);

		assertTrue(ed.agregarTipoRegistroId(trG.getId()));
		assertTrue(ed.agregarTipoRegistroId(trE.getId()));

		List<DTTipoRegistro> lista = ed.getTiposRegistro();
		assertEquals(2, lista.size());

		assertTrue(lista.stream().anyMatch(dto -> dto.getId() == trG.getId()));
		assertTrue(lista.stream().anyMatch(dto -> dto.getId() == trE.getId()));

		assertTrue(ed.quitarTipoRegistroId(trE.getId()));
		assertEquals(1, ed.getTiposRegistro().size());
	}

	@Test
	void testGetDt() {
		LocalDateTime inicio = LocalDateTime.of(2025, 1, 10, 9, 0);
		LocalDateTime fin = LocalDateTime.of(2025, 1, 12, 18, 0);
		LocalDateTime fechaCreacion = LocalDateTime.now();

		Edicion ed = new Edicion("Jornadas de Software", "JS25", inicio, fin, "Montevideo", "Uruguay", "Org JS",
				fechaCreacion, EstadoEdicion.INGRESADA, "noimage.png", "video", evento);

		DTEdicion dto = ed.getDt();

		assertNotNull(dto);
		assertEquals(ed.getNombre(), dto.getNombre());
		assertEquals(ed.getSigla(), dto.getSigla());
		assertEquals(ed.getInicio(), dto.getInicio());
		assertEquals(ed.getFin(), dto.getFin());
		assertEquals(ed.getCiudad(), dto.getCiudad());
		assertEquals(ed.getPais(), dto.getPais());
		assertEquals(ed.getNombreOrganizador(), dto.getNombreOrganizador());
		assertEquals(ed.getFechaCreacion(), dto.getFechaCreacion());
	}

}
