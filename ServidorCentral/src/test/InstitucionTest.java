package test;
import logica.Institucion;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class InstitucionTest {

	@Test
    void testCrearInstitucion() {
        Institucion i = new Institucion("FING", "www.fing.edu.uy", "Facultad de Ingenieria");
        assertEquals("FING", i.getNombre());
        assertEquals("www.fing.edu.uy", i.getWebsite());
        assertEquals("Facultad de Ingenieria", i.getDescripcion());
        assertTrue(i.getAsistentes().isEmpty());
    }

    @Test
    void testAgregarAsistente() {
        Institucion i = new Institucion("UDELAR", "www.udelar.edu.uy", "Universidad de la Republica");

        i.agregarAsistente("Pepe");
        i.agregarAsistente("Rosa");
        i.agregarAsistente("Rosa"); //no tendria que agregarse
        Set<String> asistentes = i.getAsistentes();

        assertEquals(2, asistentes.size());
        assertTrue(asistentes.contains("Rosa"));
        assertTrue(asistentes.contains("Pepe"));
        assertFalse(asistentes.contains("Juan"));
    }
}
