package test;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import datatypes.NivelPatrocinio;
import datatypes.DTPatrocinio;

import static org.junit.jupiter.api.Assertions.*;

class DTPatrocinioTest {

    @Test
    void testConstructorAndGetters() {
        int id = 1;
        int idInstitucion = 42;
        String nombreEdicion = "EdicionTest";
        BigDecimal aporte = new BigDecimal("1500.50");
        String codigoPromocional = "PROMO2025";
        LocalDate fecha = LocalDate.of(2025, 5, 20);
        int maxEntradas = 300;
        NivelPatrocinio nivel = NivelPatrocinio.ORO;

        DTPatrocinio dto = new DTPatrocinio(
                id, idInstitucion, nombreEdicion, aporte,
                codigoPromocional, fecha, maxEntradas, nivel
        );

        assertEquals(id, dto.getId());
        assertEquals(idInstitucion, dto.getIdInstitucion());
        assertEquals(nombreEdicion, dto.getNombreEdicion());
        assertEquals(aporte, dto.getAporte());
        assertEquals(codigoPromocional, dto.getCodigoPromocional());
        assertEquals(fecha, dto.getFecha());
        assertEquals(maxEntradas, dto.getMaxEntradasPatrocinadas());
        assertEquals(nivel, dto.getNivel());
    }

    @Test
    void testDifferentInstancesIndependence() {
        DTPatrocinio dto1 = new DTPatrocinio(
                1, 10, "Ed1", new BigDecimal("1000"), "CODE1",
                LocalDate.of(2025, 1, 1), 100, NivelPatrocinio.PLATA
        );

        DTPatrocinio dto2 = new DTPatrocinio(
                2, 20, "Ed2", new BigDecimal("2000"), "CODE2",
                LocalDate.of(2026, 2, 2), 200, NivelPatrocinio.BRONCE
        );

        assertNotEquals(dto1.getId(), dto2.getId());
        assertNotEquals(dto1.getIdInstitucion(), dto2.getIdInstitucion());
        assertNotEquals(dto1.getNombreEdicion(), dto2.getNombreEdicion());
        assertNotEquals(dto1.getAporte(), dto2.getAporte());
        assertNotEquals(dto1.getCodigoPromocional(), dto2.getCodigoPromocional());
        assertNotEquals(dto1.getFecha(), dto2.getFecha());
        assertNotEquals(dto1.getMaxEntradasPatrocinadas(), dto2.getMaxEntradasPatrocinadas());
        assertNotEquals(dto1.getNivel(), dto2.getNivel());
    }
}
