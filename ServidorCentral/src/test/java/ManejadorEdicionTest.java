package test.java;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTEdicion;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;
import datatypes.EstadoEvento;
import logica.Edicion;
import logica.ManejadorEdicion;
import logica.ManejadorEvento;
import logica.ManejadorTipoRegistro;

public class ManejadorEdicionTest {

	private ManejadorEdicion mjdrEdicion;
	private String evento = "ev";

	@BeforeEach
	public void setUp() {
		mjdrEdicion = ManejadorEdicion.getInstance();
		ManejadorEvento mjdrEvento = ManejadorEvento.getInstance();
		mjdrEvento.clear();
		mjdrEdicion.clear();
		mjdrEvento.crear(evento, "desc", "E", LocalDate.now(), Set.of("cat"), "img", EstadoEvento.ENCURSO);
		
	}

	private Edicion nuevaEdicion() {
		return new Edicion("Jornadas 2025", "J25", LocalDateTime.of(2025, 5, 10, 9, 0),
				LocalDateTime.of(2025, 5, 12, 18, 0), "Montevideo", "Uruguay", "Org", LocalDateTime.now(),
				EstadoEdicion.INGRESADA, "noimage.png", "video", evento);
	}

	@Test
	public void testSingleton() {
		ManejadorEdicion m1 = ManejadorEdicion.getInstance();
		ManejadorEdicion m2 = ManejadorEdicion.getInstance();
		assertSame(m1, m2);
	}

	@Test
	public void testAgregarYObtener() {
		Edicion ed = nuevaEdicion();
		mjdrEdicion.agregar(ed);

		assertTrue(mjdrEdicion.existe("Jornadas 2025"));
		DTEdicion obtenido = mjdrEdicion.obtener("Jornadas 2025");
		assertNotNull(obtenido);
		assertEquals("J25", obtenido.getSigla());
		assertEquals("Montevideo", obtenido.getCiudad());
		assertEquals("Uruguay", obtenido.getPais());
		assertEquals("Org", obtenido.getNombreOrganizador());
	}

	@Test
	public void testCrear() {
		mjdrEdicion.crear("Conf 2025", "C25", LocalDateTime.of(2025, 6, 1, 9, 0), LocalDateTime.of(2025, 6, 3, 18, 0),
				"MVD", "UY", "Org Conf", LocalDateTime.now(), "noimage.png", "urlVideo", evento);

		assertTrue(mjdrEdicion.existe("Conf 2025"));
		DTEdicion e = mjdrEdicion.obtener("Conf 2025");
		assertNotNull(e);
		assertEquals("C25", e.getSigla());
		assertEquals("Org Conf", e.getNombreOrganizador());

		Map<String, DTEdicion> todos = mjdrEdicion.getTodos();
		assertEquals(1, todos.size());
		assertEquals("Org Conf", todos.get("Conf 2025").getNombreOrganizador());
	}

	@Test
	public void testBorrar() {
		Edicion ed = nuevaEdicion();
		mjdrEdicion.agregar(ed);

		assertTrue(mjdrEdicion.existe("Jornadas 2025"));
		mjdrEdicion.borrar("Jornadas 2025");
		assertFalse(mjdrEdicion.existe("Jornadas 2025"));
		assertNull(mjdrEdicion.obtener("Jornadas 2025"));
		assertEquals(0, mjdrEdicion.getTodos().size());
	}

	@Test
	public void testGetTodos() {
		mjdrEdicion.agregar(nuevaEdicion());
		mjdrEdicion.crear("Conf 2025", "C25", LocalDateTime.of(2025, 6, 1, 9, 0), LocalDateTime.of(2025, 6, 3, 18, 0),
				"MVD", "UY", "Org", LocalDateTime.now(), "noimage.png", "urlVideo", evento);
		Map<String, DTEdicion> todos = mjdrEdicion.getTodos();
		assertEquals(2, todos.size());
		assertEquals("Org", todos.get("Jornadas 2025").getNombreOrganizador());
		assertEquals("Org", todos.get("Conf 2025").getNombreOrganizador());
	}

