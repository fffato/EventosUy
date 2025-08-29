package test;

import datatypes.DTEdicion;
import logica.Edicion;
import logica.ManejadorEdicion;
import logica.ManejadorTipoRegistro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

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
        return new Edicion("Jornadas 2025", "J25", LocalDateTime.of(2025, 5, 10, 9, 0), LocalDateTime.of(2025, 5, 12, 18, 0), "Montevideo", "Uruguay", "Org", LocalDateTime.now());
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
        manejador.agregar(ed);

        assertTrue(manejador.existe("Jornadas 2025"));
        DTEdicion obtenido = manejador.Obtener("Jornadas 2025");
        assertNotNull(obtenido);
        assertEquals("J25", obtenido.getSigla());
        assertEquals("Montevideo", obtenido.getCiudad());
        assertEquals("Uruguay", obtenido.getPais());
        assertEquals("Org", obtenido.getNombreOrganizador());
    }

    @Test
    public void testCrear() {
        manejador.crear("Conf 2025", "C25", LocalDateTime.of(2025, 6, 1, 9, 0), LocalDateTime.of(2025, 6, 3, 18, 0), "MVD", "UY", "Org Conf", LocalDateTime.now());

        assertTrue(manejador.existe("Conf 2025"));
        DTEdicion e = manejador.Obtener("Conf 2025");
        assertNotNull(e);
        assertEquals("C25", e.getSigla());
        assertEquals("Org Conf", e.getNombreOrganizador());

        Map<String, DTEdicion> todos = manejador.getTodos();
        assertEquals(1, todos.size());
        assertEquals("Org Conf", todos.get("Conf 2025").getNombreOrganizador());
    }

    @Test
    public void testBorrar() {
        Edicion ed = nuevaEdicion();
        manejador.agregar(ed);

        assertTrue(manejador.existe("Jornadas 2025"));
        manejador.borrar("Jornadas 2025");
        assertFalse(manejador.existe("Jornadas 2025"));
        assertNull(manejador.Obtener("Jornadas 2025"));
        assertEquals(0, manejador.getTodos().size());
    }

    @Test
    public void testGetTodos() {
        manejador.agregar(nuevaEdicion());
        manejador.crear("Conf 2025", "C25", LocalDateTime.of(2025, 6, 1, 9, 0), LocalDateTime.of(2025, 6, 3, 18, 0), "MVD", "UY", "Org", LocalDateTime.now());
        Map<String, DTEdicion> todos = manejador.getTodos();
        assertEquals(2, todos.size());
        assertEquals("Org", todos.get("Jornadas 2025").getNombreOrganizador());
        assertEquals("Org", todos.get("Conf 2025").getNombreOrganizador());
    }
    
    @Test
    public void testEdicionTieneTipo_ParametrosNulos() {
        // nombreEdicion nulo
        assertFalse(manejador.edicionTieneTipo(null, "General"));
        // nombreTipoRegistro nulo
        manejador.agregar(nuevaEdicion());
        assertFalse(manejador.edicionTieneTipo("Jornadas 2025", null));
    }

    @Test
    public void testEdicionTieneTipo_EdicionInexistente() {
        assertFalse(manejador.edicionTieneTipo("NoExiste", "General"));
    }

    @Test
    public void testEdicionTieneTipo_SinTipos() {
        manejador.agregar(nuevaEdicion()); // Edición sin tipos asociados
        assertFalse(manejador.edicionTieneTipo("Jornadas 2025", "General"));
    }

    @Test
    public void testEdicionTieneTipo_Existe_porId() {
        Edicion ed = nuevaEdicion();
        manejador.agregar(ed);

        var mTR = ManejadorTipoRegistro.getInstance();
        int idGeneral = mTR.crear("General", "Acceso a charlas", new BigDecimal("1000.00"), 200, "Jornadas 2025");
        int idVip = mTR.crear("VIP", "Acceso completo", new BigDecimal("3000.00"), 50, "Jornadas 2025");

        ed.agregarTipoRegistroId(idGeneral);
        ed.agregarTipoRegistroId(idVip);

        assertTrue(manejador.edicionTieneTipo("Jornadas 2025", "General"));
        assertTrue(manejador.edicionTieneTipo("Jornadas 2025", "VIP"));
        assertFalse(manejador.edicionTieneTipo("Jornadas 2025", "Estudiante"));
    }
    
}
