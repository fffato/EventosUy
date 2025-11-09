package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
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

import datatypes.DTEdicionExtendido;
import datatypes.DTInstitucion;
import datatypes.DTRegistro;
import datatypes.DTUsuario;
import datatypes.EstadoEvento;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;
import logica.ControladorUsuarioImpl;
import logica.ManejadorEdicion;
import logica.ManejadorEvento;
import logica.ManejadorInstitucion;
import logica.ManejadorPatrocinio;
import logica.ManejadorRegistro;
import logica.ManejadorTipoRegistro;
import logica.ManejadorUsuario;

class ControladorUsuarioImplTest {

	private ControladorUsuarioImpl controlador;

	// Manejadores para acceso directo
	private ManejadorUsuario manejadorU;
	private ManejadorInstitucion manejadorI;
	private ManejadorRegistro manejadorR;
	private ManejadorEdicion manejadorE;
	private ManejadorTipoRegistro manejadorT;
	private ManejadorPatrocinio manejadorP;
	
	private String nombreEvento = "ev";

	@BeforeEach
	void setUp() {
		controlador = new ControladorUsuarioImpl();

		// Instanciar manejadores
		manejadorU = ManejadorUsuario.getInstance();
		manejadorI = ManejadorInstitucion.getInstance();
		manejadorR = ManejadorRegistro.getInstance();
		manejadorE = ManejadorEdicion.getInstance();
		manejadorT = ManejadorTipoRegistro.getInstance();
		manejadorP = ManejadorPatrocinio.getInstance();

		// Resetear todos antes de cada test
		manejadorU.reset();
		manejadorI.reset();
		manejadorR.reset();
		manejadorE.clear();
		manejadorT.reset();
		manejadorP.clear();
		
		ManejadorEvento mjdrEvento = ManejadorEvento.getInstance();
		mjdrEvento.clear();
		mjdrEvento.crear(nombreEvento, "desc", "E", LocalDate.now(), Set.of("cat"), "img", EstadoEvento.ENCURSO);
	}

	@Test
	void testAltaAsistenteYOrganizador() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		manejadorI.crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");

		controlador.altaDeAsistente("asistente1", "Juan", "juan@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15),
				"Facultad", "noimage.png");

		controlador.altaDeOrganizador("org1", "Maria", "maria@mail.com", "contr", "Descripcion", "www.org.com",
				"noimage.png");

		DTUsuario u = controlador.leer("asistente1");
		assertNotNull(u);
		assertEquals("Juan", u.getNombre());
		assertEquals("juan@mail.com", u.getMail());

