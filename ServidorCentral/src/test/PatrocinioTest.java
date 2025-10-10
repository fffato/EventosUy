package test;

import org.junit.jupiter.api.Test;

import datatypes.NivelPatrocinio;
import datatypes.DTPatrocinio;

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
        String nombreInstitucion = "UDELAR";
        
        Patrocinio p = new Patrocinio(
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

        assertEquals(1, p.getId());
        assertEquals(100, p.getIdInstitucion());
        assertEquals("Edicion2025", p.getNombreEdicion());
        assertEquals(new BigDecimal("1500.50"), p.getAporte());
        assertEquals("PROMO2025", p.getCodigoPromocional());
        assertEquals(fecha, p.getFecha());
        assertEquals(maxEntradas, p.getMaxEntradasPatrocinadas());
        assertEquals(nivel, p.getNivel());
        assertEquals(nombreInstitucion, p.getNombreInstitucion());
    }

    @Test
    void testSetters() {
        Patrocinio p = new Patrocinio();

        p.setIdInstitucion(200);
        p.setNombreEdicion("TestEdition");
        p.setAporte(new BigDecimal("99.99"));
        p.setCodigoPromocional("COD123");
        LocalDate fecha = LocalDate.of(2025, 1, 1);
        p.setFecha(fecha);
        p.setMaxEntradasPatrocinadas(100);
        p.setNivel(NivelPatrocinio.ORO);
        p.setNombreInstitucion("ORT");

        assertEquals(200, p.getIdInstitucion());
        assertEquals("TestEdition", p.getNombreEdicion());
        assertEquals(new BigDecimal("99.99"), p.getAporte());
        assertEquals("COD123", p.getCodigoPromocional());
        assertEquals(fecha, p.getFecha());
        assertEquals(100, p.getMaxEntradasPatrocinadas());
        assertEquals(NivelPatrocinio.ORO, p.getNivel());
        assertEquals("ORT", p.getNombreInstitucion());
    }
    
    @Test
    void testGetDt() {
        LocalDate fecha = LocalDate.of(2025, 8, 23);
        int maxEntradas = 50;
        NivelPatrocinio nivel = NivelPatrocinio.PLATA; 
        String nombreInstitucion = "FING";
        
        Patrocinio p = new Patrocinio(
                1,
                100,
                "edicion2025",
                new BigDecimal("1500.50"),
                "promo2025",
                fecha,
                maxEntradas,
                nivel,
                nombreInstitucion, 
                1
        );

        DTPatrocinio dt = p.getDt();

        assertEquals(dt.getId(), p.getId());
        assertEquals(dt.getIdInstitucion(), p.getIdInstitucion());
        assertEquals(dt.getNombreEdicion(), p.getNombreEdicion());
        assertEquals(dt.getAporte(), p.getAporte());
        assertEquals(dt.getCodigoPromocional(), p.getCodigoPromocional());
        assertEquals(dt.getFecha(), p.getFecha());
        assertEquals(dt.getMaxEntradasPatrocinadas(), p.getMaxEntradasPatrocinadas());
        assertEquals(dt.getNivel(), p.getNivel());
        assertEquals(dt.getNombreInstitucion(), p.getNombreInstitucion()); 
    }
}
