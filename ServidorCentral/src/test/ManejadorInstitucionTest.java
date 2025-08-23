package test;

import logica.ManejadorInstitucion;
import logica.Institucion;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ManejadorInstitucionTest {

    private ManejadorInstitucion manejador;

    @BeforeEach
    void setup() {
        manejador = ManejadorInstitucion.getInstance();
        manejador.Obtener().clear();
        manejador.reiniciarContador();
    }

    @Test
    void testAgregarAsignaIdCorrectamente() {
        Institucion i1 = new Institucion("FING", "www.fing.edu.uy", "Facultad de Ingenieria");
        Institucion i2 = new Institucion("UCU", "www.ucu.edu.uy", "Universidad Catolica");

        manejador.Agregar(i1);
        manejador.Agregar(i2);

        assertEquals(1, i1.getId());
        assertEquals(2, i2.getId());

        
        assertTrue(manejador.Existe(1));
        assertTrue(manejador.Existe(2));
    }
    
    @Test
    void testSingleton() {
    	ManejadorInstitucion m1 = ManejadorInstitucion.getInstance();
    	ManejadorInstitucion m2 = ManejadorInstitucion.getInstance();
    	assertSame(m1,m2);
    }
    
    @Test
    void testGetInstitucion() {
        Institucion i = new Institucion("UDELAR", "www.udelar.edu.uy", "Universidad de la Republica");

        manejador.Agregar(i);
        Institucion resultado = manejador.Get(i.getId());

        assertNotNull(resultado);
        assertEquals("UDELAR", resultado.getNombre());
    }

    @Test
    void testBorrarInstitucion() {
        Institucion i = new Institucion("ANTEL", "www.antel.com.uy", "Internet");

        manejador.Agregar(i);
        int id = i.getId();

        manejador.Borrar(id);

        assertFalse(manejador.Existe(id));
        assertNull(manejador.Get(id));
    }

    @Test
    void testObtenerTodasLasInstituciones() {
        manejador.Agregar(new Institucion("MOVISTAR", "www.movistar.com", "movistar"));
        manejador.Agregar(new Institucion("CLARO", "www.claro.com", "claro"));

        assertEquals(2, manejador.Obtener().size());
    }
}
