package test;

import logica.*;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTPatrocinio;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.DTUsuario;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ControladorUsuarioImplTest {

	private ControladorUsuarioImpl controlador;
	private ManejadorUsuario manejador;
	private ManejadorInstitucion manejadorI;

	@BeforeEach
	void setUp() {
		controlador = new ControladorUsuarioImpl();
		manejador = ManejadorUsuario.getInstance();
		manejadorI=ManejadorInstitucion.getInstance();		
		manejador.reset();
	}

	@Test
	void testAltaAsistenteYOrganizador() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		// Alta de asistente
		controlador.AltaDeAsistente("asistente1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);
		// Alta de organizador
		controlador.AltaDeOrganizador("org1", "Maria", "maria@mail.com", "Descripcion", "www.org.com");

		DTUsuario u = controlador.Leer("asistente1");
		assertNotNull(u);
		assertEquals("Juan", u.getNombre());
		assertEquals("juan@mail.com", u.getMail());

		DTUsuario o = controlador.Leer("org1");
		assertNotNull(o);
		assertEquals("Maria", o.getNombre());
		assertEquals("maria@mail.com", o.getMail());
	}

	@Test
	void testUsuarioExistenteException() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		controlador.AltaDeAsistente("user1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);

		UsuarioExistenteExcepcion ex = assertThrows(UsuarioExistenteExcepcion.class, () -> {
			controlador.AltaDeAsistente("user1", "Pedro", "pedro@mail.com", "Gomez", LocalDate.of(1995, 3, 20), 2);
		});
		assertEquals("El nombre del usuario ya esta en uso.", ex.getMessage());
	}

	@Test
	void testMailExistenteException() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		controlador.AltaDeAsistente("user1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);

		MailExistenteExcepcion ex = assertThrows(MailExistenteExcepcion.class, () -> {
			controlador.AltaDeAsistente("user2", "Pedro", "juan@mail.com", "Gomez", LocalDate.of(1995, 3, 20), 2);
		});
		assertEquals("El mail del usuario ya esta en uso", ex.getMessage());
	}

	@Test
	void testModificarAsistente() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		controlador.AltaDeAsistente("user1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);

		controlador.ModificarAsistente("user1", "Carlos", "Gomez", LocalDate.of(1985, 3, 20));
		DTUsuario dt = controlador.Leer("user1");
		assertEquals("Carlos", dt.getNombre());

	}

	@Test
	void testModificarOrganizador() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		controlador.AltaDeOrganizador("org1", "Maria", "maria@mail.com", "Descripcion", "www.org.com");

		controlador.ModificarOrganizador("org1", "Ana", "Nueva descripcion", "www.nuevo.com");
		DTUsuario dt = controlador.Leer("org1");
		assertEquals("Ana", dt.getNombre());

	}

	@Test
	void testListarUsuarios() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		controlador.AltaDeAsistente("asistente1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);
		controlador.AltaDeOrganizador("org1", "Maria", "maria@mail.com", "Descripcion", "www.org.com");

		Map<String, DTUsuario> usuarios = controlador.Listar();
		assertEquals(2, usuarios.size());
		assertTrue(usuarios.containsKey("asistente1"));
		assertTrue(usuarios.containsKey("org1"));
	}

	@Test
	void testListarIdUsuarios() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		controlador.AltaDeAsistente("asistente1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);
		controlador.AltaDeOrganizador("org1", "Maria", "maria@mail.com", "Descripcion", "www.org.com");

		List<String> usuarios = controlador.ListarIds();
		assertEquals(2, usuarios.size());
		assertTrue(usuarios.contains("asistente1"));
		assertTrue(usuarios.contains("org1"));
	}
	
	@Test
	void testExisteInstitucionTrue() {
		int i= manejadorI.Crear("fing","www.fing.com","descripcion");
		assertTrue(controlador.existeInstitucion(i));
	}
	@Test
	void textExisteInstitucionFalse() {
		assertFalse(controlador.existeInstitucion(99));
	}
	
	@Test
	void testGetRegistrosAsistenteConRegistros() {
		ManejadorRegistro manejadorRegistro= ManejadorRegistro.getInstance();		
		manejadorRegistro.addRegistro(1, 2, "holaNombre", "edicion1", new BigDecimal("100.50"), LocalDateTime.of(2000, 12, 5, 10, 30, 15));
		List<DTRegistro> reg= controlador.getRegistrosAsistente("holaNombre");
		 assertEquals(1, reg.size());
	        assertEquals("holaNombre", reg.get(0).getNicknameAsistente());
	    }
	@Test
	void testGetRegistrosAsistenteSinRegistro() {
		List<DTRegistro> reg= controlador.getRegistrosAsistente("asistenteInexistente");
		assertTrue(reg.isEmpty());
	}
	
	@Test
	void testGetRegistroByIDexiste() {
		ManejadorRegistro manejadorRegistro= ManejadorRegistro.getInstance();	
		int i= manejadorRegistro.addRegistro(1, 2, "holaNombre", "edicion1", new BigDecimal("100.50"), LocalDateTime.of(2000, 12, 5, 10, 30, 15));
		DTRegistro reg= controlador.getRegistrobyId(i);
		assertNotNull(reg);
		assertEquals(i,reg.getId());
	}
	@Test
	 void testGetRegistroByIdNoExiste() {
	        DTRegistro obtenido = controlador.getRegistrobyId(999);
	        assertNull(obtenido);
	}
	@Test
    void testObtenerDTExtendidoEdicionConDatos() {
      
		ManejadorTipoRegistro manejadorTipoRegistro= ManejadorTipoRegistro.getInstance();        
		int idTipo1 = manejadorTipoRegistro.crear("General", "General", new BigDecimal("100"), 50, "ed1");
        int idTipo2 = manejadorTipoRegistro.crear("VIP", "VIP", new BigDecimal("200"), 10, "ed1");

       
        LocalDateTime inicio = LocalDateTime.of(2025, 8, 30, 10, 0);
        LocalDateTime fin = LocalDateTime.of(2025, 9, 1, 18, 0);
        LocalDateTime fechaCreacion = LocalDateTime.now();
        ManejadorEdicion manejadorEdicion= ManejadorEdicion.getInstance(); 
        manejadorEdicion.crear("ed1", "SIGLA", inicio, fin, "Montevideo", "Uruguay", "Org1", fechaCreacion);

      
        manejadorEdicion.agregarTipoAEdicion("ed1", idTipo1);
        manejadorEdicion.agregarTipoAEdicion("ed1", idTipo2);

      
        ManejadorRegistro manejadorRegistro= ManejadorRegistro.getInstance(); 
        manejadorRegistro.addRegistro(0, idTipo1, "asistente1", "ed1", new BigDecimal("100"), LocalDateTime.now());

       
        DTEdicionExtendido dtExtendido = controlador.ObtenerDTExtendidoEdicion("ed1");

        assertNotNull(dtExtendido);
        assertEquals("ed1", dtExtendido.getNombre());
        assertEquals(2, dtExtendido.getTiposRegistro().size());
        assertEquals(1, dtExtendido.getRegistros().size());
        assertEquals(0, dtExtendido.getPatrocinios().size()); 
    }

    @Test
    void testObtenerDTExtendidoEdicionSinDatos() {
       
        LocalDateTime ahora = LocalDateTime.now();
        ManejadorEdicion manejadorEdicion= ManejadorEdicion.getInstance(); 
        manejadorEdicion.crear("edVacia", "SIG", ahora, ahora.plusDays(1), "Ciudad", "Pais", "Org", ahora);

        DTEdicionExtendido dtExtendido = controlador.ObtenerDTExtendidoEdicion("edVacia");

        assertNotNull(dtExtendido);
        assertTrue(dtExtendido.getTiposRegistro().isEmpty());
        assertTrue(dtExtendido.getRegistros().isEmpty());
        assertTrue(dtExtendido.getPatrocinios().isEmpty());
    }
}
	
	

	
	

	
	

