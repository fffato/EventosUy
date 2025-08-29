package test;

import logica.TipoRegistro;
import datatypes.DTTipoRegistro;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class TipoRegistroTest {

    @Test
    void testConstructorYGetters() {
        TipoRegistro tr = new TipoRegistro("General", "Acceso a charlas",
                new BigDecimal("1000.00"), 200, "Jornadas 2025");
        tr.setId(10);
        
        assertEquals("General", tr.getNombre());
        assertEquals("Acceso a charlas", tr.getDescripcion());
        assertEquals(new BigDecimal("1000.00"), tr.getCosto());
        assertEquals(200, tr.getCupo());
        assertEquals("Jornadas 2025", tr.getNombreEdicion());
        assertEquals(10, tr.getId());
    }

    @Test
    void testSetters() {
        var tr = new TipoRegistro("General", "Acceso",
                new BigDecimal("1000"), 200, "Edicion A");

        tr.setNombre("Estudiante");
        tr.setDescripcion("Descuento estudiantes");
        tr.setCosto(new BigDecimal("500.50"));
        tr.setCupo(120);
        tr.setNombreEdicion("Edicion B");

        assertEquals("Estudiante", tr.getNombre());
        assertEquals("Descuento estudiantes", tr.getDescripcion());
        assertEquals(new BigDecimal("500.50"), tr.getCosto());
        assertEquals(120, tr.getCupo());
        assertEquals("Edicion B", tr.getNombreEdicion());
    }

    @Test
    void testToString() {
        var tr = new TipoRegistro("VIP", "Full access",
                new BigDecimal("2500"), 50, "Conf 2025");

        String s = tr.toString();
        assertTrue(s.contains("TipoRegistro"));
        assertTrue(s.contains("VIP"));
        assertTrue(s.contains("Conf 2025"));
        // id aún no asignado por el manejador → debería ser "0"
        assertTrue(s.contains("id:0"));
    }

    @Test
    void testGetDt() {
    	TipoRegistro tr = new TipoRegistro( "General","Acceso a charlas",new BigDecimal("1000.00"),200,"Jornadas 2025");

    	DTTipoRegistro dto = tr.getDt();

        // Assert: verifico que los datos coincidan
        assertNotNull(dto);
        assertEquals(tr.getId(), dto.getId());
        assertEquals(tr.getNombre(), dto.getNombre());
        assertEquals(tr.getDescripcion(), dto.getDescripcion());
        assertEquals(tr.getCosto(), dto.getCosto());
        assertEquals(tr.getCupo(), dto.getCupo());
        assertEquals(tr.getNombreEdicion(), dto.getNombreEdicion());
        }
}



