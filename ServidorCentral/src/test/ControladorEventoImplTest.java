package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

public class AltaRegistroAEventoTest {

    private ManejadorTipoRegistro manejadorTipoRegistro;
    private ManejadorRegistro manejadorRegistro;

    @BeforeEach
    void setUp() {
        manejadorTipoRegistro = ManejadorTipoRegistro.getInstance();
        manejadorRegistro = ManejadorRegistro.getInstance();

        manejadorTipoRegistro.clear();
        manejadorRegistro.clear();
    }

    @Test
    void testAltaRegistroExitoso() throws Exception {
        String edicion = "Edicion2025";
        String asistente = "nico123";
        int idTipo = 1;

        DTTipoRegistro tipo = new DTTipoRegistro(idTipo, "VIP", 100, 500.0);
        manejadorTipoRegistro.add(tipo);

        // act
        ClaseQueContieneElMetodo sut = new ClaseQueContieneElMetodo();
        sut.AltaRegistroAEvento(asistente, edicion, idTipo);

        // assert
        boolean registrado = manejadorRegistro.estaRegistradoAsistenteAEdicion(edicion, asistente);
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

