package test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTAsistente;
import datatypes.DTCategoria;
import datatypes.DTConsultaRegistroAEvento;
import datatypes.DTDatosRegistroAEdicionDeEvento;
import datatypes.DTEvento;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import excepciones.AsistenteYaEstaRegistradoException;
import excepciones.NoHayCuposTipoRegistroException;
import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEdicionYaExiste;
import excepciones.NombreEventoExistenteException;
import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;
import logica.ControladorEventoImpl;
import logica.ManejadorCategoria;
import logica.ManejadorEdicion;
import logica.ManejadorEvento;
import logica.ManejadorRegistro;
import logica.ManejadorTipoRegistro;
import logica.ManejadorUsuario;

public class ControladorEventoImplTest {

    private ManejadorEvento manejadorEvento;
    private ManejadorCategoria manejadorCategoria;
    private ManejadorEdicion manejadorEdicion;
    private ManejadorUsuario manejadorUsuario;
    private ManejadorTipoRegistro manejadorTipoRegistro;
    private ManejadorRegistro manejadorRegistro;
    private ControladorEventoImpl controladorEvento;
    
    public ControladorEventoImplTest() {
    	this.controladorEvento = new ControladorEventoImpl();
    }

    @BeforeEach
    void setUp() {
        this.manejadorEvento = ManejadorEvento.getInstance();
        this.manejadorCategoria = ManejadorCategoria.getInstance();
        this.manejadorEdicion = ManejadorEdicion.getInstance();
        this.manejadorUsuario = ManejadorUsuario.getInstance();
        this.manejadorTipoRegistro = ManejadorTipoRegistro.getInstance();
        this.manejadorRegistro = ManejadorRegistro.getInstance();
        this.controladorEvento = new ControladorEventoImpl();

        // limpiar antes de cada test
        manejadorEvento.Clear();
        manejadorCategoria.clear();
        manejadorEdicion.clear();
        manejadorUsuario.reset();
        manejadorTipoRegistro.clear();
        manejadorRegistro.clear();
    }

    // ---------- TESTS DE EVENTOS Y CATEGORÍAS ----------

    @Test
    void testAltaDeEventoYConsultaDeEvento() throws Exception {
        Set<String> categorias = Set.of("cat1", "cat2");
        LocalDate fecha = LocalDate.of(2020, 4, 5);

        controladorEvento.AltaDeEvento("IA", "para aprender", "IA", fecha, categorias, "noimage.png");
        assertTrue(manejadorEvento.Existe("IA"));

        controladorEvento.AltaDeEvento("Conferencia", "para aprender", "CONF", fecha, categorias, "noimage.png");
        manejadorEvento.AgregarEdicionesAEvento("Conferencia", Set.of("edi1", "edi2"));

        DTEvento dte = controladorEvento.ConsultaDeEvento("Conferencia");
        assertNotNull(dte);

        assertThrows(NombreEventoExistenteException.class, () -> {
            controladorEvento.AltaDeEvento("Conferencia", "otra", "CONF", fecha, categorias, "noimage.png");
        });
    }

    @Test
    void testAltaDeCategoria() throws Exception {
        controladorEvento.AltaDeCategoria("categoria1");
        assertThrows(NombreCategoriaExistenteException.class, () -> {
            controladorEvento.AltaDeCategoria("categoria1");
        });
    }

    @Test
    void testListarEventos() throws Exception {
        controladorEvento.AltaDeEvento("eventoListar", "desc", "EVL", LocalDate.of(2025, 1, 1), Set.of("catX"), "noimage.png");
        Set<String> nombres = controladorEvento.listarEventos();
        assertTrue(nombres.contains("eventoListar"));
    }

    @Test
    void testObtenerEdiciones() throws Exception {
        controladorEvento.AltaDeEvento("eventoEdiciones", "desc", "EDE", LocalDate.of(2025, 2, 2), Set.of("catY"), "noimage.png");
        manejadorEvento.AgregarEdicionesAEvento("eventoEdiciones", Set.of("edA", "edB"));
        Set<String> result = controladorEvento.obtenerEdiciones("eventoEdiciones");
        assertTrue(result.contains("edA"));
        assertTrue(result.contains("edB"));
    }

