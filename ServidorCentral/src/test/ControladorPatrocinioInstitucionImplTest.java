package test;

import logica.ControladorPatrocinioInstitucionImpl;
import logica.ManejadorInstitucion;
import logica.ManejadorTipoRegistro;
import logica.TipoRegistro;
import datatypes.NivelPatrocinio;
import excepciones.CostoExcedidoException;
import excepciones.PatrocinioYaExiste;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ControladorPatrocinioInstitucionImplTest {

    private ControladorPatrocinioInstitucionImpl controlador;

    @BeforeEach
    void setup() {
        controlador = new ControladorPatrocinioInstitucionImpl();
        ManejadorInstitucion.getInstance().Obtener().clear();
        ManejadorInstitucion.getInstance().reiniciarContador();
    }

    @Test
    void testAltaInstitucion() {
        String nombre = "UDELAR_" + System.nanoTime();
        controlador.AltaInstitucion(nombre, "www.udelar.edu.uy", "Universidad de la Republica");

        assertEquals(1, ManejadorInstitucion.getInstance().Obtener().size());
        int idInstitucion = ManejadorInstitucion.getInstance().Obtener().keySet().iterator().next();
        assertTrue(ManejadorInstitucion.getInstance().Existe(idInstitucion));
    }

    @Test
    void testAltaPatrocinioExitoso() throws CostoExcedidoException, PatrocinioYaExiste {
        int idInstitucion = ManejadorInstitucion.getInstance()
                .Crear("UCU_" + System.nanoTime(), "www.ucu.edu.uy", "Universidad Catolica");

        String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
        ManejadorTipoRegistro.getInstance().crear(
                "General_" + System.nanoTime(),
                "Entrada general",
                new BigDecimal("50.0"),
                100,
                nombreEdicionTipo
        );
        TipoRegistro tr = ManejadorTipoRegistro.getInstance().get(1);
        int idTipoRegistro = tr.getId();

        controlador.AltaPatrocinio(
                nombreEdicionTipo,
                idInstitucion,
                NivelPatrocinio.PLATA,
                new BigDecimal("500"),
                idTipoRegistro,
                LocalDate.now(),
                1,
                "COD001_" + System.nanoTime()
        );
    }

    @Test
    void testAltaPatrocinioCostoExcedido() {
        int idInstitucion = ManejadorInstitucion.getInstance()
                .Crear("ORT_" + System.nanoTime(), "www.ort.edu.uy", "Universidad ORT");

        String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
        ManejadorTipoRegistro.getInstance().crear(
                "General_" + System.nanoTime(),
                "Entrada general",
                new BigDecimal("50.0"),
                100,
                nombreEdicionTipo
        );
        TipoRegistro tr = ManejadorTipoRegistro.getInstance().get(1);
        int idTipoRegistro = tr.getId();

        BigDecimal aportePequeno = new BigDecimal("10");

        assertThrows(CostoExcedidoException.class, () -> {
            controlador.AltaPatrocinio(
                    nombreEdicionTipo,
                    idInstitucion,
                    NivelPatrocinio.ORO,
                    aportePequeno,
                    idTipoRegistro,
                    LocalDate.now(),
                    1,
                    "COD002_" + System.nanoTime()
            );
        });
    }

    @Test
    void testAltaPatrocinioDuplicado() throws CostoExcedidoException, PatrocinioYaExiste {
        int idInstitucion = ManejadorInstitucion.getInstance()
                .Crear("FING_" + System.nanoTime(), "www.fing.edu.uy", "Facultad de Ingenieria");

        String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
        ManejadorTipoRegistro.getInstance().crear(
                "General_" + System.nanoTime(),
                "Entrada general",
                new BigDecimal("50.0"),
                100,
                nombreEdicionTipo
        );
        TipoRegistro tr = ManejadorTipoRegistro.getInstance().get(1);
        int idTipoRegistro = tr.getId();

        String nombreEdicionPatrocinio = "EdicionPatrocinio_" + System.nanoTime();

        controlador.AltaPatrocinio(
                nombreEdicionPatrocinio,
                idInstitucion,
                NivelPatrocinio.ORO,
                new BigDecimal("500"),
                idTipoRegistro,
                LocalDate.now(),
                1,
                "COD003_" + System.nanoTime()
        );

        assertThrows(PatrocinioYaExiste.class, () -> {
            controlador.AltaPatrocinio(
                    nombreEdicionPatrocinio,
                    idInstitucion,
                    NivelPatrocinio.ORO,
                    new BigDecimal("500"),
                    idTipoRegistro,
                    LocalDate.now(),
                    1,
                    "COD004_" + System.nanoTime()
            );
        });
    }
}
