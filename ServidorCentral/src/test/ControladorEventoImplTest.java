package test;
import logica.ManejadorEvento;
import logica.ControladorEventoImpl;
import datatypes.DTEvento;
import logica.Evento;
import logica.ManejadorCategoria;
import excepciones.NombreEventoExistenteException;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

class ControladorEventoImplTest {
	
	ManejadorEvento manejadorEvent = ManejadorEvento.getInstance();
	ManejadorCategoria manejadorCat = ManejadorCategoria.getInstance();

	@Test
	void testAltaDeEvento() {
		ControladorEventoImpl controladorEvent = new ControladorEventoImpl();
		Set<String> categorias = new HashSet<>();
		categorias.add("cat1");
		categorias.add("cat2");
		Set<String> ediciones = new HashSet<>();
		ediciones.add("edi1");
		ediciones.add("edi2");
		LocalDate fecha = LocalDate.of(2020, 4, 5);
		try {
		controladorEvent.AltaDeEvento("inteligencia artificial", "para aprender", "IA", fecha, categorias);
		}catch(NombreEventoExistenteException e) {
			System.out.println(e.getMessage());
		}
		assertTrue(manejadorEvent.Existe("inteligencia artificial"));
		try {
			controladorEvent.AltaDeEvento("conferencia", "para aprender", "CONF", fecha, categorias);
			}catch(NombreEventoExistenteException e) {
				System.out.println(e.getMessage());
			}
		DTEvento dte = controladorEvent.ConsultaDeEvento("conferencia");
		manejadorEvent.AgregarEdicionesAEvento("conferencia", ediciones);
		System.out.println(dte.toString());
		
		
	}

}
