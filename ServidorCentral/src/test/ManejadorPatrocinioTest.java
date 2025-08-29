package test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import logica.ManejadorPatrocinio;

import datatypes.NivelPatrocinio;
import datatypes.DTPatrocinio;

import static org.junit.jupiter.api.Assertions.*;

class ManejadorPatrocinioTest {

    private ManejadorPatrocinio manejador;

    @BeforeEach	
    void setUp() {
        this.manejador = ManejadorPatrocinio.getInstance();
        manejador.clear();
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
        int p = crearPatrocinio(10, "EdicionX", NivelPatrocinio.ORO);

        DTPatrocinio buscado = manejador.getPatrocinio(10, "EdicionX");
        assertNotNull(buscado);
        assertEquals(p, buscado.getId());
    }

    @Test
    void testGetPatrociniosByIdInstitucion() {
        crearPatrocinio(20, "EdicionA", NivelPatrocinio.PLATA);
        crearPatrocinio(20, "EdicionB", NivelPatrocinio.ORO);

        List<DTPatrocinio> lista = manejador.getPatrociniosPorIdInstitucion(20);
        assertEquals(2, lista.size());
    }

    @Test
    void testGetPatrociniosByNombreEdicion() {
        int p = crearPatrocinio(30, "EdicionEspecial", NivelPatrocinio.PLATA);

        List<DTPatrocinio> lista = manejador.getPatrociniosPorNombreEdicion("EdicionEspecial");
        assertEquals(1, lista.size());
        assertEquals(p, lista.get(0).getId());
    }

    @Test
    void testRemovePatrocinio() {
        int p = crearPatrocinio(40, "EdicionRemove", NivelPatrocinio.BRONCE);

        boolean removed = manejador.removePatrocinio(p);
        assertTrue(removed);

        assertNull(manejador.getPatrocinio(40, "EdicionRemove"));
    }
}

