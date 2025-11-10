package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTAsistente;
import datatypes.DTOrganizador;
import datatypes.DTUsuario;
import logica.Asistente;
import logica.ManejadorUsuario;
import logica.Organizador;
import logica.Usuario;

public class ManejadorUsuarioTest {

	private ManejadorUsuario manejador;

	@BeforeEach
	public void setUp() {
		manejador = ManejadorUsuario.getInstance();
		manejador.reset();
	}

	@Test
	public void testCrearYObtenerAsistente() {
		manejador.crearAsistente("asist1", "Ana", "ana@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15), 1,
				"noimage.png");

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
		manejador.crearOrganizador("org1", "Juan", "juan@mail.com", "contr", "Desc", "www.web.com", "noimage.png");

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
		manejador.crearAsistente("asist1", "Ana", "ana@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15), 1,
				"noimage.png");

		manejador.modificarDatosAsistente("asist1", "AnaMod", "contr", "PerezMod", LocalDate.of(1991, 6, 20), "");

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

		manejador.modificarDatosOrganizador("org1", "JuanMod", "contr", "DescMod", "www.mod.com", "");

		DTUsuario dt = manejador.getUsuario("org1");
		assertTrue(dt instanceof DTOrganizador);
		DTOrganizador dto = (DTOrganizador) dt;

		assertEquals("JuanMod", dto.getNombre());
		assertEquals("DescMod", dto.getDescripcion());
		assertEquals("www.mod.com", dto.getWebSite());
	}

	@Test
	public void testBorrarUsuario() {
		manejador.crearAsistente("asist1", "Ana", "ana@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15), 1,
				"noimage.png");

		manejador.borrarUsuario("asist1");

		assertFalse(manejador.existe("asist1"));
		assertFalse(manejador.existeMail("ana@mail.com"));
	}

	@Test
	public void testGetUsuarios() {
		manejador.crearAsistente("asist1", "Ana", "ana@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15), 1,
				"noimage.png");
		manejador.crearOrganizador("org1", "Juan", "juan@mail.com", "contr", "Desc", "www.web.com", "noimage.png");

		Map<String, DTUsuario> usuarios = manejador.getUsuarios();

		assertEquals(2, usuarios.size());
		assertTrue(usuarios.containsKey("asist1"));
		assertTrue(usuarios.containsKey("org1"));
	}

	@Test
	public void testSetUsuarios() {
		Asistente asistente = new Asistente("asist1", "Ana", "ana@mail.com", "contr", "Perez",
				LocalDate.of(1990, 5, 15), 1, "noimage.png");
		Organizador organizador = new Organizador("org1", "Juan", "juan@mail.com", "contr", "Desc", "www.web.com",
				"noimage.png");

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

		Asistente asistente = new Asistente("asist2", "Luis", "luis@mail.com", "contr", "Gomez",
				LocalDate.of(1985, 3, 10), 2, "noimage.png");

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
		manejador.crearAsistente("asist1", "Ana", "ana@mail.com", "contr", "Perez", LocalDate.of(1990, 5, 15), 1,
				"noimage.png");
		manejador.crearOrganizador("org1", "Juan", "juan@mail.com", "contr", "Desc", "www.web.com", "noimage.png");

		List<String> nombres = manejador.getIdUsuarios();

		assertEquals(2, nombres.size());
		assertTrue(nombres.contains("asist1"));
		assertTrue(nombres.contains("org1"));
	}

	@Test
	public void testAgregarEdicionAOrganizador() {
		manejador.crearOrganizador("org1", "Juan", "j@gmail.com", "contr", "Descripcion", "www.j.com", "noimage.png");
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
		manejador.crearOrganizador("org1", "Juan", "juan@mail.com", "contr", "Desc", "www.web.com", "noimage.png");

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
	@Test
	public void testSeguirYListar() {
		manejador.crearAsistente("asist1", "Ana", "ana@mail.com", "contr", "Perez",
				LocalDate.of(1990, 5, 15), 1, "noimage.png");
		manejador.crearOrganizador("org1", "Juan", "juan@mail.com", "contr",
				"Desc", "www.web.com", "noimage.png");

		manejador.seguir("asist1", "org1");

		assertTrue(manejador.getSeguidosNicknames("asist1").contains("org1"));
		assertTrue(manejador.getSeguidoresNicknames("org1").contains("asist1"));
	}

	@Test
	public void testSeguirAsistenteASistente() {
		manejador.crearAsistente("a1", "Ana", "a1@mail.com", "contr", "Perez",
				LocalDate.of(1990, 1, 1), 1, "img");
		manejador.crearAsistente("a2", "Luis", "a2@mail.com", "contr", "Gomez",
				LocalDate.of(1992, 2, 2), 2, "img");

		manejador.seguir("a1", "a2");

		assertTrue(manejador.getSeguidosNicknames("a1").contains("a2"));
		assertTrue(manejador.getSeguidoresNicknames("a2").contains("a1"));
	}

	@Test
	public void testDejarDeSeguir() {
		manejador.crearAsistente("asist1", "Ana", "ana@mail.com", "contr", "Perez",
				LocalDate.of(1990, 5, 15), 1, "noimage.png");
		manejador.crearOrganizador("org1", "Juan", "juan@mail.com", "contr",
				"Desc", "www.web.com", "noimage.png");

		manejador.seguir("asist1", "org1");
		manejador.dejarDeSeguir("asist1", "org1");

		assertFalse(manejador.getSeguidosNicknames("asist1").contains("org1"));
		assertFalse(manejador.getSeguidoresNicknames("org1").contains("asist1"));
	}

	@Test
	public void testSeguirConArgumentosInvalidos() {
		manejador.crearAsistente("a1", "Ana", "a1@mail.com", "contr", "Perez",
				LocalDate.of(1990, 1, 1), 1, "img");

		// null nicknames
		assertThrows(IllegalArgumentException.class, () -> manejador.seguir(null, "a1"));
		assertThrows(IllegalArgumentException.class, () -> manejador.seguir("a1", null));

		// seguirse a sí mismo
		assertThrows(IllegalArgumentException.class, () -> manejador.seguir("a1", "a1"));

		// follower inexistente
		assertThrows(IllegalArgumentException.class, () -> manejador.seguir("noExiste", "a1"));

		// target inexistente
		assertThrows(IllegalArgumentException.class, () -> manejador.seguir("a1", "noExiste"));
	}

	@Test
	public void testDejarDeSeguirConArgumentosInvalidos() {
		manejador.crearAsistente("a1", "Ana", "a1@mail.com", "contr", "Perez",
				LocalDate.of(1990, 1, 1), 1, "img");

		assertThrows(IllegalArgumentException.class, () -> manejador.dejarDeSeguir(null, "a1"));
		assertThrows(IllegalArgumentException.class, () -> manejador.dejarDeSeguir("a1", null));
		assertThrows(IllegalArgumentException.class, () -> manejador.dejarDeSeguir("a1", "a1"));
		assertThrows(IllegalArgumentException.class, () -> manejador.dejarDeSeguir("noExiste", "a1"));
		assertThrows(IllegalArgumentException.class, () -> manejador.dejarDeSeguir("a1", "noExiste"));
	}

	@Test
	public void testGetSeguidosYSeguidoresDeUsuarioInexistente() {
		assertThrows(IllegalArgumentException.class, () -> manejador.getSeguidosNicknames("noExiste"));
		assertThrows(IllegalArgumentException.class, () -> manejador.getSeguidoresNicknames("noExiste"));
	}
}