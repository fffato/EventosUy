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

    private Patrocinio crearPatrocinio(int id, int idInstitucion, String nombreEdicion, NivelPatrocinio nivel) {
        return new Patrocinio(
                id,
                idInstitucion,
                nombreEdicion,
                new BigDecimal("1000.00"),
                "CODE" + id,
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
        Patrocinio p = crearPatrocinio(1, 10, "EdicionX", NivelPatrocinio.ORO);
        manejador.addPatrocinio(p);

        Patrocinio buscado = manejador.getPatrocinio(10, "EdicionX");
        assertNotNull(buscado);
        assertEquals(1, buscado.getId());
    }

    @Test
    void testGetPatrociniosByIdInstitucion() {
        Patrocinio p1 = crearPatrocinio(2, 20, "EdicionA", NivelPatrocinio.PLATA);
        Patrocinio p2 = crearPatrocinio(3, 20, "EdicionB", NivelPatrocinio.ORO);
        manejador.addPatrocinio(p1);
        manejador.addPatrocinio(p2);

        List<Patrocinio> lista = manejador.getPatrocinios(20);
        assertEquals(2, lista.size());
    }

    @Test
    void testGetPatrociniosByNombreEdicion() {
        Patrocinio p1 = crearPatrocinio(4, 30, "EdicionEspecial", NivelPatrocinio.PLATA);
        manejador.addPatrocinio(p1);

        List<Patrocinio> lista = manejador.getPatrocinios("EdicionEspecial");
        assertEquals(1, lista.size());
        assertEquals(4, lista.get(0).getId());
    }

    @Test
    void testRemovePatrocinio() {
        Patrocinio p = crearPatrocinio(5, 40, "EdicionRemove", NivelPatrocinio.BRONCE);
        manejador.addPatrocinio(p);

        boolean removed = manejador.removePatrocinio(5);
        assertTrue(removed);

        assertNull(manejador.getPatrocinio(40, "EdicionRemove"));
    }
}
