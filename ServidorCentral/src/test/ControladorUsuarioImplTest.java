package test;

import logica.*;
import datatypes.DTEdicionExtendido;
import datatypes.DTRegistro;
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

    // Manejadores para acceso directo
    private ManejadorUsuario manejadorU;
    private ManejadorInstitucion manejadorI;
    private ManejadorRegistro manejadorR;
    private ManejadorEdicion manejadorE;
    private ManejadorTipoRegistro manejadorT;
    private ManejadorPatrocinio manejadorP;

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
    }

    @Test
    void testAltaAsistenteYOrganizador() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        manejadorI.Crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");

        controlador.AltaDeAsistente("asistente1", "Juan", "juan@mail.com", "contr", "Perez",
                LocalDate.of(1990, 5, 15), "Facultad", "noimage.png");

        controlador.AltaDeOrganizador("org1", "Maria", "maria@mail.com","contr", "Descripcion", "www.org.com", "noimage.png");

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
    void testAltaAsistenteSinInstitucion() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        controlador.AltaDeAsistente("asistente2", "Luis", "luis@mail.com","contr", "Lopez",
                LocalDate.of(1992, 7, 20), null, "noimage.png");

        DTUsuario u = controlador.Leer("asistente2");
        assertNotNull(u);
        assertEquals("Luis", u.getNombre());
        assertEquals("luis@mail.com", u.getMail());
    }

    @Test
    void testUsuarioExistenteException() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        manejadorI.Crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");

        controlador.AltaDeAsistente("user1", "Juan", "juan@mail.com","contr", "Perez",
                LocalDate.of(1990, 5, 15), "Facultad", "noimage.png");

        UsuarioExistenteExcepcion ex = assertThrows(UsuarioExistenteExcepcion.class, () ->
                controlador.AltaDeAsistente("user1", "Pedro", "pedro@mail.com","contr", "Gomez",
                        LocalDate.of(1995, 3, 20), "Facultad", "noimage.png")
        );
        assertEquals("El nombre del usuario ya esta en uso.", ex.getMessage());
    }

    @Test
    void testMailExistenteException() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        manejadorI.Crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");

        controlador.AltaDeAsistente("user1", "Juan", "juan@mail.com","contr", "Perez",
                LocalDate.of(1990, 5, 15), "Facultad", "noimage.png");

        MailExistenteExcepcion ex = assertThrows(MailExistenteExcepcion.class, () ->
                controlador.AltaDeAsistente("user2", "Pedro", "juan@mail.com","contr", "Gomez",
                        LocalDate.of(1995, 3, 20), "Facultad", "noimage.png")
        );
        assertEquals("El mail del usuario ya esta en uso", ex.getMessage());
    }

    @Test
    void testModificarAsistente() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        manejadorI.Crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");
        controlador.AltaDeAsistente("user1", "Juan", "juan@mail.com","contr", "Perez",
                LocalDate.of(1990, 5, 15), "Facultad", "noimage.png");

        controlador.ModificarAsistente("user1", "Carlos","contr", "Gomez", LocalDate.of(1985, 3, 20),"");
        DTUsuario dt = controlador.Leer("user1");
        assertEquals("Carlos", dt.getNombre());
    }

    @Test
    void testModificarOrganizador() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        controlador.AltaDeOrganizador("org1", "Maria", "maria@mail.com","contr", "Descripcion", "www.org.com", "noimage.png");

        controlador.ModificarOrganizador("org1", "Ana", "contr", "Nueva descripcion", "www.nuevo.com","");
        DTUsuario dt = controlador.Leer("org1");
        assertEquals("Ana", dt.getNombre());
    }

    @Test
    void testListarUsuarios() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        manejadorI.Crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");
        controlador.AltaDeAsistente("asistente1", "Juan","contr", "juan@mail.com", "Perez",
                LocalDate.of(1990, 5, 15), "Facultad", "noimage.png");
        controlador.AltaDeOrganizador("org1", "Maria", "maria@mail.com", "contr","Descripcion", "www.org.com", "noimage.png");

        Map<String, DTUsuario> usuarios = controlador.Listar();
        assertEquals(2, usuarios.size());
        assertTrue(usuarios.containsKey("asistente1"));
        assertTrue(usuarios.containsKey("org1"));
    }

    @Test
    void testListarUsuariosVacio() {
        Map<String, DTUsuario> usuarios = controlador.Listar();
        assertTrue(usuarios.isEmpty());
    }

    @Test
    void testListarIdUsuarios() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        manejadorI.Crear("Facultad", "www.fing.edu.uy", "Facultad de Ingeniería", "noimage.png");
        controlador.AltaDeAsistente("asistente1", "Juan", "juan@mail.com","contr", "Perez",
                LocalDate.of(1990, 5, 15), "Facultad", "noimage.png");
        controlador.AltaDeOrganizador("org1", "Maria", "maria@mail.com","contr", "Descripcion", "www.org.com", "noimage.png");

        List<String> usuarios = controlador.ListarIds();
        assertEquals(2, usuarios.size());
        assertTrue(usuarios.contains("asistente1"));
        assertTrue(usuarios.contains("org1"));
    }

    @Test
    void testListarIdsVacio() {
        List<String> ids = controlador.ListarIds();
        assertTrue(ids.isEmpty());
    }

    @Test
    void testExisteInstitucionTrue() {
        manejadorI.Crear("fing", "www.fing.com", "descripcion", "noimage.png");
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
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                controlador.AltaDeAsistente("pedro", "Pedro", "pedro@mail.com", "contr", "P.",
                        LocalDate.now(), "NoExiste", "noimage.png")
        );
        assertEquals("No existe la institución: NoExiste", ex.getMessage());
    }

    @Test
    void testGetRegistrosAsistenteConRegistros() {
        int id = manejadorR.addRegistro(1, 2, "holaNombre", "edicion1", new BigDecimal("100.50"),
                LocalDateTime.of(2000, 12, 5, 10, 30, 15));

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
                LocalDateTime.of(2000, 12, 5, 10, 30, 15));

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

        manejadorE.crear("ed1", "SIGLA", inicio, fin, "Montevideo", "Uruguay", "Org1", fechaCreacion, "noimage.png");
        manejadorE.agregarTipoAEdicion("ed1", idTipo1);
        manejadorE.agregarTipoAEdicion("ed1", idTipo2);

        manejadorR.addRegistro(0, idTipo1, "asistente1", "ed1", new BigDecimal("100"), LocalDateTime.now());

        DTEdicionExtendido dt = controlador.ObtenerDTExtendidoEdicion("ed1");
        assertNotNull(dt);
        assertEquals("ed1", dt.getNombre());
        assertEquals(2, dt.getTiposRegistro().size());
        assertEquals(1, dt.getRegistros().size());
        assertEquals(0, dt.getPatrocinios().size());
    }

    @Test
    void testObtenerDTExtendidoEdicionSinDatos() {
        LocalDateTime ahora = LocalDateTime.now();
        manejadorE.crear("edVacia", "SIG", ahora, ahora.plusDays(1), "Ciudad", "Pais", "Org", ahora, "noimage.png");

        DTEdicionExtendido dt = controlador.ObtenerDTExtendidoEdicion("edVacia");
        assertNotNull(dt);
        assertTrue(dt.getTiposRegistro().isEmpty());
        assertTrue(dt.getRegistros().isEmpty());
        assertTrue(dt.getPatrocinios().isEmpty());
    }
}