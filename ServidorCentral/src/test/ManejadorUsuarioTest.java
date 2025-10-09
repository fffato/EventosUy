package test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTUsuario;
import logica.Asistente;
import logica.ManejadorUsuario;
import logica.Organizador;
import logica.Usuario;
import datatypes.DTAsistente;
import datatypes.DTOrganizador;

public class ManejadorUsuarioTest {

    private ManejadorUsuario manejador;

    @BeforeEach
    public void setUp() {
        manejador = ManejadorUsuario.getInstance();
        manejador.reset(); 
    }

    @Test
    public void testCrearYObtenerAsistente() {
        manejador.crearAsistente("asist1", "Ana", "ana@mail.com","contr", "Perez", LocalDate.of(1990, 5, 15), 1, "noimage.png");

        assertTrue(manejador.existe("asist1"));
        assertTrue(manejador.existeMail("ana@mail.com"));

        DTUsuario dt = manejador.getUsuario("asist1");
        assertTrue(dt instanceof DTAsistente); // casteamos a DTAsistente
        DTAsistente dta = (DTAsistente) dt;

        assertEquals("Ana", dta.getNombre());
        assertEquals("Perez", dta.getApellido());
        assertEquals(LocalDate.of(1990, 5, 15), dta.getFechaNac());
    }

    @Test
    public void testCrearYObtenerOrganizador() {
        manejador.crearOrganizador("org1", "Juan", "juan@mail.com","contr", "Desc", "www.web.com", "noimage.png");

        assertTrue(manejador.existe("org1"));
        assertTrue(manejador.existeMail("juan@mail.com"));

        DTUsuario dt = manejador.getUsuario("org1");
        assertTrue(dt instanceof DTOrganizador); // casteamos a DTOrganizador (para ver si es org o asistente)
        DTOrganizador dto = (DTOrganizador) dt;

        assertEquals("Juan", dto.getNombre());
        assertEquals("Desc", dto.getDescripcion());
        assertEquals("www.web.com", dto.getWebSite());
    }

    @Test
    public void testModificarDatosAsistente() {
        manejador.crearAsistente("asist1", "Ana", "ana@mail.com","contr", "Perez", LocalDate.of(1990, 5, 15), 1, "noimage.png");

        manejador.modificarDatosAsistente("asist1", "AnaMod","contr", "PerezMod", LocalDate.of(1991, 6, 20),"");

        DTUsuario dt = manejador.getUsuario("asist1");
        assertTrue(dt instanceof DTAsistente);
        DTAsistente dta = (DTAsistente) dt;

        assertEquals("AnaMod", dta.getNombre());
        assertEquals("PerezMod", dta.getApellido());
        assertEquals(LocalDate.of(1991, 6, 20), dta.getFechaNac());
    }

    @Test
    public void testModificarDatosOrganizador() {
        manejador.crearOrganizador("org1", "Juan", "juan@mail.com", "contr", "Desc", "www.web.com", "noimage.png");

        manejador.modificarDatosOrganizador("org1", "JuanMod", "contr", "DescMod", "www.mod.com","");

        DTUsuario dt = manejador.getUsuario("org1");
        assertTrue(dt instanceof DTOrganizador);
        DTOrganizador dto = (DTOrganizador) dt;

        assertEquals("JuanMod", dto.getNombre());
        assertEquals("DescMod", dto.getDescripcion());
        assertEquals("www.mod.com", dto.getWebSite());
    }

