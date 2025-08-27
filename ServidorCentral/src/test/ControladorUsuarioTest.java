package test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTUsuario;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;
import logica.Asistente;
import logica.ControladorUsuario;
import logica.ManejadorUsuario;
import logica.Organizador;
import logica.Usuario;

public class ControladorUsuarioTest {

    private ControladorUsuario controlador;
    private ManejadorUsuario manejador;

    @BeforeEach
    void setUp() {
        // Inicializa controlador y limpia el singleton
        controlador = new ControladorUsuario();
        manejador = ManejadorUsuario.getInstance();
        manejador.reset();
    }

    @Test
    void testAltaAsistenteYOrganizador() {
        assertDoesNotThrow(() -> {
            controlador.AltaDeAsistente("valentinap", "Valentina", "val@mail.com", "Pereyra",
                    LocalDate.of(1990, 5, 15), 1);
            controlador.AltaDeOrganizador("org1", "Organizador", "org@mail.com", "descr", "www.org1.com");
        });

        Usuario u = manejador.getUsuario("valentinap");
        assertNotNull(u);
        assertEquals("Valentina", u.getNombre());
        assertEquals("val@mail.com", u.getMail());
        assertTrue(u instanceof Asistente);
        assertEquals("Pereyra", ((Asistente) u).getApellido());

        Usuario v = manejador.getUsuario("org1");
        assertNotNull(v);
        assertEquals("Organizador", v.getNombre());
        assertEquals("org@mail.com", v.getMail());
        assertTrue(v instanceof Organizador);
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
    void testListarUsuarios() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        controlador.AltaDeAsistente("asistente1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);
        controlador.AltaDeOrganizador("org1", "Organizador1", "org1@mail.com", "Descripcion1", "www.org1.com");

        Map<String, DTUsuario> usuarios = controlador.Listar();
        assertEquals(2, usuarios.size());
        assertTrue(usuarios.containsKey("asistente1"));
        assertTrue(usuarios.containsKey("org1"));
        usuarios.values().forEach(dt -> assertNotNull(dt, "Cada valor debe ser un DTUsuario"));
    }

    @Test
    void testLeerUsuario() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        controlador.AltaDeAsistente("asistente1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);

        DTUsuario dt = controlador.Leer("asistente1");
        assertNotNull(dt);
        assertEquals("Juan", dt.getNombre());
    }

    @Test
    void testExisteMail() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        controlador.AltaDeAsistente("user1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);

        assertTrue(manejador.existeMail("juan@mail.com"));
        assertTrue(manejador.existeMail("JUAN@MAIL.COM")); // case-insensitive
        assertFalse(manejador.existeMail("noexiste@mail.com"));
    }

    @Test
    void testExisteNickname() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        controlador.AltaDeAsistente("user1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);

        assertTrue(manejador.existe("user1"));
        assertFalse(manejador.existe("userX"));
    }
    @Test
    void testModificarAsistente() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
    	controlador.AltaDeAsistente("user1", "Juan","juan@mail.com","Perez", LocalDate.of(1990, 5, 15), 1);
    	controlador.ModificarAsistente("user1", "Carlos", "Gomez", LocalDate.of(1985, 3, 20));
    	Usuario u = manejador.getUsuario("user1");
    	assertNotNull(u);
    	assertTrue(u instanceof Asistente);
    	
    	Asistente a=(Asistente) u;
    	assertEquals("Carlos", a.getNombre());
    	assertEquals("Gomez", a.getApellido());
    	assertEquals(LocalDate.of(1985, 3, 20), a.getFechaNac());
    }
    @Test
    void testModificarOrganizador() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
    	controlador.AltaDeOrganizador("user2", "Francisco", "fran@gmail.com", "hola hola", "www.org.com");
    	controlador.ModificarOrganizador("user2", "Org", "nueva descripcion", "www.hola.com");
    	Usuario u= manejador.getUsuario("user2");
    	assertNotNull(u);
    	assertTrue(u instanceof Organizador);
    	Organizador o= (Organizador)u;
    	assertEquals("Org", o.getNombre());
    	assertEquals("nueva descripcion", o.getDescripcion());
    	assertEquals("www.hola.com", o.getWebSite());
    }
    void testModificarUsuarioInexistente() {
    	assertThrows(IllegalArgumentException.class,()->{
    		controlador.ModificarAsistente("no existe", "nombre", "apellido", LocalDate.now());
    	});
    }
    @Test
    void testListarUsuarioVacio() {
    	Map<String, DTUsuario> usuarios= controlador.Listar();
    	assertTrue(usuarios.isEmpty());
    }
}
