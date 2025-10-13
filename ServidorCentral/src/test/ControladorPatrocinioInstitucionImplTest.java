package test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.NivelPatrocinio;
import excepciones.CostoExcedidoException;
import excepciones.InstitucionYaExisteExcepcion;
import excepciones.PatrocinioYaExiste;
import logica.ControladorPatrocinioInstitucionImpl;
import logica.ManejadorEvento;
import logica.ManejadorInstitucion;
import logica.ManejadorPatrocinio;
import logica.ManejadorTipoRegistro;

class ControladorPatrocinioInstitucionImplTest {

	private ControladorPatrocinioInstitucionImpl controlador;

	@BeforeEach
	void setup() {
		controlador = new ControladorPatrocinioInstitucionImpl();
		ManejadorInstitucion.getInstance().obtener().clear();
		ManejadorInstitucion.getInstance().reiniciarContador();
		ManejadorPatrocinio.getInstance().clear();
	}

	private int crearTipoRegistro(String nombreEdicion, BigDecimal costo) {
		return ManejadorTipoRegistro.getInstance().crear("General_" + System.nanoTime(), "Entrada general", costo, 100,
				nombreEdicion);
	}

	@Test
	void testAltaInstitucionExitosa() throws InstitucionYaExisteExcepcion {
		String nombre = "UDELAR_" + System.nanoTime();
		controlador.altaInstitucion(nombre, "www.udelar.edu.uy", "Universidad de la Republica", "noimage.png");

		assertEquals(1, ManejadorInstitucion.getInstance().obtener().size());
		int idInstitucion = ManejadorInstitucion.getInstance().obtener().keySet().iterator().next();
		assertTrue(ManejadorInstitucion.getInstance().existe(idInstitucion));
	}

	@Test
	void testAltaInstitucionDuplicadaLanzaExcepcion() throws InstitucionYaExisteExcepcion {
		String nombre = "ORT_" + System.nanoTime();
		controlador.altaInstitucion(nombre, "www.ort.edu.uy", "Universidad ORT", "noimage.png");

		assertThrows(InstitucionYaExisteExcepcion.class, () -> {
			controlador.altaInstitucion(nombre, "www.ort.edu.uy", "Universidad ORT", "noimage.png");
		});
	}

	@Test
	void testAltaPatrocinioExitoso() throws CostoExcedidoException, PatrocinioYaExiste, InstitucionYaExisteExcepcion {
		String nombreInstitucion = "UCU_" + System.nanoTime();
		int idInstitucion = ManejadorInstitucion.getInstance().crear(nombreInstitucion, "www.ucu.edu.uy",
				"Universidad Catolica", "noimage.png");

		String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
		int idTipoRegistro = crearTipoRegistro(nombreEdicionTipo, new BigDecimal("50.0"));

		controlador.altaPatrocinio(nombreEdicionTipo, idInstitucion, NivelPatrocinio.PLATA, new BigDecimal("500"),
				idTipoRegistro, LocalDate.now(), 1, "cod1" + System.nanoTime(), nombreInstitucion);
	}

	@Test
	void testAltaPatrocinioCostoExcedido() throws InstitucionYaExisteExcepcion {
		String nombreInstitucion = "ORT_" + System.nanoTime();
		int idInstitucion = ManejadorInstitucion.getInstance().crear(nombreInstitucion, "www.ort.edu.uy",
				"Universidad ORT", "noimage.png");

		String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
		int idTipoRegistro = crearTipoRegistro(nombreEdicionTipo, new BigDecimal("100.0"));

		BigDecimal aportePequeno = new BigDecimal("100");

		assertThrows(CostoExcedidoException.class, () -> {
			controlador.altaPatrocinio(nombreEdicionTipo, idInstitucion, NivelPatrocinio.ORO, aportePequeno,
					idTipoRegistro, LocalDate.now(), 5, "cod2" + System.nanoTime(), nombreInstitucion);
		});
	}

	@Test
	void testAltaPatrocinioDuplicado() throws CostoExcedidoException, PatrocinioYaExiste, InstitucionYaExisteExcepcion {
		String nombreInstitucion = "FING_" + System.nanoTime();
		int idInstitucion = ManejadorInstitucion.getInstance().crear(nombreInstitucion, "www.fing.edu.uy",
				"Facultad de Ingenieria", "noimage.png");

		String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
		int idTipoRegistro = crearTipoRegistro(nombreEdicionTipo, new BigDecimal("50.0"));

		String nombreEdicionPatrocinio = "EdicionPatrocinio_" + System.nanoTime();

		controlador.altaPatrocinio(nombreEdicionPatrocinio, idInstitucion, NivelPatrocinio.ORO, new BigDecimal("500"),
				idTipoRegistro, LocalDate.now(), 1, "cod3" + System.nanoTime(), nombreInstitucion);

		assertThrows(PatrocinioYaExiste.class, () -> {
			controlador.altaPatrocinio(nombreEdicionPatrocinio, idInstitucion, NivelPatrocinio.ORO,
					new BigDecimal("500"), idTipoRegistro, LocalDate.now(), 1, "cod4" + System.nanoTime(),
					nombreInstitucion);
		});
	}

