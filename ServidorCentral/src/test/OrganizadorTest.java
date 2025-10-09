package test;

import logica.Organizador;
import datatypes.DTOrganizador;
import datatypes.DTUsuario;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class OrganizadorTest {

    @Test
    void TestConstructorSettersyGetters() {
        
    	Organizador organizadorEjemplo = new Organizador("organizador1","Organizador1","organizador@org.com","contr","Descripcion para testear","www.organizador1.com", "noimage.png");
    	
    	//getters
        assertEquals("organizador1", organizadorEjemplo.getNickname(), "El nickname no coincide");
        assertEquals("Organizador1", organizadorEjemplo.getNombre(), "El nombre no coincide");
        assertEquals("organizador@org.com", organizadorEjemplo.getMail(), "El mail no coincide");
        assertEquals("Descripcion para testear", organizadorEjemplo.getDescripcion(), "La descripcion no coincide");
        assertEquals("www.organizador1.com", organizadorEjemplo.getWebSite(), "El sitio web no coincide");
        assertTrue(organizadorEjemplo.getEdiciones().isEmpty(), "La lista de las edidciones deberia estar vacia y no lo esta");
        
        //setters
        organizadorEjemplo.setNombre("NuevoNombre");
        organizadorEjemplo.setNickname("nuevoOrg");
        organizadorEjemplo.setMail("nuevo@org.com");
        organizadorEjemplo.setDescripcion("nueva descripcion");
        organizadorEjemplo.setWebSite("www.nuevoOrg.com");

        assertEquals("nuevoOrg", organizadorEjemplo.getNickname());
        assertEquals("NuevoNombre", organizadorEjemplo.getNombre());
        assertEquals("nuevo@org.com", organizadorEjemplo.getMail());
        assertEquals("nueva descripcion", organizadorEjemplo.getDescripcion());
        assertEquals("www.nuevoOrg.com", organizadorEjemplo.getWebSite());
        
        //datatype
        DTOrganizador dto = organizadorEjemplo.getDT();
        assertEquals("nuevoOrg", dto.getNickname());
        assertEquals("NuevoNombre", dto.getNombre());
        assertEquals("nuevo@org.com", dto.getMail());
        assertEquals("nueva descripcion", dto.getDescripcion());
        assertEquals("www.nuevoOrg.com", dto.getWebSite());
        
        //ahora le agrego ediciones 
        organizadorEjemplo.agregarEdicion("primera edicion");
        organizadorEjemplo.agregarEdicion("segunda edicion");
        
        List<String> ediciones= organizadorEjemplo.getEdiciones();
        assertEquals(2, ediciones.size(), "El tamaño de la lista de las ediciones esta mal.");
        assertTrue(ediciones.contains("primera edicion"), "falta primera edicion");
        assertTrue(ediciones.contains("segunda edicion"), "falta segunda edicion");
        
        //ahora le agrego directamente una lista de ediciones
        List<String> agregarListaEdiciones= new ArrayList<>();
        agregarListaEdiciones.add("ed 1");
        agregarListaEdiciones.add("ed 2");
        organizadorEjemplo.setEdiciones(agregarListaEdiciones);
        List<String > ediciones2= organizadorEjemplo.getEdiciones();
        
        assertEquals(2, ediciones.size(), "El tamaño de la lista esta mal");
        assertEquals("ed 1", ediciones2.get(0), "en el 0 no se encuentra ed 1");
        assertEquals("ed 2", ediciones2.get(1), "en el 1 no se encuentra ed 2");
        
    }

}
