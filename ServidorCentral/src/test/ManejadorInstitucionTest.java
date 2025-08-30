package test;

import logica.ManejadorInstitucion;
import logica.Institucion;
import datatypes.DTInstitucion;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

public class ManejadorInstitucionTest {	

    private ManejadorInstitucion manejador;

    @BeforeEach
    void setup() {
        manejador = ManejadorInstitucion.getInstance();
        manejador.Obtener().clear();
        manejador.reiniciarContador();
    }

    @Test
    void testCrearAsignaIdCorrectamente() {
        int id1 = manejador.Crear("FING", "www.fing.edu.uy", "Facultad de Ingenieria");
        int id2 = manejador.Crear("UCU", "www.ucu.edu.uy", "Universidad Catolica");
        assertEquals(1, id1);
        assertEquals(2, id2);
        assertTrue(manejador.Existe(id1));
        assertTrue(manejador.Existe(id2));
    }

    @Test
    void testSingleton() {
        ManejadorInstitucion m1 = ManejadorInstitucion.getInstance();
        ManejadorInstitucion m2 = ManejadorInstitucion.getInstance();
        assertSame(m1, m2);
    }

    @Test
    void testGetInstitucionDevuelveDT() {
        int id = manejador.Crear("UDELAR", "www.udelar.edu.uy", "Universidad de la Republica");
        DTInstitucion dto = manejador.Get(id);
        assertNotNull(dto);
        assertEquals("UDELAR", dto.getNombre());
        assertEquals("www.udelar.edu.uy", dto.getWebsite());
        assertEquals("Universidad de la Republica", dto.getDescripcion());
        assertEquals(id, dto.getId());
    }

    @Test
    void testBorrarInstitucion() {
        int id = manejador.Crear("ANTEL", "www.antel.com.uy", "Internet");
        assertTrue(manejador.Existe(id));
        manejador.Borrar(id);
        assertFalse(manejador.Existe(id));
        assertNull(manejador.Get(id));
    }

    @Test
    void testObtenerTodasLasInstituciones() {
        manejador.Crear("MOVISTAR", "www.movistar.com", "movistar");
        manejador.Crear("CLARO", "www.claro.com", "claro");
        assertEquals(2, manejador.Obtener().size());
    }

    @Test
    void testReiniciarContador() {
        manejador.Crear("ORT", "www.ort.edu.uy", "Universidad ORT");
        manejador.Crear("UCU", "www.ucu.edu.uy", "Universidad Catolica");
        manejador.reiniciarContador();
        manejador.Obtener().clear();
        int id = manejador.Crear("UDELAR", "www.udelar.edu.uy", "Universidad de la Republica");
        DTInstitucion dto = manejador.Get(id);
        assertEquals(1, dto.getId());
        assertEquals("UDELAR", dto.getNombre());
    }

    @Test
    void testExisteDevuelveFalse() {
        assertFalse(manejador.Existe(999));
    }

    @Test
    void testInstitucionSettersYAsistentes() {
        Institucion i = new Institucion(10, "TEMP", "www.temp.com", "Temporal");
        i.setId(20);
        i.setNombre("NUEVO");
        i.setWebsite("www.nuevo.com");
        i.setDescripcion("Desc");
        assertEquals(20, i.getId());
        assertEquals("NUEVO", i.getNombre());
        assertEquals("www.nuevo.com", i.getWebsite());
        assertEquals("Desc", i.getDescripcion());
        i.agregarAsistente("user1");
        Set<String> asistentes = new HashSet<>();
        asistentes.add("user2");
        i.setAsistentes(asistentes);
        assertTrue(i.getAsistentes().contains("user2"));
        assertFalse(i.getAsistentes().contains("user1"));
    }

    @Test
    void testCrearInstitucion() {
        int id = manejador.Crear("ORT", "www.ort.edu.uy", "Universidad ORT Uruguay");
        assertEquals(1, manejador.Obtener().size());
        DTInstitucion dto = manejador.Get(id);
        assertNotNull(dto);
        assertEquals("ORT", dto.getNombre());
        assertEquals("www.ort.edu.uy", dto.getWebsite());
        assertEquals("Universidad ORT Uruguay", dto.getDescripcion());
    }
    @Test
    void testGetIdPorNombre() {
        int idCreado = manejador.Crear("UDELAR", "www.udelar.edu.uy", "Universidad de la República");
        int idObtenido = manejador.getId("UDELAR");
        assertEquals(idCreado, idObtenido);
    }
    @Test
    void testGetIdNombreInexistenteLanzaExcepcion() {
        assertThrows(NullPointerException.class, () -> manejador.getId("NO_EXISTE"));
    }


}
