package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTInstitucion;
import logica.Institucion;
import logica.ManejadorInstitucion;

public class ManejadorInstitucionTest {

	private ManejadorInstitucion manejador;

	@BeforeEach
	void setup() {
		manejador = ManejadorInstitucion.getInstance();
		manejador.reset();
		manejador.reiniciarContador();
	}

	@Test
	void testCrearAsignaIdCorrectamente() {
		int id1 = manejador.crear("FING", "www.fing.edu.uy", "Facultad de Ingenieria", "noimage.png");
		int id2 = manejador.crear("UCU", "www.ucu.edu.uy", "Universidad Catolica", "noimage.png");
		assertEquals(1, id1);
		assertEquals(2, id2);
		assertTrue(manejador.existe(id1));
		assertTrue(manejador.existe(id2));
	}

	@Test
	void testSingleton() {
		ManejadorInstitucion m1 = ManejadorInstitucion.getInstance();
		ManejadorInstitucion m2 = ManejadorInstitucion.getInstance();
		assertSame(m1, m2);
	}

	@Test
	void testGetInstitucionDevuelveDT() {
		int id = manejador.crear("UDELAR", "www.udelar.edu.uy", "Universidad de la Republica", "noimage.png");
		DTInstitucion dto = manejador.get(id);
		assertNotNull(dto);
		assertEquals("UDELAR", dto.getNombre());
		assertEquals("www.udelar.edu.uy", dto.getWebsite());
		assertEquals("Universidad de la Republica", dto.getDescripcion());
		assertEquals(id, dto.getId());
	}

	@Test
	void testBorrarInstitucion() {
		int id = manejador.crear("ANTEL", "www.antel.com.uy", "Internet", "noimage.png");
		assertTrue(manejador.existe(id));
		manejador.borrar(id);
		assertFalse(manejador.existe(id));
		assertNull(manejador.get(id));
	}

	@Test
	void testObtenerTodasLasInstituciones() {
		manejador.crear("MOVISTAR", "www.movistar.com", "movistar", "noimage.png");
		manejador.crear("CLARO", "www.claro.com", "claro", "noimage.png");
		assertEquals(2, manejador.obtener().size());
	}

	@Test
	void testReiniciarContador() {
		manejador.crear("ORT", "www.ort.edu.uy", "Universidad ORT", "noimage.png");
		manejador.crear("UCU", "www.ucu.edu.uy", "Universidad Catolica", "noimage.png");
		manejador.reiniciarContador();
		manejador.obtener().clear();
		int id = manejador.crear("UDELAR", "www.udelar.edu.uy", "Universidad de la Republica", "noimage.png");
		DTInstitucion dto = manejador.get(id);
		assertEquals(1, dto.getId());
		assertEquals("UDELAR", dto.getNombre());
	}

	@Test
	void testExisteDevuelveFalse() {
		assertFalse(manejador.existe(999));
	}

	@Test
	void testInstitucionSettersYAsistentes() {
		Institucion i = new Institucion(10, "TEMP", "www.temp.com", "Temporal", "noimage.png");
		i.setId(20);
		i.setNombre("NUEVO");
		i.setWebsite("www.nuevo.com");
		i.setDescripcion("Desc");
		assertEquals(20, i.getId());
		assertEquals("NUEVO", i.getNombre());
		assertEquals("www.nuevo.com", i.getWebsite());
		assertEquals("Desc", i.getDescripcion());
		i.agregarAsistente("user1");
		Set<String> asistentes = new HashSet<>();
		asistentes.add("user2");
		i.setAsistentes(asistentes);
		assertTrue(i.getAsistentes().contains("user2"));
		assertFalse(i.getAsistentes().contains("user1"));
	}

	@Test
	void testCrearInstitucion() {
		int id = manejador.crear("ORT", "www.ort.edu.uy", "Universidad ORT Uruguay", "noimage.png");
		assertEquals(1, manejador.obtener().size());
		DTInstitucion dto = manejador.get(id);
		assertNotNull(dto);
		assertEquals("ORT", dto.getNombre());
		assertEquals("www.ort.edu.uy", dto.getWebsite());
		assertEquals("Universidad ORT Uruguay", dto.getDescripcion());
	}

	@Test
	void testGetIdPorNombre() {
		int idCreado = manejador.crear("UDELAR", "www.udelar.edu.uy", "Universidad de la República", "noimage.png");
		int idObtenido = manejador.getId("UDELAR");
		assertEquals(idCreado, idObtenido);
	}

	@Test
	void testGetIdNombreInexistenteDevuelveMenosUno() {
		assertEquals(-1, manejador.getId("NO_EXISTE"));
	}

}
