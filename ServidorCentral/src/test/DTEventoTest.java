package test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import datatypes.DTEvento;
import org.junit.jupiter.api.Test;

class DTEventoTest {

	@Test
	void testCreargetersYseters() {
		Set<String> categorias = new HashSet<>();
		categorias.add("categoria1");
		categorias.add("categoria2");
		Set<String> ediciones = new HashSet<>();
		ediciones.add("edicion1");
		ediciones.add("edicion2");
		LocalDate fechaAlta = LocalDate.of(2020, 4, 5);
		DTEvento dte = new DTEvento("inteligencia artificial", "para aprender", "IA", fechaAlta, categorias,ediciones, "noimage.png");
		assertEquals("inteligencia artificial", dte.getNombre());
		assertEquals("para aprender", dte.getDescripcion());
		assertEquals("IA", dte.getSigla());
		assertEquals(fechaAlta, dte.getFechaAlta());
		assertEquals(categorias, dte.getCategorias());
		assertEquals(ediciones, dte.getEdiciones());
		
		assertEquals("inteligencia artificial",dte.toString());
		

	}
	@Test
	void testEqualsAndHashCode() {
	    // Dos objetos con los mismos datos
	    DTEvento e1 = new DTEvento("IA", "Para aprender", "IA",LocalDate.of(2025, 8, 23),Set.of("Aprendizaje", "Robotica"), Set.of(), "noimage.png");

	    DTEvento e2 = new DTEvento("IA", "Para aprender", "IA", LocalDate.of(2025, 8, 23),Set.of("Aprendizaje", "Robotica"),Set.of(), "noimage.png");

	    DTEvento e3 = new DTEvento("Conferencia", "Charla completa", "CLP", LocalDate.of(2015, 8, 23),Set.of("Academico"),Set.of(), "noimage.png");

	    assertEquals(e1, e1);
	    
	    assertEquals(e1, e2);
	    assertEquals(e2, e1);

	    
	    DTEvento e2igual = new DTEvento("IA", "Para aprender", "IA",LocalDate.of(2025, 8, 23),Set.of("Aprendizaje", "Robotica"),Set.of(), "noimage.png");
	    assertEquals(e1, e2);
	    
	    assertEquals(e2, e2igual);
	    
	    assertEquals(e1, e2igual);

	  
	    assertNotEquals(e1, e3);

	    
	    assertNotEquals(e1, null);
	    assertNotEquals(e1, "prueba");
	}
	@Test
	void testHashCodeConsistencia() {
	    DTEvento e1 = new DTEvento("IA", "Para aprender", "IA",
	            LocalDate.of(2025, 8, 23),
	            Set.of("Aprendizaje", "Robotica"),
	            Set.of(), "noimage.png");

	    DTEvento e2 = new DTEvento("IA", "Para aprender", "IA",
	            LocalDate.of(2025, 8, 23),
	            Set.of("Aprendizaje", "Robotica"),
	            Set.of(), "noimage.png");

	    // Si dos objetos son iguales, deben tener el mismo hashCode
	    assertEquals(e1, e2);
	    assertEquals(e1.hashCode(), e2.hashCode());

	    // hashCode consistente: debe devolver siempre lo mismo
	    int hash1 = e1.hashCode();
	    int hash2 = e1.hashCode();
	    assertEquals(hash1, hash2);

	}
	

}
