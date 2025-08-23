package test;
import logica.Evento;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

class EventoTest {

	@Test
	void testGetnombre() {
		Set<String> categorias = new HashSet<>();
		categorias.add("cat1");
		categorias.add("cat2");
		LocalDate fecha = LocalDate.of(2025, 8, 23);
		
	}

}
