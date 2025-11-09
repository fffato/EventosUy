package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTRegistro;
import logica.ManejadorRegistro;

public class ManejadorRegistroTest {

	private ManejadorRegistro manejador;

	@BeforeEach
	public void setUp() {
		manejador = ManejadorRegistro.getInstance();
		manejador.clear();
	}

	@Test
	public void testSingleton() {
		ManejadorRegistro m1 = ManejadorRegistro.getInstance();
		ManejadorRegistro m2 = ManejadorRegistro.getInstance();
		assertSame(m1, m2, "El manejador debe ser singleton");
	}

	@Test
	public void testAddAndGetRegistroById() {
		int id = manejador.addRegistro(1, 1, "user1", "EdicionA", new BigDecimal("10.5"), LocalDateTime.now(), false);

		DTRegistro obtenido = manejador.getRegistroById(id);
		assertNotNull(obtenido);
		assertEquals("user1", obtenido.getNicknameAsistente());
		assertEquals("EdicionA", obtenido.getNombreEdicion());
	}

	@Test
	public void testGetRegistroByIdNotFound() {
		assertNull(manejador.getRegistroById(999), "Debe devolver null si no existe el registro");
	}

	@Test
	public void testGetRegistrosDeAsistente() {
		manejador.addRegistro(1, 1, "juan", "EdicionA", new BigDecimal("10.5"), LocalDateTime.now(), false);
		manejador.addRegistro(1, 1, "maria", "EdicionB", new BigDecimal("10.5"), LocalDateTime.now(), false);
		manejador.addRegistro(1, 1, "juan", "EdicionC", new BigDecimal("10.5"), LocalDateTime.now(), false);

		List<DTRegistro> registrosJuan = manejador.getRegistrosDeAsistente("juan");
		assertEquals(2, registrosJuan.size());
		assertTrue(registrosJuan.stream().allMatch(r -> r.getNicknameAsistente().equalsIgnoreCase("juan")));
	}

	@Test
	public void testGetRegistrosDeEdicion() {
		manejador.addRegistro(1, 1, "juan", "EdicionA", new BigDecimal("10.5"), LocalDateTime.now(), false);
		manejador.addRegistro(2, 1, "maria", "EdicionA", new BigDecimal("10.5"), LocalDateTime.now(), false);
		manejador.addRegistro(3, 2, "pedro", "EdicionB", new BigDecimal("10.5"), LocalDateTime.now(), false);

		List<DTRegistro> registrosEdicionA = manejador.getRegistrosDeEdicion("EdicionA");
		assertEquals(2, registrosEdicionA.size());
		assertTrue(registrosEdicionA.stream().allMatch(r -> r.getNombreEdicion().equalsIgnoreCase("EdicionA")));
	}

	@Test
	public void testGetRegistros() {
		manejador.addRegistro(1, 1, "juan", "EdicionA", new BigDecimal("10.5"), LocalDateTime.now(), false);
		manejador.addRegistro(3, 2, "pedro", "EdicionB", new BigDecimal("10.5"), LocalDateTime.now(), false);

		List<DTRegistro> registros = manejador.getRegistros();
		assertEquals(2, registros.size());
	}

	@Test
	public void testClear() {
		manejador.addRegistro(1, 1, "juan", "EdicionA", new BigDecimal("10.5"), LocalDateTime.now(), false);

		assertFalse(manejador.getRegistros().isEmpty());

		manejador.clear();
		assertTrue(manejador.getRegistros().isEmpty(), "Después de clear debe estar vacío");
	}

	@Test
	public void testCrear() {
		int id = manejador.addRegistro(1, 1, "pedro", "EdicionX", new BigDecimal("10.5"), LocalDateTime.now(), false);
		DTRegistro r = manejador.getRegistroById(id);
		assertNotNull(r);

	}
}
