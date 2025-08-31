package test;
import logica.ManejadorEvento;
import logica.ManejadorUsuario;
import logica.ControladorEventoImpl;
import datatypes.DTCategoria;
import datatypes.DTEvento;


import logica.ManejadorCategoria;
import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEdicionYaExiste;
import excepciones.NombreEventoExistenteException;

import logica.ManejadorEdicion;
import logica.Edicion;
	
import logica.ManejadorCategoria;
import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEventoExistenteException;
import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;


import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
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
	        ManejadorEdicion.getInstance().crear(nombreEdicion, "SIG",LocalDateTime.of(2025, 3, 3, 9, 0), LocalDateTime.of(2025, 3, 4, 18, 0),"MVD", "UY", "Org", LocalDateTime.now());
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
	

	private void inicializarTestsAltaDeEdicion() {
        ManejadorEvento.getInstance().Crear("EventoTest", "Un evento", "E", LocalDate.now(), Set.of("Tech"));
        ManejadorUsuario.getInstance().crearOrganizador("organizador1", "Organizador", "org@gmail.com", "Desc", "website.com");;

	}
	
	@Test
    void testAltaDeEdicionExitoso() throws Exception {
    	inicializarTestsAltaDeEdicion();
        ControladorEventoImpl controlador = new ControladorEventoImpl();
        LocalDateTime inicio = LocalDateTime.of(2025, 1, 1, 10, 0);
        LocalDateTime fin = LocalDateTime.of(2025, 1, 2, 20, 0);

        controlador.AltaDeEdicion(
                "EventoTest",
                "organizador1",
                "Edicion2025",
                "ED25",
                "Montevideo",
                "Uruguay",
                inicio,
                fin
        );

        assertTrue(ManejadorEdicion.getInstance().existe("Edicion2025"));

        assertTrue(ManejadorEvento.getInstance().Obtener("EventoTest")
                .getEdiciones().contains("Edicion2025"));

        assertTrue(ManejadorUsuario.getInstance().getOrganizador("organizador1")
                .getEdiciones().contains("Edicion2025"));
    }

    @Test
    void testAltaDeEdicionYaExiste() throws Exception {
    	inicializarTestsAltaDeEdicion();
        ControladorEventoImpl controlador = new ControladorEventoImpl();
        LocalDateTime inicio = LocalDateTime.of(2025, 1, 1, 10, 0);
        LocalDateTime fin = LocalDateTime.of(2025, 1, 2, 20, 0);

        controlador.AltaDeEdicion(
                "EventoTest",
                "organizador1",
                "Edicion2026",
                "ED25",
                "Montevideo",
                "Uruguay",
                inicio,
                fin
        );

        // Intentar duplicar
        assertThrows(NombreEdicionYaExiste.class, () -> {
            controlador.AltaDeEdicion(
                    "EventoTest",
                    "organizador1",
                    "Edicion2026",
                    "ED25B",
                    "Montevideo",
                    "Uruguay",
                    inicio.plusDays(1),
                    fin.plusDays(1)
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
	    ManejadorEdicion.getInstance().crear(edicion, "SIG",LocalDateTime.of(2025,5,6,9,0),LocalDateTime.of(2025,5,7,18,0),"MVD","UY","Org", LocalDateTime.of(2025,5,6,9,0));

	    // agrego tipos de registro
	    controlador.AltaDeTipoDeRegistro("General","desc",new BigDecimal("1000"),100,edicion);
	    controlador.AltaDeTipoDeRegistro("VIP","desc",new BigDecimal("2000"),50,edicion);

	    // verifico que aparecen los dos
	    var tipos = controlador.listarTiposRegistroDeEdicion(edicion);
	    assertEquals(2, tipos.size());
	    assertTrue(tipos.stream().anyMatch(t -> "General".equals(t.getNombre())));
	    assertTrue(tipos.stream().anyMatch(t -> "VIP".equals(t.getNombre())));
	}
	
	@Test
	void testObtenerEventos() {
		ControladorEventoImpl controladorEvent = new ControladorEventoImpl();
	    Set<String> categorias = new HashSet<>();
	    categorias.add("cat");
	    LocalDate fecha = LocalDate.of(2025, 4, 3);

	    try {
	        controladorEvent.AltaDeEvento("eventoEdiciones", "desc", "EDE", fecha, categorias);
	    } catch (NombreEventoExistenteException e) {
	        // no debería lanzar
	    }
	    
	    Set<String> cate = new HashSet<>();
	    cate.add("categoria");
	    LocalDate fecha2 = LocalDate.of(2024, 4, 3);

	    try {
	        controladorEvent.AltaDeEvento("eventoprueba", "desc", "EVP", fecha2, cate);
	    } catch (NombreEventoExistenteException e) {
	        // no debería lanzar
	    }
	    DTEvento e= manejadorEvent.Obtener("eventoprueba");
	    DTEvento e2 = manejadorEvent.Obtener("eventoEdiciones");
	    Map<String,DTEvento> eventosEsperados = new HashMap<>();
	    eventosEsperados.put("eventoprueba", e);
	    eventosEsperados.put("eventoEdiciones", e2);
	    assertEquals(eventosEsperados,controladorEvent.ObtenerEventos());

	}
	
	@Test
	void testObtenerCategorias() {
		ControladorEventoImpl controladorEvent = new ControladorEventoImpl();
		
		try {
			controladorEvent.AltaDeCategoria("categoria1");
		}catch(NombreCategoriaExistenteException e) {
			//no deberia lanzar exception
		}
		assertThrows(NombreCategoriaExistenteException.class, () -> {
			controladorEvent.AltaDeCategoria("categoria1");
		});
		
		try {
			controladorEvent.AltaDeCategoria("categoria2");
		}catch(NombreCategoriaExistenteException e) {
			//no deberia lanzar exception
		}
		assertThrows(NombreCategoriaExistenteException.class, () -> {
			controladorEvent.AltaDeCategoria("categoria2");
		});
		
		DTCategoria c= manejadorCat.Buscar("categoria1");
	    DTCategoria c2 = manejadorCat.Buscar("categoria2");
	    Map<String,DTCategoria> catsEsperadas = new HashMap<>();
	    catsEsperadas.put("categoria1", c);
	    catsEsperadas.put("categoria2", c2);
	    assertEquals(catsEsperadas,controladorEvent.ObtenerCategorias());
		
	}


}



