		DTUsuario o = controlador.leer("org1");
		assertNotNull(o);
		assertEquals("Maria", o.getNombre());
		assertEquals("maria@mail.com", o.getMail());
	}

	@Test
	void testAltaAsistenteSinInstitucion() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		controlador.altaDeAsistente("asistente2", "Luis", "luis@mail.com", "contr", "Lopez", LocalDate.of(1992, 7, 20),
				null, "noimage.png");

		DTUsuario u = controlador.leer("asistente2");
		assertNotNull(u);
		assertEquals("Luis", u.getNombre());
		assertEquals("luis@mail.com", u.getMail());
	}

	@Test
	void testUsuarioExistenteException() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		manejadorI.crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");

		controlador.altaDeAsistente("user1", "Juan", "juan@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15),
				"Facultad", "noimage.png");

		UsuarioExistenteExcepcion ex = assertThrows(UsuarioExistenteExcepcion.class,
				() -> controlador.altaDeAsistente("user1", "Pedro", "pedro@mail.com", "contr", "Gomez",
						LocalDate.of(1995, 3, 20), "Facultad", "noimage.png"));
		assertEquals("El nombre del usuario ya esta en uso.", ex.getMessage());
	}

	@Test
	void testMailExistenteException() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		manejadorI.crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");

		controlador.altaDeAsistente("user1", "Juan", "juan@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15),
				"Facultad", "noimage.png");

		MailExistenteExcepcion ex = assertThrows(MailExistenteExcepcion.class,
				() -> controlador.altaDeAsistente("user2", "Pedro", "juan@mail.com", "contr", "Gomez",
						LocalDate.of(1995, 3, 20), "Facultad", "noimage.png"));
		assertEquals("El mail del usuario ya esta en uso", ex.getMessage());
	}

	@Test
	void testModificarAsistente() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		manejadorI.crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");
		controlador.altaDeAsistente("user1", "Juan", "juan@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15),
				"Facultad", "noimage.png");

		controlador.modificarAsistente("user1", "Carlos", "contr", "Gomez", LocalDate.of(1985, 3, 20), "");
		DTUsuario dt = controlador.leer("user1");
		assertEquals("Carlos", dt.getNombre());
	}

	@Test
	void testModificarOrganizador() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		controlador.altaDeOrganizador("org1", "Maria", "maria@mail.com", "contr", "Descripcion", "www.org.com",
				"noimage.png");

		controlador.modificarOrganizador("org1", "Ana", "contr", "Nueva descripcion", "www.nuevo.com", "");
		DTUsuario dt = controlador.leer("org1");
		assertEquals("Ana", dt.getNombre());
	}

	@Test
	void testListarUsuarios() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		manejadorI.crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");
		controlador.altaDeAsistente("asistente1", "Juan", "contr", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15),
				"Facultad", "noimage.png");
		controlador.altaDeOrganizador("org1", "Maria", "maria@mail.com", "contr", "Descripcion", "www.org.com",
				"noimage.png");

		Map<String, DTUsuario> usuarios = controlador.listar();
		assertEquals(2, usuarios.size());
		assertTrue(usuarios.containsKey("asistente1"));
		assertTrue(usuarios.containsKey("org1"));
	}

	@Test
	void testListarUsuariosVacio() {
		Map<String, DTUsuario> usuarios = controlador.listar();
		assertTrue(usuarios.isEmpty());
	}

	@Test
	void testListarIdUsuarios() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		manejadorI.crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");
		controlador.altaDeAsistente("asistente1", "Juan", "juan@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15),
				"Facultad", "noimage.png");
		controlador.altaDeOrganizador("org1", "Maria", "maria@mail.com", "contr", "Descripcion", "www.org.com",
				"noimage.png");

		List<String> usuarios = controlador.listarIds();
		assertEquals(2, usuarios.size());
		assertTrue(usuarios.contains("asistente1"));
		assertTrue(usuarios.contains("org1"));
	}

	@Test
	void testListarIdsVacio() {
		List<String> ids = controlador.listarIds();
		assertTrue(ids.isEmpty());
	}

	@Test
	void testExisteInstitucionTrue() {
		manejadorI.crear("fing", "www.fing.com", "descripcion", "noimage.png");
		assertTrue(controlador.existeInstitucion("fing"));
	}

	@Test
	void testExisteInstitucionFalse() {
		assertFalse(controlador.existeInstitucion("noExiste"));
	}

	@Test
	void testExisteInstitucionNull() {
		assertFalse(controlador.existeInstitucion(null));
	}

	@Test
	void testAltaAsistenteInstitucionInexistente() {
		IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
				() -> controlador.altaDeAsistente("pedro", "Pedro", "pedro@mail.com", "contr", "P.", LocalDate.now(),
						"NoExiste", "noimage.png"));
		assertEquals("No existe la institución: NoExiste", ex.getMessage());
	}

	@Test
	void testGetRegistrosAsistenteConRegistros() {
		int id = manejadorR.addRegistro(1, 2, "holaNombre", "edicion1", new BigDecimal("100.50"),
				LocalDateTime.of(2000, 12, 5, 10, 30, 15), false);

		List<DTRegistro> reg = controlador.getRegistrosAsistente("holaNombre");
		assertEquals(1, reg.size());
		assertEquals("holaNombre", reg.get(0).getNicknameAsistente());
	}

	@Test
	void testGetRegistrosAsistenteSinRegistro() {
		List<DTRegistro> reg = controlador.getRegistrosAsistente("asistenteInexistente");
		assertTrue(reg.isEmpty());
	}

	@Test
	void testGetRegistroByIDexiste() {
		int id = manejadorR.addRegistro(1, 2, "holaNombre", "edicion1", new BigDecimal("100.50"),
				LocalDateTime.of(2000, 12, 5, 10, 30, 15), false);

		DTRegistro reg = controlador.getRegistrobyId(id);
		assertNotNull(reg);
		assertEquals(id, reg.getId());
	}

	@Test
	void testGetRegistroByIdNoExiste() {
		DTRegistro reg = controlador.getRegistrobyId(999);
		assertNull(reg);
	}

	@Test
	void testObtenerDTExtendidoEdicionConDatos() {
		int idTipo1 = manejadorT.crear("General", "General", new BigDecimal("100"), 50, "ed1");
		int idTipo2 = manejadorT.crear("VIP", "VIP", new BigDecimal("200"), 10, "ed1");

		LocalDateTime inicio = LocalDateTime.of(2025, 8, 30, 10, 0);
		LocalDateTime fin = LocalDateTime.of(2025, 9, 1, 18, 0);
		LocalDateTime fechaCreacion = LocalDateTime.now();

		manejadorE.crear("ed1", "SIGLA", inicio, fin, "Montevideo", "Uruguay", "Org1", fechaCreacion, "noimage.png", "urlVideo", nombreEvento);
		manejadorE.agregarTipoAEdicion("ed1", idTipo1);
		manejadorE.agregarTipoAEdicion("ed1", idTipo2);

		manejadorR.addRegistro(0, idTipo1, "asistente1", "ed1", new BigDecimal("100"), LocalDateTime.now(), false);

		DTEdicionExtendido dt = controlador.obtenerDTExtendidoEdicion("ed1");
		assertNotNull(dt);
		assertEquals("ed1", dt.getNombre());
		assertEquals(2, dt.getTiposRegistro().size());
		assertEquals(1, dt.getRegistros().size());
		assertEquals(0, dt.getPatrocinios().size());
	}

	@Test
	void testObtenerDTExtendidoEdicionSinDatos() {
		LocalDateTime ahora = LocalDateTime.now();
		manejadorE.crear("edVacia", "SIG", ahora, ahora.plusDays(1), "Ciudad", "Pais", "Org", ahora, "noimage.png", "urlVideo", nombreEvento);

		DTEdicionExtendido dt = controlador.obtenerDTExtendidoEdicion("edVacia");
		assertNotNull(dt);
		assertTrue(dt.getTiposRegistro().isEmpty());
		assertTrue(dt.getRegistros().isEmpty());
		assertTrue(dt.getPatrocinios().isEmpty());
	}
	
	
	//agregados
	@Test
	void testObtenerdtTipoRegistroIdExisteYNoExiste() {
	    // no existe
	    assertNull(controlador.obtenerdtTipoRegistroId(9999));

	    // existe
	    int idTR = manejadorT.crear("General", "desc", new BigDecimal("123.45"), 10, "edX");
	    assertNotNull(controlador.obtenerdtTipoRegistroId(idTR));
	    assertEquals(idTR, controlador.obtenerdtTipoRegistroId(idTR).getId());
	}

	@Test
	void testGetDTInstitucionById() {
	    manejadorI.crear("fing", "https://www.fing.edu.uy", "Facultad", "noimage.png");
	    int id = manejadorI.getId("fing");
	    DTInstitucion dt = controlador.getDTInstitucionById(id);
	    assertNotNull(dt);
	    assertEquals(id, dt.getId());
	    assertEquals("fing", dt.getNombre());
	}

	@Test
	void testGetUsuarioExisteYNoExiste() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
	    controlador.altaDeOrganizador("org1", "Org Uno", "org1@mail.com", "pw", "desc", "web", "img.png");
	    assertNotNull(controlador.getUsuario("org1"));
	    assertNull(controlador.getUsuario("no_va"));
	}

	@Test
	void testGetUsuarioPorMailAsistenteYOrganizador() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
	    // asistente
	    controlador.altaDeAsistente("asis1", "Ana", "ana@mail.com", "pw", "Pérez", LocalDate.of(1999, 1, 1), null, "img.png");
	    DTUsuario ua = controlador.getUsuarioPorMail("ana@mail.com");
	    assertNotNull(ua);
	    assertEquals("asis1", ua.getNickname());

	    // organizador
	    controlador.altaDeOrganizador("org1", "Org Uno", "org@mail.com", "pw", "d", "web", "img");
	    DTUsuario uo = controlador.getUsuarioPorMail("org@mail.com");
	    assertNotNull(uo);
	    assertEquals("org1", uo.getNickname());

	    // no existe
	    assertNull(controlador.getUsuarioPorMail("noexiste@mail.com"));
	}

	@Test
	void testAltaDeOrganizadorNicknameDuplicado() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
	    controlador.altaDeOrganizador("org1", "Org Uno", "org1@mail.com", "pw", "desc", "web", "img.png");
	    UsuarioExistenteExcepcion ex = assertThrows(UsuarioExistenteExcepcion.class,
	            () -> controlador.altaDeOrganizador("org1", "Otro", "otro@mail.com", "pw", "d", "w", "img"));
	    assertEquals("El nombre del usuario ya esta en uso.", ex.getMessage());
	}

	@Test
	void testAltaDeOrganizadorMailDuplicado() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
	    controlador.altaDeOrganizador("org1", "Org Uno", "igual@mail.com", "pw", "desc", "web", "img.png");
	    MailExistenteExcepcion ex = assertThrows(MailExistenteExcepcion.class,
	            () -> controlador.altaDeOrganizador("org2", "Org Dos", "igual@mail.com", "pw", "d", "w", "img"));
	    assertEquals("El mail del usuario ya esta en uso.", ex.getMessage());
	}

	@Test
	void testAltaAsistenteConInstitucionVacia() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
	    // String vacío debe tratarse como "sin institución" → no debería fallar
	    controlador.altaDeAsistente("asis2", "Luis", "luis2@mail.com", "pw", "López",
	            LocalDate.of(1990, 2, 2), "", "img.png");

	    DTUsuario u = controlador.leer("asis2");
	    assertNotNull(u);
	    assertEquals("Luis", u.getNombre());
	    assertEquals("luis2@mail.com", u.getMail());
	}

	@Test
	void testObtenerDTExtendidoEdicionNoExiste() {
	    assertNull(controlador.obtenerDTExtendidoEdicion("no_tal"));
	}

	
	
	
}