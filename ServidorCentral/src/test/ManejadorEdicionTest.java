package test;

import logica.Edicion;
import logica.ManejadorEdicion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ManejadorEdicionTest {

    private ManejadorEdicion manejador;

    @BeforeEach
    public void setUp() {
        manejador = ManejadorEdicion.getInstance();

        for (String k : manejador.getTodos().keySet()) {
            manejador.borrar(k);
        }
        assertEquals(0, manejador.getTodos().size());
    }

    private Edicion nuevaEdicion() {
        return new Edicion(
                "Jornadas 2025",
                "J25",
                LocalDateTime.of(2025, 5, 10, 9, 0),
                LocalDateTime.of(2025, 5, 12, 18, 0),
                "Montevideo",
                "Uruguay"
        );
    }

    @Test
    public void testSingleton() {
        ManejadorEdicion m1 = ManejadorEdicion.getInstance();
        ManejadorEdicion m2 = ManejadorEdicion.getInstance();
        assertSame(m1, m2, "Debe ser singleton");
    }

    @Test
    public void testAgregarYGet() {
        Edicion ed = nuevaEdicion();
        manejador.agregar(ed);

        assertTrue(manejador.existe("Jornadas 2025"));
        Edicion obtenido = manejador.get("Jornadas 2025");
        assertNotNull(obtenido);
        assertEquals("J25", obtenido.getSigla());
        assertEquals("Montevideo", obtenido.getCiudad());
        assertEquals("Uruguay", obtenido.getPais());
    }

    @Test
    public void testCrear() {
        manejador.crear(
                "Conf 2025",
                "C25",
                LocalDateTime.of(2025, 6, 1, 9, 0),
                LocalDateTime.of(2025, 6, 3, 18, 0),
                "MVD",
                "UY"
        );

        assertTrue(manejador.existe("Conf 2025"));
        Edicion e = manejador.get("Conf 2025");
        assertNotNull(e);
        assertEquals("C25", e.getSigla());

        Map<String, Edicion> todos = manejador.getTodos();
        assertEquals(1, todos.size());
    }

    @Test
    public void testBorrar() {
        Edicion ed = nuevaEdicion();
        manejador.agregar(ed);

        assertTrue(manejador.existe("Jornadas 2025"));
        manejador.borrar("Jornadas 2025");
        assertFalse(manejador.existe("Jornadas 2025"));
        assertNull(manejador.get("Jornadas 2025"));
        assertEquals(0, manejador.getTodos().size());
    }

    @Test
    public void testGetTodos() {
        manejador.agregar(nuevaEdicion());
        manejador.crear(
                "Conf 2025", "C25",
                LocalDateTime.of(2025, 6, 1, 9, 0),
                LocalDateTime.of(2025, 6, 3, 18, 0),
                "MVD", "UY"
        );
        assertEquals(2, manejador.getTodos().size());
    }
}
