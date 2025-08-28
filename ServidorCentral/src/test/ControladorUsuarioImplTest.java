package test;

import logica.*;
import datatypes.DTUsuario;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ControladorUsuarioTest {

    private ControladorUsuario controlador;
    private ManejadorUsuario manejador;

    @BeforeEach
    void setUp() {
        controlador = new ControladorUsuario();
        manejador = ManejadorUsuario.getInstance();
        manejador.reset(); // limpia todos los usuarios antes de cada test
    }

    @Test
    void testAltaAsistenteYOrganizador() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        // Alta de asistente
        controlador.AltaDeAsistente("asistente1", "Juan", "juan@mail.com", "Perez", LocalDate.of(1990, 5, 15), 1);
        // Alta de organizador
        controlador.AltaDeOrganizador("org1", "Maria", "maria@mail.com", "Descripcion", "www.org.com");

        // Verificamos que se guardaron correctamente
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

        // Modificamos el asistente
        controlador.ModificarAsistente("user1", "Carlos", "Gomez", LocalDate.of(1985, 3, 20));
        DTUsuario dt = controlador.Leer("user1");
        assertEquals("Carlos", dt.getNombre());
        // Asumimos que DTUsuario tiene método para apellido si es asistente
    }

    @Test
    void testModificarOrganizador() throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
        controlador.AltaDeOrganizador("org1", "Maria", "maria@mail.com", "Descripcion", "www.org.com");

        controlador.ModificarOrganizador("org1", "Ana", "Nueva descripcion", "www.nuevo.com");
        DTUsuario dt = controlador.Leer("org1");
        assertEquals("Ana", dt.getNombre());
        // Asumimos que DTUsuario tiene métodos para descripcion y web si es organizador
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
}

