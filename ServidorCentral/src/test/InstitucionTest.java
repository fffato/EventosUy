package test;

import logica.ManejadorInstitucion;
import logica.Institucion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class InstitucionTest {

    private ManejadorInstitucion manejador;

    @BeforeEach
    void setup() {
        manejador = ManejadorInstitucion.getInstance();
        manejador.Obtener().clear();
        manejador.reiniciarContador();
    }

    @Test
    void testCrearInstitucionConManejador() {
        int id = manejador.Crear("FING", "www.fing.edu.uy", "Facultad de Ingenieria");
        Institucion i = manejador.Get(id);

        assertNotNull(i);
        assertEquals(1, i.getId());
        assertEquals("FING", i.getNombre());
        assertEquals("www.fing.edu.uy", i.getWebsite());
        assertEquals("Facultad de Ingenieria", i.getDescripcion());
        assertTrue(i.getAsistentes().isEmpty());
    }

    @Test
    void testAgregarAsistente() {
        int id = manejador.Crear("UDELAR", "www.udelar.edu.uy", "Universidad de la Republica");
        Institucion i = manejador.Get(id);

        i.agregarAsistente("Pepe");
        i.agregarAsistente("Rosa");
        i.agregarAsistente("Rosa"); // no se duplica
        Set<String> asistentes = i.getAsistentes();

        assertEquals(2, asistentes.size());
        assertTrue(asistentes.contains("Rosa"));
        assertTrue(asistentes.contains("Pepe"));
        assertFalse(asistentes.contains("Juan"));
    }
}