    @Test
    void testAltaDeTipoDeRegistro() throws Exception {
        String evento = "eventoTipo";
        String edicion = "edicionTipo";
        controladorEvento.AltaDeEvento(evento, "desc", "ETR", LocalDate.of(2025, 3, 3), Set.of("catZ"), "noimage.png");
        manejadorEvento.AgregarEdicionesAEvento(evento, Set.of(edicion));

        if (!manejadorEdicion.existe(edicion)) {
            manejadorEdicion.crear(edicion, "SIG",
                    LocalDateTime.of(2025, 3, 3, 9, 0),
                    LocalDateTime.of(2025, 3, 4, 18, 0),
                    "MVD", "UY", "Org", LocalDateTime.now(), "noimage.png");
        }

        controladorEvento.AltaDeTipoDeRegistro("General", "Acceso a charlas",
                new BigDecimal("1000.00"), 200, edicion);

        assertThrows(NombreTipoDeRegistroParaEdicionExistenteException.class, () -> {
            controladorEvento.AltaDeTipoDeRegistro("General", "Otra desc",
                    new BigDecimal("1500.00"), 100, edicion);
        });
    }

    private void inicializarTestsAltaDeEdicion() {
        manejadorEvento.Crear("EventoTest", "Un evento", "E", LocalDate.now(), Set.of("Tech"), "noimage.png");
        manejadorUsuario.crearOrganizador("organizador1", "Organizador", "org@gmail.com", "contrasena", "Desc", "website.com", "noimage.png");
    }

    @Test
    void testAltaDeEdicionExitoso() throws Exception {
        inicializarTestsAltaDeEdicion();
        controladorEvento.AltaDeEdicion(
                "EventoTest", "organizador1", "Edicion2025", "ED25",
                "Montevideo", "Uruguay",
                LocalDateTime.of(2025, 1, 1, 10, 0),
                LocalDateTime.of(2025, 1, 2, 20, 0),
                LocalDateTime.now(), "noimage.png"
        );
        assertTrue(manejadorEdicion.existe("Edicion2025"));
        assertTrue(manejadorEvento.Obtener("EventoTest").getEdiciones().contains("Edicion2025"));
        assertTrue(manejadorUsuario.getOrganizador("organizador1").getEdiciones().contains("Edicion2025"));
    }

    @Test
    void testAltaDeEdicionYaExiste() throws Exception {
        inicializarTestsAltaDeEdicion();
        controladorEvento.AltaDeEdicion(
                "EventoTest", "organizador1", "Edicion2026", "ED25",
                "Montevideo", "Uruguay",
                LocalDateTime.of(2025, 1, 1, 10, 0),
                LocalDateTime.of(2025, 1, 2, 20, 0),
                LocalDateTime.now(), "noimage.png"
        );
        assertThrows(NombreEdicionYaExiste.class, () -> {
            controladorEvento.AltaDeEdicion(
                    "EventoTest", "organizador1", "Edicion2026", "ED25B",
                    "Montevideo", "Uruguay",
                    LocalDateTime.of(2025, 1, 2, 10, 0),
                    LocalDateTime.of(2025, 1, 3, 20, 0),
                    LocalDateTime.now(), "noimage.png"
            );
        });
    }

