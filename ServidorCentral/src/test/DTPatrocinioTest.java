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
        DTPatrocinio dt = new DTPatrocinio(
                1,
                100,
                "Edicion2025",
                new BigDecimal("1500.50"),
                "PROMO2025",
                fecha,
                maxEntradas,
                nivel
        );

        assertEquals(dt.getId(), 1);
        assertEquals(dt.getIdInstitucion(), 100);
        assertEquals(dt.getNombreEdicion(), "Edicion2025");
        assertEquals(dt.getAporte(), new BigDecimal("1500.50"));
        assertEquals(dt.getCodigoPromocional(), "PROMO2025");
        assertEquals(dt.getFecha(), fecha);
        assertEquals(dt.getMaxEntradasPatrocinadas(), maxEntradas);
        assertEquals(dt.getNivel(), nivel);

	}
}

