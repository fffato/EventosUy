package test;

import datatypes.DTEdicion;
import datatypes.EstadoEdicion;

import java.util.Set;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.*;

class DTEdicionTest {

    @Test
    void testConstructorYGetters() {
        LocalDateTime ini = LocalDateTime.of(2025, 1, 10, 9, 0);
        LocalDateTime fin = LocalDateTime.of(2025, 1, 12, 18, 0);
        LocalDateTime fechaCreacion = LocalDateTime.now();
        DTEdicion dto = new DTEdicion("Jornadas", "J25", ini, fin, "Montevideo", "Uruguay", "Org A", fechaCreacion, Set.of(1), EstadoEdicion.INGRESADA, "noimage.png");

        assertEquals("Jornadas", dto.getNombre());
        assertEquals("J25", dto.getSigla());
        assertEquals(ini, dto.getInicio());
        assertEquals(fin, dto.getFin());
        assertEquals("Montevideo", dto.getCiudad());
        assertEquals("Uruguay", dto.getPais());
        assertEquals("Org A", dto.getNombreOrganizador());
        assertEquals(fechaCreacion, dto.getFechaCreacion());
        assertEquals(dto.getTiposRegistro(), Set.of(1));
    }
    
    @Test
    void testToString() {
        DTEdicion dto = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0), LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), Set.of(1), EstadoEdicion.INGRESADA, "noimage.png");
        String s = dto.toString();
        assertEquals("Jornadas",s);
        
    }

    @Test
    void testEqualsMismosDatos() {
        DTEdicion a = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0), LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), Set.of(1), EstadoEdicion.INGRESADA, "noimage.png");
        DTEdicion b = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0), LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), Set.of(1), EstadoEdicion.INGRESADA, "noimage.png");

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void testNotEqualsCampoDistinto() {
        DTEdicion a = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0), LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), Set.of(1), EstadoEdicion.INGRESADA, "noimage.png");
        DTEdicion b = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0), LocalDateTime.of(2025, 1, 12, 18, 0), "Buenos Aires", "Argentina", "Org B", LocalDateTime.now(), Set.of(2), EstadoEdicion.INGRESADA, "noimage.png");

        assertNotEquals(a, b);
    }

    @Test
    void testUsoEnHashSet() {
        DTEdicion a = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0), LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), Set.of(1), EstadoEdicion.INGRESADA, "noimage.png");
        DTEdicion b = new DTEdicion("Jornadas", "J25", LocalDateTime.of(2025, 1, 10, 9, 0), LocalDateTime.of(2025, 1, 12, 18, 0), "Montevideo", "Uruguay", "Org A", LocalDateTime.now(), Set.of(1), EstadoEdicion.INGRESADA, "noimage.png");

        HashSet<DTEdicion> set = new HashSet<>();
        set.add(a);
        assertTrue(set.contains(b));
    }
    
    @Test
    void testGetTiposRegistroInicialVacio() {
        DTEdicion dto = new DTEdicion("Jornadas", "J25",LocalDateTime.of(2025, 1, 10, 9, 0),LocalDateTime.of(2025, 1, 12, 18, 0),"Montevideo", "Uruguay", "Org A", LocalDateTime.now(), Set.of(1), EstadoEdicion.INGRESADA, "noimage.png");

        assertEquals(dto.getTiposRegistro(), Set.of(1));
    }

}
