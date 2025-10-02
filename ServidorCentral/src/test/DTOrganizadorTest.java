package test;

import datatypes.DTOrganizador;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class DTOrganizadorTest {

    @Test
    void verificarConstructorYGetters() {
    	//creo una lista de ediciones
    	List<String> Ediciones= new ArrayList<>();
    	Ediciones.add("primera edicion");
    	Ediciones.add("segunda edicion");
    	
        DTOrganizador organizadorDTO = new DTOrganizador("organizador1","Organizador1","mail@organizador.com","123","Organizador de eventos de prueba","www.organizador.com",Ediciones);

  
        assertEquals("organizador1", organizadorDTO.getNickname(), "El nickname del organizador esta mal.");
        assertEquals("Organizador1", organizadorDTO.getNombre(), "El nombre del organizador esta mal.");
        assertEquals("mail@organizador.com", organizadorDTO.getMail(), "El mail del organizador esta mal.");
        assertEquals("123", organizadorDTO.getContrasena(), "La contrasena del organizador esta mal.");

        assertEquals("Organizador de eventos de prueba", organizadorDTO.getDescripcion(), "La descripcion esta mal.");
        assertEquals("www.organizador.com", organizadorDTO.getWebSite(), "El sitio web esta mal.");
        
        
        List<String> ediciones= organizadorDTO.getEdiciones();
        assertEquals(2,ediciones.size(), "El tamaño de la List esta mal");
        assertTrue(ediciones.contains("primera edicion"), "Falta la primera edicion");
        assertTrue(ediciones.contains("segunda edicion"), "Falta la segunda edicion");
    }
}