	@Test
	public void testEdicionTieneTipoParametrosNulos() {
		// nombreEdicion nulo
		assertFalse(mjdrEdicion.edicionTieneTipo(null, "General"));
		// nombreTipoRegistro nulo
		mjdrEdicion.agregar(nuevaEdicion());
		assertFalse(mjdrEdicion.edicionTieneTipo("Jornadas 2025", null));
	}

	@Test
	public void testEdicionTieneTipoEdicionInexistente() {
		assertFalse(mjdrEdicion.edicionTieneTipo("NoExiste", "General"));
	}

	@Test
	public void testEdicionTieneTipoSinTipos() {
		mjdrEdicion.agregar(nuevaEdicion()); // Edición sin tipos asociados
		assertFalse(mjdrEdicion.edicionTieneTipo("Jornadas 2025", "General"));
	}

	@Test
	public void testEdicionTieneTipoExisteporId() {
		Edicion ed = nuevaEdicion();
		mjdrEdicion.agregar(ed);

		var mTR = ManejadorTipoRegistro.getInstance();
		int idGeneral = mTR.crear("General", "Acceso a charlas", new BigDecimal("1000.00"), 200, "Jornadas 2025");
		int idVip = mTR.crear("VIP", "Acceso completo", new BigDecimal("3000.00"), 50, "Jornadas 2025");

		ed.agregarTipoRegistroId(idGeneral);
		ed.agregarTipoRegistroId(idVip);

		assertTrue(mjdrEdicion.edicionTieneTipo("Jornadas 2025", "General"));
		assertTrue(mjdrEdicion.edicionTieneTipo("Jornadas 2025", "VIP"));
		assertFalse(mjdrEdicion.edicionTieneTipo("Jornadas 2025", "Estudiante"));
	}

	@Test
	public void testGetTiposRegistroDeEdicion() {
		// edición inexistente, lista vacía
		List<DTTipoRegistro> tiposInexistente = mjdrEdicion.getTiposRegistroDeEdicion("NoExiste");
		assertNotNull(tiposInexistente);
		assertTrue(tiposInexistente.isEmpty());

		// edición sin tipos, lista vacía
		mjdrEdicion.agregar(nuevaEdicion());
		List<DTTipoRegistro> tiposVacia = mjdrEdicion.getTiposRegistroDeEdicion("Jornadas 2025");
		assertNotNull(tiposVacia);
		assertTrue(tiposVacia.isEmpty());

		// edición con tipos, lista con los nombres esperados
		ManejadorTipoRegistro mTR = ManejadorTipoRegistro.getInstance();
		int idGeneral = mTR.crear("General", "Acceso a charlas", new BigDecimal("1000.00"), 200, "Jornadas 2025");
		int idVip = mTR.crear("VIP", "Acceso completo", new BigDecimal("3000.00"), 50, "Jornadas 2025");

		Edicion ed = new Edicion("Jornadas 2025", "J25", LocalDateTime.of(2025, 5, 10, 9, 0),
				LocalDateTime.of(2025, 5, 12, 18, 0), "Montevideo", "Uruguay", "Org", LocalDateTime.now(),
				EstadoEdicion.INGRESADA, "noimage.png", "video", evento);
		ed.agregarTipoRegistroId(idGeneral);
		ed.agregarTipoRegistroId(idVip);
		mjdrEdicion.borrar("Jornadas 2025"); // reemplazo por la edición con tipos
		mjdrEdicion.agregar(ed);

		List<DTTipoRegistro> tipos = mjdrEdicion.getTiposRegistroDeEdicion("Jornadas 2025");
		assertEquals(2, tipos.size());
		assertTrue(tipos.stream().anyMatch(t -> "General".equals(t.getNombre())));
		assertTrue(tipos.stream().anyMatch(t -> "VIP".equals(t.getNombre())));
	}

