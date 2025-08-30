package test;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import datatypes.DTPatrocinio;
import datatypes.NivelPatrocinio;

public class DTPatrocinioTest {

    @Test
    void testGetters() {
        LocalDate fecha = LocalDate.of(2025, 8, 23);
        int maxEntradas = 50;
        NivelPatrocinio nivel = NivelPatrocinio.PLATA; 
        String nombreInstitucion = "UDELAR";

        DTPatrocinio dt = new DTPatrocinio(
                1,
                100,
                "Edicion2025",
                new BigDecimal("1500.50"),
                "PROMO2025",
                fecha,
                maxEntradas,
                nivel,
                nombreInstitucion
        );

        assertEquals(1, dt.getId());
        assertEquals(100, dt.getIdInstitucion());
        assertEquals("Edicion2025", dt.getNombreEdicion());
        assertEquals(new BigDecimal("1500.50"), dt.getAporte());
        assertEquals("PROMO2025", dt.getCodigoPromocional());
        assertEquals(fecha, dt.getFecha());
        assertEquals(maxEntradas, dt.getMaxEntradasPatrocinadas());
        assertEquals(nivel, dt.getNivel());
        assertEquals(nombreInstitucion, dt.getNombreInstitucion());
    }
}
