package test;

import datatypes.DTTipoRegistro;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.*;

class DTTipoRegistroTest {

    @Test
    void testConstructorYGetters() {
        DTTipoRegistro dto = new DTTipoRegistro(42, "General", "Acceso a charlas", new BigDecimal("1000.00"), 200, "Jornadas 2025");
        assertEquals(42, dto.getId());
        assertEquals("General", dto.getNombre());
        assertEquals("Acceso a charlas", dto.getDescripcion());
        assertEquals(new BigDecimal("1000.00"), dto.getCosto());
        assertEquals(200, dto.getCupo());
        assertEquals("Jornadas 2025", dto.getNombreEdicion());
    }

    @Test
    void testToString() {
        DTTipoRegistro dto = new DTTipoRegistro(
                7, "Estudiante", "Desc", new BigDecimal("500.50"), 120, "Jornadas 2025");

        String s = dto.toString();

        assertTrue(s.contains("#7"));
        assertTrue(s.contains("Estudiante"));
        assertTrue(s.contains("Desc"));
        assertTrue(s.contains("500.50"));
        assertTrue(s.contains("120"));
        assertTrue(s.contains("Jornadas 2025"));
    }
    
    @Test
    void testEqualsMismoId() {
        DTTipoRegistro a = new DTTipoRegistro(10, "A", "DescA", new BigDecimal("1.00"), 10, "EdA");
        DTTipoRegistro b = new DTTipoRegistro(10, "B", "DescB", new BigDecimal("2.00"), 20, "EdB");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void testNotEqualsIdsDistintos() {
        DTTipoRegistro a = new DTTipoRegistro(11, "A", "DescA", new BigDecimal("1.00"), 10, "EdA");
        DTTipoRegistro b = new DTTipoRegistro(12, "A", "DescA", new BigDecimal("1.00"), 10, "EdA");
        assertNotEquals(a, b);
    }

    @Test
    void testUsoEnHashSet() {
        DTTipoRegistro a = new DTTipoRegistro(99, "X", "Dx", new BigDecimal("3.33"), 30, "EdX");
        DTTipoRegistro b = new DTTipoRegistro(99, "Y", "Dy", new BigDecimal("4.44"), 40, "EdY");
        HashSet<DTTipoRegistro> set = new HashSet<>();
        set.add(a);
        assertTrue(set.contains(b));
    }
}