	@Test
	public void testAgregarTipoAEdicionOk() {
		// edición vacía
		String nombreEdicion = "Expo 2025";
		mjdrEdicion.crear(nombreEdicion, "E25", LocalDateTime.of(2025, 7, 1, 9, 0), LocalDateTime.of(2025, 7, 3, 18, 0),
				"Montevideo", "Uruguay", "Org Expo", LocalDateTime.now(), "noimage.png", "urlVideo", evento);

		// tipo de registro asociado a esa edición
		ManejadorTipoRegistro mTR = ManejadorTipoRegistro.getInstance();
		int idGeneral = mTR.crear("General", "Acceso base", new BigDecimal("1500.00"), 300, nombreEdicion);

		// agrego el tipo a la edición
		boolean agregado = mjdrEdicion.agregarTipoAEdicion(nombreEdicion, idGeneral);
		assertTrue(agregado, "Debería agregar el id de tipo a la edición");

		assertTrue(mjdrEdicion.edicionTieneTipo(nombreEdicion, "General"));
	}

	@Test
	public void testAgregarTipoAEdicionEdicionInexistente() {
		boolean result = mjdrEdicion.agregarTipoAEdicion("NoExiste", 12345);
		assertFalse(result);
	}
	 @Test
	    public void testSetEstadoEdicionYEsAceptada() {
	        Edicion ed = nuevaEdicion();
	        mjdrEdicion.agregar(ed);

	        // Estado inicial
	        assertFalse(mjdrEdicion.esAceptada("Jornadas 2025"));

	        // Cambiar estado a ACEPTADA
	        mjdrEdicion.setEstadoEdicion("Jornadas 2025", EstadoEdicion.ACEPTADA);
	        assertTrue(mjdrEdicion.esAceptada("Jornadas 2025"));

	        // Cambiar estado a RECHAZADA
	        mjdrEdicion.setEstadoEdicion("Jornadas 2025", EstadoEdicion.RECHAZADA);
	        assertFalse(mjdrEdicion.esAceptada("Jornadas 2025"));

	        // Intentar con edición inexistente
	        assertThrows(IllegalArgumentException.class, () -> {
	            mjdrEdicion.setEstadoEdicion("NoExiste", EstadoEdicion.ACEPTADA);
	        });

	        assertThrows(IllegalArgumentException.class, () -> {
	            mjdrEdicion.esAceptada("NoExiste");
	        });
	    }

	    @Test
	    public void testObtenerEdiciones() {
	        mjdrEdicion.clear();
	        mjdrEdicion.agregar(nuevaEdicion());
	        mjdrEdicion.crear("Conf 2026", "C26", LocalDateTime.of(2026, 6, 1, 9, 0),
	                LocalDateTime.of(2026, 6, 3, 18, 0), "MVD", "UY", "Org", LocalDateTime.now(),
	                "noimage.png", "urlVideo", evento);

	        List<DTEdicion> lista = mjdrEdicion.obtenerEdiciones();
	        assertEquals(2, lista.size());
	        assertTrue(lista.stream().anyMatch(e -> "Jornadas 2025".equals(e.getNombre())));
	        assertTrue(lista.stream().anyMatch(e -> "Conf 2026".equals(e.getNombre())));
	    }

	    @Test
	    public void testArchivarEdicion() {
	        mjdrEdicion.agregar(nuevaEdicion());

	        // No debería lanzar excepción si existe
	        assertDoesNotThrow(() -> mjdrEdicion.archivarEdicion("Jornadas 2025"));

	        // Debería lanzar si no existe
	        assertThrows(IllegalArgumentException.class, () -> mjdrEdicion.archivarEdicion("NoExiste"));
	    }

	    @Test
	    public void testGetEdicionesArchivadasPorOrganizador() {
	        List<DTEdicion> resultado = mjdrEdicion.getEdicionesArchivadasPorOrganizador("Org");
	        assertNull(resultado, "Por ahora el método devuelve null (no implementado)");
	    }

}
