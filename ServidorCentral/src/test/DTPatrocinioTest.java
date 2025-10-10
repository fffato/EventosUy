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
                nombreInstitucion, 
                1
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
    
    
    @Test
    void testToString() {
        LocalDate fecha = LocalDate.of(2025, 8, 23);
        DTPatrocinio dt = new DTPatrocinio(
                2,
                200,
                "EdicionTest",
                new BigDecimal("999.99"),
                "CODIGO123",
                fecha,
                75,
                NivelPatrocinio.ORO,
                "institucion", 
                1
        );

        String s = dt.toString();

        assertTrue(s.contains("Patrocinio #2"));
        assertTrue(s.contains("Edición: EdicionTest"));
        assertTrue(s.contains("Institución ID: 200"));
        assertTrue(s.contains("Aporte: 999.99"));
        assertTrue(s.contains("Código promocional: CODIGO123"));
        assertTrue(s.contains("Fecha: 2025-08-23"));
        assertTrue(s.contains("Entradas patrocinadas: 75"));
        assertTrue(s.contains("Nivel: ORO"));
    }
}
