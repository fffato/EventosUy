package test;

import datatypes.DTTipoRegistro;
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
        for (Integer id : manejador.getTodos().keySet()) {
            manejador.borrar(id);
        }
        assertEquals(0, manejador.getTodos().size());
    }

    @Test
    public void testSingleton() {
        ManejadorTipoRegistro m1 = ManejadorTipoRegistro.getInstance();
        ManejadorTipoRegistro m2 = ManejadorTipoRegistro.getInstance();
        assertSame(m1, m2);
    }

    @Test
    public void testAgregarYObtenerPorId() {
        TipoRegistro tr = new TipoRegistro("General", "Acceso", new BigDecimal("1000.00"), 200, "Jornadas");
        manejador.agregar(tr);

        int id = tr.getId();
        assertTrue(id > 0);
        assertTrue(manejador.existe(id));

        DTTipoRegistro dto = manejador.obtener(id);
        assertNotNull(dto);
        assertEquals(id, dto.getId());
        assertEquals("General", dto.getNombre());
        assertEquals("Acceso", dto.getDescripcion());
        assertEquals(new BigDecimal("1000.00"), dto.getCosto());
        assertEquals(200, dto.getCupo());
        assertEquals("Jornadas", dto.getNombreEdicion());

        assertEquals(1, manejador.getTodos().size());
    }

    @Test
    public void testCrearInstanciaYRegistrar() {
        manejador.crear("VIP", "Full access", new BigDecimal("2500"), 50, "Conf2025");

        Map<Integer, DTTipoRegistro> todos = manejador.getTodos();
        assertEquals(1, todos.size());

        Map.Entry<Integer, DTTipoRegistro> entry = todos.entrySet().iterator().next();
        Integer id = entry.getKey();
        DTTipoRegistro dto = entry.getValue();

        assertNotNull(dto);
        assertEquals(id.intValue(), dto.getId());
        assertEquals("VIP", dto.getNombre());
        assertEquals("Full access", dto.getDescripcion());
        assertEquals(new BigDecimal("2500"), dto.getCosto());
        assertEquals(50, dto.getCupo());
        assertEquals("Conf2025", dto.getNombreEdicion());
    }

    @Test
    public void testExisteYGetTodos() {
        TipoRegistro a = new TipoRegistro("General", "Acceso", new BigDecimal("1000"), 200, "Jornadas");
        TipoRegistro b = new TipoRegistro("Estudiante", "Desc", new BigDecimal("500"), 120, "Jornadas");
        manejador.agregar(a);
        manejador.agregar(b);

        assertTrue(manejador.existe(a.getId()));
        assertTrue(manejador.existe(b.getId()));

        Map<Integer, DTTipoRegistro> todos = manejador.getTodos();
        assertEquals(2, todos.size());
        assertTrue(todos.containsKey(a.getId()));
        assertTrue(todos.containsKey(b.getId()));
    }

    @Test
    public void testBorrar() {
        TipoRegistro tr = new TipoRegistro("Estudiante", "Desc", new BigDecimal("500.50"), 120, "Jornadas");
        manejador.agregar(tr);

        int id = tr.getId();
        assertTrue(manejador.existe(id));

        manejador.borrar(id);
        assertFalse(manejador.existe(id));
        assertNull(manejador.obtener(id));
        assertEquals(0, manejador.getTodos().size());
    }
    @Test
    public void testObtenerPorEdicion() {
        TipoRegistro tr1 = new TipoRegistro("General", "Acceso completo", new BigDecimal("1000.00"), 200, "Jornadas");
        TipoRegistro tr2 = new TipoRegistro("Estudiante", "Acceso limitado", new BigDecimal("500.00"), 100, "Jornadas");
        TipoRegistro tr3 = new TipoRegistro("VIP", "Acceso premium", new BigDecimal("2000.00"), 50, "Conf2025");

        manejador.agregar(tr1);
        manejador.agregar(tr2);
        manejador.agregar(tr3);

        var listaJornadas = manejador.obtenerPorEdicion("Jornadas");
        assertEquals(2, listaJornadas.size());
        assertTrue(listaJornadas.stream().anyMatch(dto -> dto.getNombre().equals("General")));
        assertTrue(listaJornadas.stream().anyMatch(dto -> dto.getNombre().equals("Estudiante")));

        var listaConf = manejador.obtenerPorEdicion("Conf2025");
        assertEquals(1, listaConf.size());
        assertEquals("VIP", listaConf.get(0).getNombre());

        var listaInexistente = manejador.obtenerPorEdicion("NoExiste");
        assertTrue(listaInexistente.isEmpty());
    }
}