    @Test
    public void testBorrarUsuario() {
        manejador.crearAsistente("asist1", "Ana", "ana@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15), 1, "noimage.png");

        manejador.borrarUsuario("asist1");

        assertFalse(manejador.existe("asist1"));
        assertFalse(manejador.existeMail("ana@mail.com"));
    }

    @Test
    public void testGetUsuarios() {
        manejador.crearAsistente("asist1", "Ana", "ana@mail.com", "contr","Perez", LocalDate.of(1990, 5, 15), 1, "noimage.png");
        manejador.crearOrganizador("org1", "Juan", "juan@mail.com","contr", "Desc", "www.web.com", "noimage.png");

        Map<String, DTUsuario> usuarios = manejador.getUsuarios();

        assertEquals(2, usuarios.size());
        assertTrue(usuarios.containsKey("asist1"));
        assertTrue(usuarios.containsKey("org1"));
    }
    @Test
    public void testSetUsuarios() {
        Asistente asistente = new Asistente("asist1", "Ana", "ana@mail.com","contr", "Perez", LocalDate.of(1990, 5, 15), 1, "noimage.png");
        Organizador organizador = new Organizador("org1", "Juan", "juan@mail.com","contr", "Desc", "www.web.com", "noimage.png");

    
        Map<String, Usuario> mapaUsuarios = new HashMap<>();
        mapaUsuarios.put(asistente.getNickname(), asistente);
        mapaUsuarios.put(organizador.getNickname(), organizador);

        manejador.setUsuarios(mapaUsuarios);

  
        DTUsuario dtAsist = manejador.getUsuario("asist1");
        assertTrue(dtAsist instanceof DTAsistente);
        DTAsistente dta = (DTAsistente) dtAsist;
        assertEquals("Ana", dta.getNombre());
        assertEquals("Perez", dta.getApellido());
        assertEquals(LocalDate.of(1990, 5, 15), dta.getFechaNac());

        DTUsuario dtOrg = manejador.getUsuario("org1");
        assertTrue(dtOrg instanceof DTOrganizador);
        DTOrganizador dto = (DTOrganizador) dtOrg;
        assertEquals("Juan", dto.getNombre());
        assertEquals("Desc", dto.getDescripcion());
        assertEquals("www.web.com", dto.getWebSite());
    }

    @Test
    public void testSetUsuario() {
    
        Asistente asistente = new Asistente("asist2", "Luis", "luis@mail.com", "contr", "Gomez", LocalDate.of(1985, 3, 10), 2, "noimage.png");

 
        manejador.setUsuario(asistente);

       
        DTUsuario dtAsist = manejador.getUsuario("asist2");
        assertTrue(dtAsist instanceof DTAsistente);
        DTAsistente dta = (DTAsistente) dtAsist;
        assertEquals("Luis", dta.getNombre());
        assertEquals("Gomez", dta.getApellido());
        assertEquals(LocalDate.of(1985, 3, 10), dta.getFechaNac());
    }
    @Test
    public void testListarSoloNombres() {
        manejador.crearAsistente("asist1", "Ana", "ana@mail.com","contr", "Perez", LocalDate.of(1990, 5, 15), 1, "noimage.png");
        manejador.crearOrganizador("org1", "Juan", "juan@mail.com","contr", "Desc", "www.web.com", "noimage.png");

        List<String> nombres = manejador.getIdUsuarios();

        assertEquals(2, nombres.size());
        assertTrue(nombres.contains("asist1"));
        assertTrue(nombres.contains("org1"));
    }
    
    @Test
    public void testAgregarEdicionAOrganizador() {
    	manejador.crearOrganizador("org1", "Juan", "j@gmail.com","contr", "Descripcion", "www.j.com", "noimage.png");
    	manejador.agregarEdicionAOrganizador("org1", "Edicion1");
    	Organizador org = manejador.getOrganizador("org1");
    	assertTrue(org.getEdiciones().contains("Edicion1"));
    	
    }
    @Test
    public void testAgregarEdicionAOrganizadorInexistente() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            manejador.agregarEdicionAOrganizador("noExiste", "EdicionX");
        });
        assertTrue(ex.getMessage().contains("no es un organizador o no existe"));
    }

    @Test
    public void testGetOrganizadorExistente() {
        manejador.crearOrganizador("org1", "Juan", "juan@mail.com","contr", "Desc", "www.web.com", "noimage.png");

        Organizador org = manejador.getOrganizador("org1");
        assertNotNull(org);
        assertEquals("org1", org.getNickname());
        assertEquals("Juan", org.getNombre());
    }

    @Test
    public void testGetOrganizadorInexistente() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            manejador.getOrganizador("noExiste");
        });
        assertTrue(ex.getMessage().contains("no existe"));
    }
}