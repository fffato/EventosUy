package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTPatrocinio;
import datatypes.NivelPatrocinio;
import logica.ManejadorPatrocinio;

public class ManejadorPatrocinioTest {

	private ManejadorPatrocinio manejador;

	@BeforeEach
	public void setUp() {
		this.manejador = ManejadorPatrocinio.getInstance();
		manejador.clear();
	}

	private int crearPatrocinio(int idInstitucion, String nombreEdicion, NivelPatrocinio nivel, int idTipoRegistro) {
		return manejador.addPatrocinio(idInstitucion, nombreEdicion, new BigDecimal("1000.00"), "CODE",
				LocalDate.of(2025, 1, 1), 200, nivel, "NombreInstitucion", 1);
	}

	@Test
	public void testSingleton() {
		ManejadorPatrocinio m1 = ManejadorPatrocinio.getInstance();
		ManejadorPatrocinio m2 = ManejadorPatrocinio.getInstance();
		assertSame(m1, m2);
	}

	@Test
	public void testAddAndGetByIdInstitucionYEdicion() {
		int p = crearPatrocinio(10, "EdicionX", NivelPatrocinio.ORO, 1);

		DTPatrocinio buscado = manejador.getPatrocinio(10, "EdicionX");
		assertNotNull(buscado);
		assertEquals(p, buscado.getId());

		assertNull(manejador.getPatrocinio(10, null));
		assertNull(manejador.getPatrocinio(10, "NoExiste"));
	}

	@Test
	public void testGetPatrociniosByIdInstitucion() {
		crearPatrocinio(20, "EdicionA", NivelPatrocinio.PLATA, 1);
		crearPatrocinio(20, "EdicionB", NivelPatrocinio.ORO, 1);

		List<DTPatrocinio> lista = manejador.getPatrociniosPorIdInstitucion(20);
		assertEquals(2, lista.size());

		List<DTPatrocinio> vacia = manejador.getPatrociniosPorIdInstitucion(999);
		assertTrue(vacia.isEmpty());
	}

	@Test
	public void testGetPatrociniosByNombreEdicion() {
		int p = crearPatrocinio(30, "EdicionEspecial", NivelPatrocinio.PLATA, 1);

		List<DTPatrocinio> lista = manejador.getPatrociniosPorNombreEdicion("EdicionEspecial");
		assertEquals(1, lista.size());
		assertEquals(p, lista.get(0).getId());

		List<DTPatrocinio> vacia1 = manejador.getPatrociniosPorNombreEdicion(null);
		assertTrue(vacia1.isEmpty());

		List<DTPatrocinio> vacia2 = manejador.getPatrociniosPorNombreEdicion("NoExiste");
		assertTrue(vacia2.isEmpty());
	}

	@Test
	public void testRemovePatrocinio() {
		int p = crearPatrocinio(40, "EdicionRemove", NivelPatrocinio.BRONCE, 1);

		boolean removed = manejador.removePatrocinio(p);
		assertTrue(removed);
		assertNull(manejador.getPatrocinio(40, "EdicionRemove"));

		boolean removed2 = manejador.removePatrocinio(9999);
		assertFalse(removed2);
	}
}
