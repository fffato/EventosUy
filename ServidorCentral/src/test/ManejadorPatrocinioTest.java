package test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import logica.ManejadorPatrocinio;
import logica.Patrocinio;

import datatypes.NivelPatrocinio;

import static org.junit.jupiter.api.Assertions.*;

class ManejadorPatrocinioTest {

    private ManejadorPatrocinio manejador;

    @BeforeEach
    void setUp() {
        manejador = ManejadorPatrocinio.getInstance();

        for (Patrocinio p : manejador.getPatrocinios("")) {
            manejador.removePatrocinio(p.getId());
        }
        for (Patrocinio p : manejador.getPatrocinios(1)) {
            manejador.removePatrocinio(p.getId());
        }
    }

    private int crearPatrocinio(int idInstitucion, String nombreEdicion, NivelPatrocinio nivel) {
        return manejador.addPatrocinio(
                idInstitucion,
                nombreEdicion,
                new BigDecimal("1000.00"),
                "CODE",
                LocalDate.of(2025, 1, 1),
                200,
                nivel
        );
    }

    @Test
    void testSingleton() {
        ManejadorPatrocinio m1 = ManejadorPatrocinio.getInstance();
        ManejadorPatrocinio m2 = ManejadorPatrocinio.getInstance();
        assertSame(m1, m2);
    }

    @Test
    void testAddAndGetByIdInstitucionYEdicion() {
        int id = crearPatrocinio(10, "EdicionX", NivelPatrocinio.ORO);

        Patrocinio buscado = manejador.getPatrocinio(10, "EdicionX");
        assertNotNull(buscado);
        assertEquals(id, buscado.getId());
    }

    @Test
    void testGetPatrociniosByIdInstitucion() {
        crearPatrocinio(20, "EdicionA", NivelPatrocinio.PLATA);
        crearPatrocinio(20, "EdicionB", NivelPatrocinio.ORO);

        List<Patrocinio> lista = manejador.getPatrocinios(20);
        assertEquals(2, lista.size());
    }

    @Test
    void testGetPatrociniosByNombreEdicion() {
        int id = crearPatrocinio(30, "EdicionEspecial", NivelPatrocinio.PLATA);

        List<Patrocinio> lista = manejador.getPatrocinios("EdicionEspecial");
        assertEquals(1, lista.size());
        assertEquals(id, lista.get(0).getId());
    }

    @Test
    void testRemovePatrocinio() {
        int id = crearPatrocinio(40, "EdicionRemove", NivelPatrocinio.BRONCE);

        boolean removed = manejador.removePatrocinio(id);
        assertTrue(removed);

        assertNull(manejador.getPatrocinio(40, "EdicionRemove"));
    }
}
