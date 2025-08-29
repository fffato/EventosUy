package test;
import logica.ManejadorEvento;
import logica.ControladorEventoImpl;
import datatypes.DTEvento;


import logica.ManejadorCategoria;
import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEventoExistenteException;

import logica.ManejadorEdicion;
import logica.Edicion;
	
import logica.ManejadorCategoria;
import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEventoExistenteException;
import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;


import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;


import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.math.BigDecimal;
	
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
	
	@Test
	void testListarEventos() {
		ControladorEventoImpl controladorEvent = new ControladorEventoImpl();
		Set<String> categorias = new HashSet<>();
	    categorias.add("catX");
	    LocalDate fecha = LocalDate.of(2025, 1, 1);

	    try {
	        controladorEvent.AltaDeEvento("eventoListar", "desc", "EVL", fecha, categorias);
	    } catch (NombreEventoExistenteException e) {
	        // no debería lanzar
	    }

	    Set<String> nombres = controladorEvent.listarEventos();
	    assertTrue(nombres.contains("eventoListar"));
	}

	@Test
	void testObtenerEdiciones() {
	    ControladorEventoImpl controladorEvent = new ControladorEventoImpl();
	    Set<String> categorias = new HashSet<>();
	    categorias.add("catY");
	    LocalDate fecha = LocalDate.of(2025, 2, 2);

	    try {
	        controladorEvent.AltaDeEvento("eventoEdiciones", "desc", "EDE", fecha, categorias);
	    } catch (NombreEventoExistenteException e) {
	        // no debería lanzar
	    }

	    Set<String> ediciones = new HashSet<>();
	    ediciones.add("edA");
	    ediciones.add("edB");
	    manejadorEvent.AgregarEdicionesAEvento("eventoEdiciones", ediciones);

	    Set<String> result = controladorEvent.obtenerEdiciones("eventoEdiciones");
	    assertTrue(result.contains("edA"));
	    assertTrue(result.contains("edB"));
	}

	@Test
	void testAltaDeTipoDeRegistro() {
	    ControladorEventoImpl controladorEvent = new ControladorEventoImpl();
	    String nombreEvento = "eventoTipo";
	    String nombreEdicion = "edicionTipo";

	    // crear evento
	    Set<String> categorias = new HashSet<>();
	    categorias.add("catZ");
	    LocalDate fecha = LocalDate.of(2025, 3, 3);
	    try {
	        controladorEvent.AltaDeEvento(nombreEvento, "desc", "ETR", fecha, categorias);
	    } catch (NombreEventoExistenteException e) {
	        // no debería lanzar
	    }

	   // asociar la edición al evento
	    Set<String> ediciones = new HashSet<>();
	    ediciones.add(nombreEdicion);
	    manejadorEvent.AgregarEdicionesAEvento(nombreEvento, ediciones);
	    
	    // crear la edición real en el ManejadorEdicion
	    if (!ManejadorEdicion.getInstance().existe(nombreEdicion)) {
	        ManejadorEdicion.getInstance().crear(nombreEdicion, "SIG",LocalDateTime.of(2025, 3, 3, 9, 0), LocalDateTime.of(2025, 3, 4, 18, 0),"MVD", "UY", "Org");
	    }

	    // primera alta: no debería lanzar
	    try {
	        controladorEvent.AltaDeTipoDeRegistro(
	                "General", "Acceso a charlas",
	                new BigDecimal("1000.00"), 200, nombreEdicion
	        );
	    } catch (NombreTipoDeRegistroParaEdicionExistenteException e) {
	        fail("No debería lanzar en la primera alta");
	    }

	    //  segunda alta con mismo nombre: debería lanzar
	    assertThrows(NombreTipoDeRegistroParaEdicionExistenteException.class, () -> {
	        controladorEvent.AltaDeTipoDeRegistro(
	                "General", "Otra desc",
	                new BigDecimal("1500.00"), 100, nombreEdicion
	        );
	    });
	}
	
	@Test
	void testListarTiposRegistroDeEdicionInexistente() {
	    ControladorEventoImpl controlador = new ControladorEventoImpl();
	    // si la edición no existe devuelve lista vacía
	    assertTrue(controlador.listarTiposRegistroDeEdicion("noExiste").isEmpty());
	}

	@Test
	void testListarTiposRegistroDeEdicionConTipos() throws Exception {
	    ControladorEventoImpl controlador = new ControladorEventoImpl();
	    String evento  = "eventoLT";
	    String edicion = "edLT";

	    // creo evento y le agrego edición
	    controlador.AltaDeEvento(evento, "desc", "SIG",LocalDate.of(2025, 5, 5), Set.of("cat"));
	    manejadorEvent.AgregarEdicionesAEvento(evento, Set.of(edicion));
	    ManejadorEdicion.getInstance().crear(edicion, "SIG",LocalDateTime.of(2025,5,6,9,0),LocalDateTime.of(2025,5,7,18,0),"MVD","UY","Org");

	    // agrego tipos de registro
	    controlador.AltaDeTipoDeRegistro("General","desc",new BigDecimal("1000"),100,edicion);
	    controlador.AltaDeTipoDeRegistro("VIP","desc",new BigDecimal("2000"),50,edicion);

	    // verifico que aparecen los dos
	    var tipos = controlador.listarTiposRegistroDeEdicion(edicion);
	    assertEquals(2, tipos.size());
	    assertTrue(tipos.stream().anyMatch(t -> "General".equals(t.getNombre())));
	    assertTrue(tipos.stream().anyMatch(t -> "VIP".equals(t.getNombre())));
	}

	
}

		
	

	
	



