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
        String asistente2 = "maria456";
        int idTipo = 1;

        // cupo = 1
        DTTipoRegistro tipo = new DTTipoRegistro(idTipo, "VIP", 1, 500.0);
        manejadorTipoRegistro.add(tipo);

        ClaseQueContieneElMetodo sut = new ClaseQueContieneElMetodo();

        // registro al primer asistente (llena el cupo)
        sut.AltaRegistroAEvento(asistente1, edicion, idTipo);

        // segundo debería fallar
        assertThrows(NoHayCuposTipoRegistroException.class,
            () -> sut.AltaRegistroAEvento(asistente2, edicion, idTipo));
    }

    @Test
    void testAltaRegistroAsistenteDuplicado() throws Exception {
        String edicion = "Edicion2025";
        String asistente = "nico123";
        int idTipo = 1;

        DTTipoRegistro tipo = new DTTipoRegistro(idTipo, "VIP", 10, 500.0);
        manejadorTipoRegistro.add(tipo);

        ClaseQueContieneElMetodo sut = new ClaseQueContieneElMetodo();

        // primera vez funciona
        sut.AltaRegistroAEvento(asistente, edicion, idTipo);

        // segunda vez debería lanzar excepción
        assertThrows(AsistenteYaEstaRegistradoException.class,
            () -> sut.AltaRegistroAEvento(asistente, edicion, idTipo));
    }
}

