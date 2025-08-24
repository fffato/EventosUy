package test;

import logica.ManejadorTipoRegistro;
import logica.TipoRegistro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ManejadorTipoRegistroTest {

    private ManejadorTipoRegistro manejador;

    @BeforeEach
    public void setUp() {
        manejador = ManejadorTipoRegistro.getInstance();
        // limpiar estado sin clear(): borramos lo existente
        for (Integer id : manejador.getTodos().keySet()) {
            manejador.borrar(id);
        }
        assertEquals(0, manejador.getTodos().size());
    }

    @Test
    public void testSingleton() {
        ManejadorTipoRegistro m1 = ManejadorTipoRegistro.getInstance();
        ManejadorTipoRegistro m2 = ManejadorTipoRegistro.getInstance();
        assertSame(m1, m2, "Debe ser singleton");
    }

    @Test
    public void testAgregarYGetPorId() {
        var tr = new TipoRegistro("General", "Acceso", new BigDecimal("1000.00"), 200, "Jornadas");
        manejador.agregar(tr);

        int id = tr.getId();
        assertTrue(id > 0);
        assertTrue(manejador.existe(id));
        assertSame(tr, manejador.get(id));
        assertEquals(1, manejador.getTodos().size());
    }

    @Test
    public void testCrearInstanciaYRegistrar() {
        manejador.crear("VIP", "Full access", new BigDecimal("2500"), 50, "Conf2025");

        Map<Integer, TipoRegistro> todos = manejador.getTodos();
        assertEquals(1, todos.size());

        var entry = todos.entrySet().iterator().next();
        Integer id = entry.getKey();
        TipoRegistro tr = entry.getValue();

        assertNotNull(tr);
        assertEquals(id.intValue(), tr.getId());
        assertEquals("VIP", tr.getNombre());
        assertEquals("Conf2025", tr.getNombreEdicion());
        assertSame(tr, manejador.get(id));
    }

    @Test
    public void testExisteYGetTodos() {
        var a = new TipoRegistro("General", "Acceso", new BigDecimal("1000"), 200, "Jornadas");
        var b = new TipoRegistro("Estudiante", "Desc", new BigDecimal("500"), 120, "Jornadas");
        manejador.agregar(a);
        manejador.agregar(b);

        assertTrue(manejador.existe(a.getId()));
        assertTrue(manejador.existe(b.getId()));
        assertEquals(2, manejador.getTodos().size());
    }

    @Test
    public void testBorrar() {
        var tr = new TipoRegistro("Estudiante", "Desc", new BigDecimal("500.50"), 120, "Jornadas");
        manejador.agregar(tr);
        int id = tr.getId();

        assertTrue(manejador.existe(id));
        manejador.borrar(id);
        assertFalse(manejador.existe(id));
        assertNull(manejador.get(id));
        assertEquals(0, manejador.getTodos().size());
    }
}
