package test;

import logica.ManejadorInstitucion;
import logica.Institucion;
import datatypes.DTInstitucion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class InstitucionYManejadorTest {

    private ManejadorInstitucion manejador;

    @BeforeEach
    void setup() {
        manejador = ManejadorInstitucion.getInstance();
        manejador.Obtener().clear(); // limpia instituciones
        manejador.reiniciarContador(); // resetea los ids	
    }

    @Test
    void testCrearYObtenerInstitucion() {
        int id = manejador.Crear("FING", "www.fing.edu.uy", "Facultad de Ingenieria", "noimage.png");
        assertTrue(manejador.Existe(id));

        DTInstitucion dto = manejador.Get(id);
        assertNotNull(dto);
        assertEquals(id, dto.getId());
        assertEquals("FING", dto.getNombre());
        assertEquals("www.fing.edu.uy", dto.getWebsite());
        assertEquals("Facultad de Ingenieria", dto.getDescripcion());
        assertTrue(dto.getAsistentes().isEmpty());
    }

    @Test
    void testBorrarInstitucion() {
        int id = manejador.Crear("UDELAR", "www.udelar.edu.uy", "Universidad", "noimage.png");
        assertTrue(manejador.Existe(id));

        manejador.Borrar(id);
        assertFalse(manejador.Existe(id));
        assertNull(manejador.Get(id)); // ahora tiene que devolver null
    }

    @Test
    void testSettersYGettersInstitucion() {
        Institucion inst = new Institucion(10, "Nombre", "url", "desc", "noimage.png");

        inst.setId(20);
        inst.setNombre("NuevoNombre");
        inst.setWebsite("www.nuevo.com");
        inst.setDescripcion("NuevaDesc");

        assertEquals(20, inst.getId());
        assertEquals("NuevoNombre", inst.getNombre());
        assertEquals("www.nuevo.com", inst.getWebsite());
        assertEquals("NuevaDesc", inst.getDescripcion());
    }

    @Test
    void testAgregarYSetAsistentes() {
        Institucion inst = new Institucion(3, "Org", "web", "desc", "noimage.png");

        inst.agregarAsistente("Pepe");
        inst.agregarAsistente("Rosa");
        inst.agregarAsistente("Rosa"); // no se duplica
        assertEquals(2, inst.getAsistentes().size());

        Set<String> nuevos = new HashSet<>();
        nuevos.add("A1");
        inst.setAsistentes(nuevos);

        assertEquals(1, inst.getAsistentes().size());
        assertTrue(inst.getAsistentes().contains("A1"));
    }

    @Test
    void testGetDt() {
        Institucion inst = new Institucion(5, "Test", "url", "desc", "noimage.png");
        inst.agregarAsistente("Ana");

        DTInstitucion dto = inst.getDt();

        assertEquals(5, dto.getId());
        assertEquals("Test", dto.getNombre());
        assertEquals("url", dto.getWebsite());
        assertEquals("desc", dto.getDescripcion());
        assertTrue(dto.getAsistentes().contains("Ana"));
    }

    @Test
    void testGetInexistente() {
        assertNull(manejador.Get(999)); // no existe
        assertFalse(manejador.Existe(999));
    }
}
