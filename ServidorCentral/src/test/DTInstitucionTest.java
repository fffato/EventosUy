package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import datatypes.DTInstitucion;
import java.util.Set;
import java.util.HashSet;

public class DTInstitucionTest {

    @Test
    public void testConstructorYGetters() {
        Set<String> asistentes = new HashSet<>();
        asistentes.add("asistente1");
        asistentes.add("asistente2");

        DTInstitucion institucion = new DTInstitucion(
                1,
                "Instituto Test",
                "www.instituto.com",
                "Descripción de prueba",
                asistentes, "noimage.png"
        );

        assertEquals(1, institucion.getId());
        assertEquals("Instituto Test", institucion.getNombre());
        assertEquals("www.instituto.com", institucion.getWebsite());
        assertEquals("Descripción de prueba", institucion.getDescripcion());
        assertTrue(institucion.getAsistentes().contains("asistente1"));
        assertTrue(institucion.getAsistentes().contains("asistente2"));
        assertEquals(2, institucion.getAsistentes().size());
    }

    @Test
    public void testAsistentesVacio() {
        DTInstitucion institucion = new DTInstitucion(
                2,
                "Instituto Vacío",
                "www.vacio.com",
                "Sin asistentes",
                Set.of(), "noimage.png"
        );

        assertEquals(0, institucion.getAsistentes().size());
    }
}