    @Test
    void testAltaDeEdicionFinAntesDeInicio() throws Exception {
        inicializarTestsAltaDeEdicion();
        assertThrows(IllegalArgumentException.class, () -> {
            controladorEvento.AltaDeEdicion(
                    "EventoTest", "organizador1", "Edicion2026", "ED25B",
                    "Montevideo", "Uruguay",
                    LocalDateTime.of(2025, 1, 2, 10, 0),
                    LocalDateTime.of(2025, 1, 1, 20, 0),
                    LocalDateTime.now(), "noimage.png"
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
	    controlador.AltaDeEvento(evento, "desc", "SIG",LocalDate.of(2025, 5, 5), Set.of("cat"), "noimage.png");
	    manejadorEvento.AgregarEdicionesAEvento(evento, Set.of(edicion));
	    ManejadorEdicion.getInstance().crear(edicion, "SIG",LocalDateTime.of(2025,5,6,9,0),LocalDateTime.of(2025,5,7,18,0),"MVD","UY","Org", LocalDateTime.of(2025,5,6,9,0), "noimage.png");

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
	        controladorEvent.AltaDeEvento("eventoEdiciones", "desc", "EDE", fecha, categorias, "noimage.png");
	    } catch (NombreEventoExistenteException e) {
	        // no debería lanzar
	    }
	    
	    Set<String> cate = new HashSet<>();
	    cate.add("categoria");
	    LocalDate fecha2 = LocalDate.of(2024, 4, 3);

	    try {
	        controladorEvent.AltaDeEvento("eventoprueba", "desc", "EVP", fecha2, cate, "noimage.png");
	    } catch (NombreEventoExistenteException e) {
	        // no debería lanzar
	    }
	    DTEvento e= manejadorEvento.Obtener("eventoprueba");
	    DTEvento e2 = manejadorEvento.Obtener("eventoEdiciones");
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
		
		DTCategoria c= manejadorCategoria.Buscar("categoria1");
	    DTCategoria c2 = manejadorCategoria.Buscar("categoria2");
	    Map<String,DTCategoria> catsEsperadas = new HashMap<>();
	    catsEsperadas.put("categoria1", c);
	    catsEsperadas.put("categoria2", c2);
	    assertEquals(catsEsperadas,controladorEvent.ObtenerCategorias());
		
	}

    // ---------- TESTS DE REGISTRO A EVENTO ----------

    @Test
    void testAltaRegistroExitoso() throws Exception {
        String edicion = "Edicion2025";
        String asistente = "nico123";
        
        manejadorUsuario.crearOrganizador("asistente", "Asistente", "asis@tente.com","contr", "desc", "web.com", "noimage.png");

        manejadorEvento.Crear(
    		"Evento2025", "Un evento que sucede en 2025.",
    		"E", LocalDate.now(), Set.of("Tecnologia"), "noimage.png"
    	);
        
        manejadorEdicion.crear(
        	edicion, "E2025", LocalDateTime.now(), 
        	LocalDateTime.now(), "Montevideo",
        	"Uruguay", "asistente", LocalDateTime.now(), "noimage.png"
        );
        
        int idTipoRegistro = manejadorTipoRegistro.crear(
        	"VIP", "Las personas VIP.", 
        	new BigDecimal("467.5"), 3, 
        	edicion
        );
        
        manejadorUsuario.crearAsistente(
        	asistente, asistente, 
        	"nico@mail.com", "contr", "Dominguez", 
        	LocalDate.of(2004, Month.DECEMBER, 12), -1, "noimage.png");

        controladorEvento.AltaRegistroAEvento(asistente, edicion, idTipoRegistro, LocalDateTime.now(), new BigDecimal("467.5"));
        
        boolean registrado = manejadorRegistro.estaRegistradoAsistenteAEdicion(asistente, edicion);
        assertTrue(registrado, "El asistente debería haber quedado registrado");
    }

    @Test
    void testAltaRegistroSinCupos() throws Exception {
        String edicion = "Edicion2025";
        String asistente1 = "nico123";
        String asistente2 = "sol12";
        
        manejadorUsuario.crearOrganizador(
        	"asistente", "Asistente", "contr",
        	"asis@tente.com", "desc", 
        	"web.com", "noimage.png"
        );

        manejadorEvento.Crear(
    		"Evento2025", "Un evento que sucede en 2025.",
    		"E", LocalDate.now(), Set.of("Tecnologia"), "noimage.png"
    	);
        
        manejadorEdicion.crear(
        	edicion, "E2025", LocalDateTime.now(), 
        	LocalDateTime.now(), "Montevideo", 
        	"Uruguay", "asistente", LocalDateTime.now(), "noimage.png"	
        );
        
        int idTipoRegistro = manejadorTipoRegistro.crear(
        	"VIP", "Las personas VIP.", 
        	new BigDecimal("467.5"), 1, 
        	edicion
        );
        
        manejadorUsuario.crearAsistente(
        	asistente1, asistente1, 
        	"nico@mail.com", "contr", "Dominguez", 
        	LocalDate.of(2004, Month.DECEMBER, 12), -1, "noimage.png");
        
        manejadorUsuario.crearAsistente(
            asistente2, asistente2, 
        	"sol@mail.com", "contr","Fernandez", 
        	LocalDate.of(2004, Month.DECEMBER, 12), -1, "noimage.png");

        // Saturar cupo
        controladorEvento.AltaRegistroAEvento(asistente1, edicion, idTipoRegistro, LocalDateTime.now(), new BigDecimal("467.5"));

        assertThrows(NoHayCuposTipoRegistroException.class,
            () -> controladorEvento.AltaRegistroAEvento(asistente2, edicion, idTipoRegistro, LocalDateTime.now(), new BigDecimal("467.5")));
    }

    @Test
    void testAltaRegistroAsistenteDuplicado() throws Exception {
        String edicion = "Edicion2025";
        String asistente1 = "nico123";
        
        manejadorUsuario.crearOrganizador(
        	"asistente", "Asistente", 
        	"asis@tente.com",  "contr", "desc", 
        	"web.com", "noimage.png"
        );

        manejadorEvento.Crear(
    		"Evento2025", "Un evento que sucede en 2025.",
    		"E", LocalDate.now(), Set.of("Tecnologia"), "noimage.png"
    	);
        
        manejadorEdicion.crear(
        	edicion, "E2025", LocalDateTime.now(), 
        	LocalDateTime.now(), "Montevideo", 
        	"Uruguay", "asistente", LocalDateTime.now(), "noimage.png"
        );
        
        int idTipoRegistro = manejadorTipoRegistro.crear(
        	"VIP", "Las personas VIP.", 
        	new BigDecimal("467.5"), 2, 
        	edicion
        );
        
        manejadorUsuario.crearAsistente(
        	asistente1, asistente1, 
        	"nico@mail.com", "contr", "Dominguez", 
        	LocalDate.of(2004, Month.DECEMBER, 12), -1, "noimage.png");

        // primera vez funciona
        controladorEvento.AltaRegistroAEvento(asistente1, edicion, idTipoRegistro, LocalDateTime.now(), new BigDecimal("467.5"));

        // segunda vez debería lanzar excepcion
        assertThrows(AsistenteYaEstaRegistradoException.class,
            () -> controladorEvento.AltaRegistroAEvento(asistente1, edicion, idTipoRegistro, LocalDateTime.now(), new BigDecimal("467.5")));
    }
    
    @Test
    void testGetDatosRegistroAEdicionDeEvento() {
        manejadorUsuario.crearOrganizador(
            	"asistente", "Asistente", 
            	"asis@tente.com", "contr", "desc", 
            	"web.com", "noimage.png"
            );

    	// Arrange
	    ManejadorEvento.getInstance().Crear("Evento1", "Desc", "E1", LocalDate.now(), Set.of("Tech"), "noimage.png");
	    ManejadorEdicion.getInstance().crear("Ed1", "SIG", LocalDateTime.now(), LocalDateTime.now().plusDays(1), "Montevideo", "UY", "asistente", LocalDateTime.now(), "noimage.png");
	    ManejadorTipoRegistro.getInstance().crear("VIP", "desc", BigDecimal.TEN, 100, "Ed1");
	    ManejadorUsuario.getInstance().crearAsistente("pepe", "Pepe", "pepe@mail.com", "contr", "Pérez", LocalDate.now(), 1, "noimage.png");

	    // Act
	    DTDatosRegistroAEdicionDeEvento datos = controladorEvento.GetDatosRegistroAEdicionDeEvento();

	    // Assert
	    assertTrue(datos.getEventos().containsKey("Evento1"));
	    assertTrue(datos.getEdiciones().containsKey("Ed1"));
	    assertTrue(datos.getTiposDeRegistro().size() == 1);
	    assertTrue(datos.getAsistentes().containsKey("pepe"));
	}
    
    @Test
    void testConsultaRegistroAEvento() {
        ManejadorUsuario.getInstance().crearAsistente(
            "pepe", "Pepe", "pepe@mail.com","contr", "Pérez",
            LocalDate.of(2000, 1, 1), 1, "noimage.png"
        );

        int tipoId = ManejadorTipoRegistro.getInstance().crear(
            "VIP", "Acceso completo", BigDecimal.TEN, 100, "Ed1"
        );

        ManejadorRegistro.getInstance().addRegistro(
            1, tipoId, "pepe", "Ed1", BigDecimal.TEN, LocalDateTime.now()
        );

        DTConsultaRegistroAEvento consulta = controladorEvento.ConsultaRegistroAEvento();

        Map<String, DTAsistente> asistentes = consulta.getUsuarios();
        Map<String, List<DTRegistro>> registros = consulta.getRegistros();
        Map<Integer, DTTipoRegistro> tipos = consulta.getTiposDeRegistro();

        assertTrue(asistentes.containsKey("pepe"), "El asistente 'pepe' debería estar en la consulta");
        assertEquals(1, registros.get("pepe").size(), "El asistente debería tener 1 registro");
        assertTrue(tipos.containsKey(tipoId), "El tipo de registro debería estar en la consulta");

        // Chequeo de consistencia interna
        DTRegistro reg = registros.get("pepe").get(0);
        assertEquals("Ed1", reg.getNombreEdicion());
        assertEquals(tipoId, reg.getIdTipoRegistro());
    }
}

