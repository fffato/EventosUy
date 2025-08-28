package test;
import logica.ManejadorEvento;
import logica.ControladorEventoImpl;
import datatypes.DTEvento;
import logica.Evento;
import logica.ManejadorCategoria;
import excepciones.NombreCategoriaExistenteException;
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
	void testAltaDeEventoYConsultaDeEvento() {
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
			//aca no deberia lanzar excepcion
		}
		assertTrue(manejadorEvent.Existe("inteligencia artificial"));
		try {
			controladorEvent.AltaDeEvento("conferencia", "para aprender", "CONF", fecha, categorias);
			}catch(NombreEventoExistenteException e) {
				//no deberia lanzar excepcion
			}
		manejadorEvent.AgregarEdicionesAEvento("conferencia", ediciones);
		
		DTEvento dte = controladorEvent.ConsultaDeEvento("conferencia");
		//System.out.println(dte.toString());
		assertEquals("DTEvento{nombre: conferencia descripcion: para aprender sigla: CONF fecha de alta: 2020-04-05 categorias:  [cat2, cat1] ediciones: [edi2, edi1]}",dte.toString());
		
		assertThrows(NombreEventoExistenteException.class, () -> {
	        controladorEvent.AltaDeEvento("conferencia", "para aprender", "CONF", fecha, categorias);
	    });
		
		
	}
	
	@Test
	void testAltaDeCategoria() { //aca tengo guardado evento de inteligencia artificial y cinferencia en el manejador
		ControladorEventoImpl controladorEvent = new ControladorEventoImpl();
		
		try {
			controladorEvent.AltaDeCategoria("categoria1");
		}catch(NombreCategoriaExistenteException e) {
			//no deberia lanzar exception
		}
		assertThrows(NombreCategoriaExistenteException.class, () -> {
			controladorEvent.AltaDeCategoria("categoria1");
		});
		
	}

}
