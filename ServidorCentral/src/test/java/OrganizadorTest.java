package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import datatypes.DTOrganizador;
import logica.Organizador;

class OrganizadorTest {

	@Test
	void testConstructorSettersyGetters() {

		Organizador organizadorEjemplo = new Organizador("organizador1", "Organizador1", "organizador@org.com", "contr",
				"Descripcion para testear", "www.organizador1.com", "noimage.png");

		// getters
		assertEquals("organizador1", organizadorEjemplo.getNickname(), "El nickname no coincide");
		assertEquals("Organizador1", organizadorEjemplo.getNombre(), "El nombre no coincide");
		assertEquals("organizador@org.com", organizadorEjemplo.getMail(), "El mail no coincide");
		assertEquals("Descripcion para testear", organizadorEjemplo.getDescripcion(), "La descripcion no coincide");
		assertEquals("www.organizador1.com", organizadorEjemplo.getWebSite(), "El sitio web no coincide");
		assertTrue(organizadorEjemplo.getEdiciones().isEmpty(),
				"La lista de las edidciones deberia estar vacia y no lo esta");

		// setters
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

		// datatype
		DTOrganizador dto = organizadorEjemplo.getDT();
		assertEquals("nuevoOrg", dto.getNickname());
		assertEquals("NuevoNombre", dto.getNombre());
		assertEquals("nuevo@org.com", dto.getMail());
		assertEquals("nueva descripcion", dto.getDescripcion());
		assertEquals("www.nuevoOrg.com", dto.getWebSite());

		// ahora le agrego ediciones
		organizadorEjemplo.agregarEdicion("primera edicion");
		organizadorEjemplo.agregarEdicion("segunda edicion");

		List<String> ediciones = organizadorEjemplo.getEdiciones();
		assertEquals(2, ediciones.size(), "El tamaño de la lista de las ediciones esta mal.");
		assertTrue(ediciones.contains("primera edicion"), "falta primera edicion");
		assertTrue(ediciones.contains("segunda edicion"), "falta segunda edicion");

		// ahora le agrego directamente una lista de ediciones
		List<String> agregarListaEdiciones = new ArrayList<>();
		agregarListaEdiciones.add("ed 1");
		agregarListaEdiciones.add("ed 2");
		organizadorEjemplo.setEdiciones(agregarListaEdiciones);
		List<String> ediciones2 = organizadorEjemplo.getEdiciones();

		assertEquals(2, ediciones.size(), "El tamaño de la lista esta mal");
		assertEquals("ed 1", ediciones2.get(0), "en el 0 no se encuentra ed 1");
		assertEquals("ed 2", ediciones2.get(1), "en el 1 no se encuentra ed 2");

	}

    @Test
    void testFuncionesDeSeguirYDejarDeSeguir() {
        Organizador o = new Organizador("nick", "nombre", "mail@org.com", "pass", "desc", "web", "img.png");

        // seguir()
        assertTrue(o.seguir("juan"));
        assertFalse(o.seguir("juan")); // no puede seguirlo dos veces
        assertFalse(o.seguir(null));
        assertFalse(o.seguir(""));

        // estaSiguiendo()
        assertTrue(o.estaSiguiendo("juan"));
        assertFalse(o.estaSiguiendo("otro"));

        // cantidadSeguidos()
        assertEquals(1, o.cantidadSeguidos());

        // listarSeguidosNicknames()
        List<String> seguidos = o.listarSeguidosNicknames();
        assertEquals(1, seguidos.size());
        assertTrue(seguidos.contains("juan"));

        // dejarDeSeguir()
        assertTrue(o.dejarDeSeguir("juan"));
        assertFalse(o.dejarDeSeguir("juan"));
        assertFalse(o.dejarDeSeguir(null));
        assertFalse(o.dejarDeSeguir(""));

        assertEquals(0, o.cantidadSeguidos());
    }

    @Test
    void testFuncionesDeSeguidores() {
        Organizador o = new Organizador("nick2", "nombre2", "mail2@org.com", "pass2", "desc2", "web2", "img2.png");

        // agregarSeguidor()
        assertTrue(o.agregarSeguidor("maria"));
        assertFalse(o.agregarSeguidor("maria")); // duplicado
        assertFalse(o.agregarSeguidor(null));
        assertFalse(o.agregarSeguidor(""));

        // esSeguidoPor()
        assertTrue(o.esSeguidoPor("maria"));
        assertFalse(o.esSeguidoPor("otro"));

        // cantidadSeguidores()
        assertEquals(1, o.cantidadSeguidores());

        // listarSeguidoresNicknames()
        List<String> seguidores = o.listarSeguidoresNicknames();
        assertEquals(1, seguidores.size());
        assertTrue(seguidores.contains("maria"));

        // quitarSeguidor()
        assertTrue(o.quitarSeguidor("maria"));
        assertFalse(o.quitarSeguidor("maria"));
        assertFalse(o.quitarSeguidor(null));
        assertFalse(o.quitarSeguidor(""));

        assertEquals(0, o.cantidadSeguidores());
    }

    @Test
    void testSetSeguidosYSetSeguidoresManualmente() {
        Organizador o = new Organizador("nick3", "nombre3", "mail3@org.com", "pass3", "desc3", "web3", "img3.png");

        Set<String> seguidos = new HashSet<>(Arrays.asList("uno", "dos"));
        Set<String> seguidores = new HashSet<>(Collections.singletonList("tres"));

        o.setSeguidos(seguidos);
        o.setSeguidores(seguidores);

        assertEquals(2, o.cantidadSeguidos());
        assertEquals(1, o.cantidadSeguidores());
        assertTrue(o.estaSiguiendo("uno"));
        assertTrue(o.esSeguidoPor("tres"));

        // Validar que getDT refleje estos cambios
        DTOrganizador dto = o.getDT();
        assertTrue(dto.listarSeguidosNicknames().contains("uno"));
        assertTrue(dto.listarSeguidoresNicknames().contains("tres"));
    }


}
