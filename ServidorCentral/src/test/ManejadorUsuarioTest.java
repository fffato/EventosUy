package test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import logica.Asistente;
import logica.ManejadorUsuario;
import logica.Organizador;
import logica.Usuario;
import datatypes.DTUsuario;

class ManejadorUsuarioTest {

    private ManejadorUsuario manejador;

    @BeforeEach
    void setUp() {
        manejador = ManejadorUsuario.getInstance();
        manejador.reset(); // Limpiamos antes de cada test
    }

    @Test
    void testAgregarYObtenerUsuario() {
        Usuario u = new Asistente("as1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990,5,15), 1);
        manejador.agregarUsuario(u);

        assertTrue(manejador.existe("as1"));
        assertEquals(u, manejador.getUsuario("as1"));
    }

    @Test
    void testCrearOrganizadorYAsistente() {
        manejador.crearOrganizador("org1", "Maria", "maria@mail.com", "Descripcion", "www.org.com");
        manejador.crearAsistente("as1", "Pedro", "pedro@mail.com", "Gomez", LocalDate.of(1995,3,20), 2);

        Usuario org = manejador.getUsuario("org1");
        Usuario as = manejador.getUsuario("as1");

        assertNotNull(org);
        assertTrue(org instanceof Organizador);
        assertEquals("Maria", org.getNombre());

        assertNotNull(as);
        assertTrue(as instanceof Asistente);
        assertEquals("Pedro", as.getNombre());
    }

    @Test
    void testBorrarUsuario() {
        manejador.crearAsistente("as1", "Pedro", "pedro@mail.com", "Gomez", LocalDate.of(1995,3,20), 2);
        assertTrue(manejador.existe("as1"));

        manejador.borrarUsuario("as1");
        assertFalse(manejador.existe("as1"));
        assertNull(manejador.getUsuario("as1"));
    }

    @Test
    void testGetUsuarios() {
        manejador.crearAsistente("as1", "Pedro", "pedro@mail.com", "Gomez", LocalDate.of(1995,3,20), 2);
        manejador.crearOrganizador("org1", "Maria", "maria@mail.com", "Descripcion", "www.org.com");

        Map<String, DTUsuario> dtUsuarios = manejador.getUsuarios();
        assertEquals(2, dtUsuarios.size());
        assertTrue(dtUsuarios.containsKey("as1"));
        assertTrue(dtUsuarios.containsKey("org1"));
        dtUsuarios.values().forEach(dt -> assertNotNull(dt));
    }

    @Test
    void testSetUsuariosYSetUsuario() {
        Map<String, Usuario> map = new HashMap<>();
        Usuario u1 = new Asistente("as1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990,5,15), 1);
        Usuario u2 = new Organizador("org1", "Maria", "maria@mail.com", "Desc", "www.org.com");
        map.put(u1.getNickname(), u1);
        map.put(u2.getNickname(), u2);

        manejador.setUsuarios(map);

        assertEquals(2, manejador.getUsuarios().size());
        assertTrue(manejador.existe("as1"));
        assertTrue(manejador.existe("org1"));

        Usuario u3 = new Asistente("as2", "Pedro", "pedro@mail.com", "Gomez", LocalDate.of(1995,3,20), 2);
        manejador.setUsuario(u3);
        assertTrue(manejador.existe("as2"));
        assertEquals(u3, manejador.getUsuario("as2"));
    }

    @Test
    void testExisteYExisteMail() {
        manejador.crearAsistente("as1", "Pedro", "Pedro@mail.com", "Gomez", LocalDate.of(1995,3,20), 2);

        assertTrue(manejador.existe("as1"));
        assertFalse(manejador.existe("noexiste"));
        assertTrue(manejador.existeMail("PEDRO@MAIL.COM")); // case-insensitive
        assertFalse(manejador.existeMail("otro@mail.com"));
    }

    @Test
    void testReset() {
        manejador.crearAsistente("as1", "Pedro", "Pedro@mail.com", "Gomez", LocalDate.of(1995,3,20), 2);
        assertTrue(manejador.existe("as1"));

        manejador.reset();
        assertFalse(manejador.existe("as1"));
        assertTrue(manejador.getUsuarios().isEmpty());
    }

    @Test
    void testModificarDatosAsistenteYOrganizador() {
        LocalDate fechaNac = LocalDate.of(1990,5,15);
        manejador.crearAsistente("as1", "Juan", "juan@mail.com", "Perez", fechaNac, 1);
        manejador.crearOrganizador("org1", "Maria", "maria@mail.com", "Desc", "www.org.com");

        // Modificar asistente
        LocalDate nuevaFecha = LocalDate.of(1995,3,20);
        manejador.modificarDatosAsistente("as1", "Pedro", "Gomez", nuevaFecha);
        Asistente a = (Asistente) manejador.getUsuario("as1");
        assertEquals("Pedro", a.getNombre());
        assertEquals("Gomez", a.getApellido());
        assertEquals(nuevaFecha, a.getFechaNac());

        // Modificar organizador
        manejador.modificarDatosOrganizador("org1", "Ana", "NuevaDesc", "www.nuevo.com");
        Organizador o = (Organizador) manejador.getUsuario("org1");
        assertEquals("Ana", o.getNombre());
        assertEquals("NuevaDesc", o.getDescripcion());
        assertEquals("www.nuevo.com", o.getWebSite());
    }
}