	@Test
	void testObtenerDetalles() throws CostoExcedidoException, PatrocinioYaExiste, InstitucionYaExisteExcepcion {
		String nombreInstitucion = "FING_" + System.nanoTime();
		int idInstitucion = ManejadorInstitucion.getInstance().crear(nombreInstitucion, "www.fing.edu.uy",
				"Facultad de Ingenieria", "noimage.png");

		String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
		int idTipoRegistro = crearTipoRegistro(nombreEdicionTipo, new BigDecimal("50.0"));

		String nombreEdicionPatrocinio = "EdicionPatrocinio_" + System.nanoTime();

		controlador.altaPatrocinio(nombreEdicionPatrocinio, idInstitucion, NivelPatrocinio.ORO, new BigDecimal("500"),
				idTipoRegistro, LocalDate.now(), 1, "cod5" + System.nanoTime(), nombreInstitucion);

		// Caso exitoso, existe el patrocinio
		var dtp = controlador.obtenerDetalles(idInstitucion, nombreEdicionPatrocinio);
		assertNotNull(dtp);
		assertEquals(idInstitucion, dtp.getIdInstitucion());
		assertEquals(nombreEdicionPatrocinio, dtp.getNombreEdicion());

		// Caso null, patrocinio no existe
		var dtpInexistente = controlador.obtenerDetalles(idInstitucion, "NombreInexistente");
		assertNull(dtpInexistente);
	}

	@Test
	void testObtenerInstituciones() throws InstitucionYaExisteExcepcion {
		controlador.altaInstitucion("UDELAR", "www.udelar.edu.uy", "Universidad de la Republica", "noimage.png");
		controlador.altaInstitucion("ORT", "www.ort.edu.uy", "Universidad ORT", "noimage.png");

		var instituciones = controlador.obtenerInstituciones();
		assertEquals(2, instituciones.size());
		assertTrue(instituciones.stream().anyMatch(i -> i.getNombre().equals("UDELAR")));
		assertTrue(instituciones.stream().anyMatch(i -> i.getNombre().equals("ORT")));
	}

	@Test
	void testObtenerTiposRegistro() {
		String nombreEdicion = "Edicion2025";
		int idTipo1 = crearTipoRegistro(nombreEdicion, new BigDecimal("50.0"));
		int idTipo2 = crearTipoRegistro(nombreEdicion, new BigDecimal("100.0"));

		var tipos = controlador.obtenerTiposRegistro();
		assertTrue(tipos.stream().anyMatch(t -> t.getId() == idTipo1));
		assertTrue(tipos.stream().anyMatch(t -> t.getId() == idTipo2));
	}

	@Test
	void testListarEventosYEdiciones() throws InstitucionYaExisteExcepcion {
		ManejadorEvento me = ManejadorEvento.getInstance();
		me.clear();
		me.crear("Evento1", "Desc1", "SIG1", java.time.LocalDate.now(), java.util.Set.of("Cat1"), "noimage.png");
		me.agregarEdicionAEvento("Evento1", "EdicionA");
		me.agregarEdicionAEvento("Evento1", "EdicionB");

		me.crear("Evento2", "Desc2", "SIG2", java.time.LocalDate.now(), java.util.Set.of("Cat2"), "noimage.png");
		me.agregarEdicionAEvento("Evento2", "EdicionX");

		Map<String, java.util.List<String>> eventosYEdiciones = controlador.listarEventosYEdiciones();

		assertTrue(eventosYEdiciones.containsKey("Evento1"));
		assertTrue(eventosYEdiciones.containsKey("Evento2"));
		assertEquals(2, eventosYEdiciones.get("Evento1").size());
		assertTrue(eventosYEdiciones.get("Evento1").contains("EdicionA"));
		assertTrue(eventosYEdiciones.get("Evento1").contains("EdicionB"));

		assertEquals(1, eventosYEdiciones.get("Evento2").size());
		assertTrue(eventosYEdiciones.get("Evento2").contains("EdicionX"));
	}

	@Test
	void testObtenerTiposRegistroPorEdicion() {
		String edicion1 = "Edicion2025_A";
		String edicion2 = "Edicion2025_B";

		int idTipo1 = crearTipoRegistro(edicion1, new BigDecimal("50.0"));
		int idTipo2 = crearTipoRegistro(edicion1, new BigDecimal("100.0"));
		int idTipo3 = crearTipoRegistro(edicion2, new BigDecimal("200.0"));

		var listaEdicion1 = controlador.obtenerTiposRegistroPorEdicion(edicion1);
		assertEquals(2, listaEdicion1.size());
		assertTrue(listaEdicion1.stream().anyMatch(t -> t.getId() == idTipo1));
		assertTrue(listaEdicion1.stream().anyMatch(t -> t.getId() == idTipo2));

		var listaEdicion2 = controlador.obtenerTiposRegistroPorEdicion(edicion2);
		assertEquals(1, listaEdicion2.size());
		assertEquals(idTipo3, listaEdicion2.get(0).getId());

		var listaInexistente = controlador.obtenerTiposRegistroPorEdicion("NoExiste");
		assertTrue(listaInexistente.isEmpty());
	}
}
