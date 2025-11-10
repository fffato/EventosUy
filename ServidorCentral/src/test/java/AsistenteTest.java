package test.java;


import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTAsistente;
import datatypes.DTRegistro;
import logica.Asistente;
import logica.ManejadorRegistro;

class AsistenteTest {
	private Asistente asistente;
	private ManejadorRegistro manejador;

	@BeforeEach
	public void setUp() {
		asistente = new Asistente("nick123", "Juan", "juan@test.com", "hssjd2", "Pérez", LocalDate.of(1990, 5, 15), 42,
				"noimage.png");
		manejador = ManejadorRegistro.getInstance();
		manejador.clear();
	}

	@Test
	public void testConstructorAndGetters() {
		assertEquals("nick123", asistente.getNickname());
		assertEquals("Juan", asistente.getNombre());
		assertEquals("juan@test.com", asistente.getMail());
		assertEquals("Pérez", asistente.getApellido());
		assertEquals(LocalDate.of(1990, 5, 15), asistente.getFechaNac());
		assertEquals(Integer.valueOf(42), asistente.getIdInstitucion());
	}

	@Test
	public void testSetters() {
		asistente.setApellido("Gómez");
		asistente.setFechaNac(LocalDate.of(2000, 1, 1));
		asistente.setIdInstitucion(99);

		assertEquals("Gómez", asistente.getApellido());
		assertEquals(LocalDate.of(2000, 1, 1), asistente.getFechaNac());
		assertEquals(Integer.valueOf(99), asistente.getIdInstitucion());
	}

	@Test
	public void testGetRegistrosAndIdsRegistros() {
		// Uso el addRegistro real de tu ManejadorRegistro
		int id1 = manejador.addRegistro(10, 100, "nick123", "Edicion1", new BigDecimal("150.50"), LocalDateTime.now(), false);

		int id2 = manejador.addRegistro(20, 200, "nick123", "Edicion2", new BigDecimal("200.00"), LocalDateTime.now(), false);

		List<DTRegistro> registros = asistente.getRegistros();
		assertEquals(2, registros.size());

		List<Integer> ids = asistente.getIdsRegistros();
		assertEquals(Arrays.asList(id1, id2), ids);
	}

	@Test
	public void testGetDT() {
		DTAsistente dto = asistente.getDT();
		assertEquals("nick123", dto.getNickname());
		assertEquals("Juan", dto.getNombre());
		assertEquals("juan@test.com", dto.getMail());
		assertEquals("Pérez", dto.getApellido());
		assertEquals(LocalDate.of(1990, 5, 15), dto.getFechaNac());
		assertEquals(Integer.valueOf(42), dto.getIdInstitucion());
		assertEquals(Collections.emptyList(), dto.getRegistros());
	}

	@Test
	public void testSeguirYDejarDeSeguir() {
		// Seguir usuarios
		assertEquals(true, asistente.seguir("userA"));
		assertEquals(true, asistente.seguir("userB"));
		assertEquals(2, asistente.cantidadSeguidos());
		assertEquals(List.of("userA", "userB").size(), asistente.listarSeguidosNicknames().size());

		// No vuelve a agregar si ya seguía
		assertEquals(false, asistente.seguir("userA"));
		assertEquals(2, asistente.cantidadSeguidos());

		// Dejar de seguir
		assertEquals(true, asistente.dejarDeSeguir("userA"));
		assertEquals(false, asistente.dejarDeSeguir("userA")); // ya no lo sigue
		assertEquals(1, asistente.cantidadSeguidos());
	}

	@Test
	public void testAgregarYQuitarSeguidor() {
		assertEquals(true, asistente.agregarSeguidor("otro1"));
		assertEquals(true, asistente.agregarSeguidor("otro2"));
		assertEquals(2, asistente.cantidadSeguidores());

		// No vuelve a agregar el mismo
		assertEquals(false, asistente.agregarSeguidor("otro1"));
		assertEquals(2, asistente.cantidadSeguidores());

		// Quitar seguidores
		assertEquals(true, asistente.quitarSeguidor("otro1"));
		assertEquals(false, asistente.quitarSeguidor("otro1")); // ya no está
		assertEquals(1, asistente.cantidadSeguidores());
	}

	@Test
	public void testEstaSiguiendoYEsSeguidoPor() {
		asistente.seguir("userZ");
		asistente.agregarSeguidor("fan1");

		assertEquals(true, asistente.estaSiguiendo("userZ"));
		assertEquals(false, asistente.estaSiguiendo("userX"));

		assertEquals(true, asistente.esSeguidoPor("fan1"));
		assertEquals(false, asistente.esSeguidoPor("fan2"));
	}

	@Test
	public void testListarSeguidosYSeguidores() {
		asistente.seguir("u1");
		asistente.seguir("u2");
		asistente.agregarSeguidor("f1");
		asistente.agregarSeguidor("f2");

		List<String> seguidos = asistente.listarSeguidosNicknames();
		List<String> seguidores = asistente.listarSeguidoresNicknames();

		assertEquals(2, seguidos.size());
		assertEquals(2, seguidores.size());
		assertEquals(true, seguidos.contains("u1"));
		assertEquals(true, seguidores.contains("f2"));
	}

	@Test
	public void testOperacionesConNicknamesInvalidos() {
		// No deben lanzar excepción, pero devuelven false
		assertEquals(false, asistente.seguir(null));
		assertEquals(false, asistente.seguir(""));
		assertEquals(false, asistente.dejarDeSeguir(null));
		assertEquals(false, asistente.agregarSeguidor(""));
		assertEquals(false, asistente.quitarSeguidor(null));
	}

}
