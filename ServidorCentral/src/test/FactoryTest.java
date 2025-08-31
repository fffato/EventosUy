package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import logica.ControladorEvento;
import logica.ControladorPatrocinioInstitucion;
import logica.ControladorUsuario;
import logica.Factory;

class FactoryTest {

	@Test
	void testInstanciaUnica() {
		Factory f1 = Factory.getInstance();
		Factory f2 = Factory.getInstance();
		
		assertNotNull(f1);
		assertNotNull(f2);
		assertEquals(f1,f2);

	}

	@Test
    public void testGetControladorUsuario() {
        Factory f = Factory.getInstance();
        ControladorUsuario cu = f.getControladorUsuario();

        assertNotNull(cu, "ControladorUsuario should not be null");
        // Opcional: verificar la clase exacta
        assertEquals("ControladorUsuarioImpl", cu.getClass().getSimpleName());
    }
	
	@Test
    public void testGetControladorEvento() {
        Factory f = Factory.getInstance();
        ControladorEvento ce = f.getControladorEventoImpl();

        assertNotNull(ce, "ControladorEvento should not be null");
        assertEquals("ControladorEventoImpl", ce.getClass().getSimpleName());
    }
	
	@Test
    public void testGetControladorPatrocinioInstitucion() {
        Factory f = Factory.getInstance();
        ControladorPatrocinioInstitucion cp = f.getControladorPatrocinioInstitucion();

        assertNotNull(cp, "ControladorPatrocinioInstitucion should not be null");
        assertEquals("ControladorPatrocinioInstitucionImpl", cp.getClass().getSimpleName());
    }
	
}
