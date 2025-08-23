package test;

import org.junit.jupiter.api.Test;

import datatypes.NivelPatrocinio;

import logica.Patrocinio;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PatrocinioTest {

    @Test
    void testConstructorYGetters() {
        LocalDate fecha = LocalDate.of(2025, 8, 23);
        int maxEntradas = 50;
        NivelPatrocinio nivel = NivelPatrocinio.PLATA; 
        Patrocinio p = new Patrocinio(
                1,
                100,
                "Edicion2025",
                new BigDecimal("1500.50"),
                "PROMO2025",
                fecha,
                maxEntradas,
                nivel
        );

        assertEquals(1, p.getId());
        assertEquals(100, p.getIdInstitucion());
        assertEquals("Edicion2025", p.getNombreEdicion());
        assertEquals(new BigDecimal("1500.50"), p.getAporte());
        assertEquals("PROMO2025", p.getCodigoPromocional());
        assertEquals(fecha, p.getFecha());
        assertEquals(50, p.getMaxEntradasPatrocinadas());
        assertEquals(nivel, p.getNivel());
    }

    @Test
    void testSetters() {
        Patrocinio p = new Patrocinio();

        p.setId(5);
        p.setIdInstitucion(200);
        p.setNombreEdicion("TestEdition");
        p.setAporte(new BigDecimal("99.99"));
        p.setCodigoPromocional("COD123");
        LocalDate fecha = LocalDate.of(2025, 1, 1);
        p.setFecha(fecha);
        p.setMaxEntradasPatrocinadas(100);
        p.setNivel(NivelPatrocinio.ORO);

        assertEquals(5, p.getId());
        assertEquals(200, p.getIdInstitucion());
        assertEquals("TestEdition", p.getNombreEdicion());
        assertEquals(new BigDecimal("99.99"), p.getAporte());
        assertEquals("COD123", p.getCodigoPromocional());
        assertEquals(fecha, p.getFecha());
        assertEquals(100, p.getMaxEntradasPatrocinadas());
        assertEquals(NivelPatrocinio.ORO, p.getNivel());
    }
}

