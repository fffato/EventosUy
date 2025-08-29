package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTAsistente;
import datatypes.DTConsultaRegistroAEvento;
import datatypes.DTDatosRegistroAEdicionDeEvento;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import excepciones.AsistenteYaEstaRegistradoException;
import excepciones.NoHayCuposTipoRegistroException;
import logica.ControladorEventoImpl;
import logica.ManejadorEdicion;
import logica.ManejadorEvento;
import logica.ManejadorRegistro;
import logica.ManejadorTipoRegistro;
import logica.ManejadorUsuario;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ControladorEventoImplTest {

    private ManejadorTipoRegistro manejadorTipoRegistro;
    private ManejadorRegistro manejadorRegistro;
    private ManejadorEvento manejadorEvento;
    private ManejadorEdicion manejadorEdicion;
    private ManejadorUsuario manejadorUsuario;
    private ControladorEventoImpl controladorEvento;
    
    public ControladorEventoImplTest() {
    	this.controladorEvento = new ControladorEventoImpl();
    }

    @BeforeEach
    void setUp() {
        this.manejadorTipoRegistro = ManejadorTipoRegistro.getInstance();
        this.manejadorRegistro = ManejadorRegistro.getInstance();
        this.manejadorEvento = ManejadorEvento.getInstance();
        this.manejadorEdicion = ManejadorEdicion.getInstance();
        this.manejadorUsuario = ManejadorUsuario.getInstance();
        
        manejadorTipoRegistro.clear();
        manejadorRegistro.clear();
        manejadorEvento.Clear();
        manejadorEdicion.clear();
    }

    @Test
    void testAltaRegistroExitoso() throws Exception {
        String edicion = "Edicion2025";
        String asistente = "nico123";

        manejadorEvento.Crear(
    		"Evento2025", "Un evento que sucede en 2025.",
    		"E", LocalDate.now(), Set.of("Tecnologia")
    	);
        
        manejadorEdicion.crear(
        	edicion, "E2025", LocalDateTime.now(), 
        	LocalDateTime.now(), "Montevideo", 
        	"Uruguay"
        );
        
        int idTipoRegistro = manejadorTipoRegistro.crear(
        	"VIP", "Las personas VIP.", 
        	new BigDecimal("467.5"), 3, 
        	edicion
        );
        
        manejadorUsuario.crearAsistente(
        	asistente, asistente, 
        	"nico@mail.com", "Dominguez", 
        	LocalDate.of(2004, Month.DECEMBER, 12), -1);

        controladorEvento.AltaRegistroAEvento(asistente, edicion, idTipoRegistro);
        
        boolean registrado = manejadorRegistro.estaRegistradoAsistenteAEdicion(asistente, edicion);
        assertTrue(registrado, "El asistente debería haber quedado registrado");
    }

    @Test
    void testAltaRegistroSinCupos() throws Exception {
        String edicion = "Edicion2025";
        String asistente1 = "nico123";
        String asistente2 = "sol12";

        manejadorEvento.Crear(
    		"Evento2025", "Un evento que sucede en 2025.",
    		"E", LocalDate.now(), Set.of("Tecnologia")
    	);
        
        manejadorEdicion.crear(
        	edicion, "E2025", LocalDateTime.now(), 
        	LocalDateTime.now(), "Montevideo", 
        	"Uruguay"
        );
        
        int idTipoRegistro = manejadorTipoRegistro.crear(
        	"VIP", "Las personas VIP.", 
        	new BigDecimal("467.5"), 1, 
        	edicion
        );
        
        manejadorUsuario.crearAsistente(
        	asistente1, asistente1, 
        	"nico@mail.com", "Dominguez", 
        	LocalDate.of(2004, Month.DECEMBER, 12), -1);
        
        manejadorUsuario.crearAsistente(
            asistente2, asistente2, 
        	"sol@mail.com", "Fernandez", 
        	LocalDate.of(2004, Month.DECEMBER, 12), -1);

        // Saturar cupo
        controladorEvento.AltaRegistroAEvento(asistente1, edicion, idTipoRegistro);

        assertThrows(NoHayCuposTipoRegistroException.class,
            () -> controladorEvento.AltaRegistroAEvento(asistente2, edicion, idTipoRegistro));
    }

    @Test
    void testAltaRegistroAsistenteDuplicado() throws Exception {
        String edicion = "Edicion2025";
        String asistente1 = "nico123";

        manejadorEvento.Crear(
    		"Evento2025", "Un evento que sucede en 2025.",
    		"E", LocalDate.now(), Set.of("Tecnologia")
    	);
        
        manejadorEdicion.crear(
        	edicion, "E2025", LocalDateTime.now(), 
        	LocalDateTime.now(), "Montevideo", 
        	"Uruguay"
        );
        
        int idTipoRegistro = manejadorTipoRegistro.crear(
        	"VIP", "Las personas VIP.", 
        	new BigDecimal("467.5"), 2, 
        	edicion
        );
        
        manejadorUsuario.crearAsistente(
        	asistente1, asistente1, 
        	"nico@mail.com", "Dominguez", 
        	LocalDate.of(2004, Month.DECEMBER, 12), -1);

        // primera vez funciona
        controladorEvento.AltaRegistroAEvento(asistente1, edicion, idTipoRegistro);

        // segunda vez debería lanzar excepcion
        assertThrows(AsistenteYaEstaRegistradoException.class,
            () -> controladorEvento.AltaRegistroAEvento(asistente1, edicion, idTipoRegistro));
    }
    
    @Test
    void testGetDatosRegistroAEdicionDeEvento() {
    	// Arrange
	    ManejadorEvento.getInstance().Crear("Evento1", "Desc", "E1", LocalDate.now(), Set.of("Tech"));
	    ManejadorEdicion.getInstance().crear("Ed1", "SIG", LocalDateTime.now(), LocalDateTime.now().plusDays(1), "Montevideo", "UY");
	    ManejadorTipoRegistro.getInstance().crear("VIP", "desc", BigDecimal.TEN, 100, "Ed1");
	    ManejadorUsuario.getInstance().crearAsistente("pepe", "Pepe", "pepe@mail.com", "Pérez", LocalDate.now(), 1);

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
            "pepe", "Pepe", "pepe@mail.com", "Pérez",
            LocalDate.of(2000, 1, 1), 1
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
