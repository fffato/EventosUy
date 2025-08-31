package test;

import logica.ControladorPatrocinioInstitucionImpl;
import logica.ManejadorEvento;
import logica.ManejadorInstitucion;
import logica.ManejadorTipoRegistro;
import logica.ManejadorPatrocinio;
import datatypes.NivelPatrocinio;
import datatypes.DTTipoRegistro;
import excepciones.CostoExcedidoException;
import excepciones.PatrocinioYaExiste;
import excepciones.InstitucionYaExisteExcepcion;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ControladorPatrocinioInstitucionImplTest {

    private ControladorPatrocinioInstitucionImpl controlador;

    @BeforeEach
    void setup() {
        controlador = new ControladorPatrocinioInstitucionImpl();
        ManejadorInstitucion.getInstance().Obtener().clear();
        ManejadorInstitucion.getInstance().reiniciarContador();
        ManejadorPatrocinio.getInstance().clear();
    }

    private int crearTipoRegistro(String nombreEdicion, BigDecimal costo) {
        ManejadorTipoRegistro.getInstance().crear(
                "General_" + System.nanoTime(),
                "Entrada general",
                costo,
                100,
                nombreEdicion
        );
        Map<Integer, DTTipoRegistro> todos = ManejadorTipoRegistro.getInstance().getTodos();
        return todos.keySet().stream().reduce((first, second) -> second).orElseThrow();
    }

    @Test
    void testAltaInstitucionExitosa() throws InstitucionYaExisteExcepcion {
        String nombre = "UDELAR_" + System.nanoTime();
        controlador.AltaInstitucion(nombre, "www.udelar.edu.uy", "Universidad de la Republica");

        assertEquals(1, ManejadorInstitucion.getInstance().Obtener().size());
        int idInstitucion = ManejadorInstitucion.getInstance().Obtener().keySet().iterator().next();
        assertTrue(ManejadorInstitucion.getInstance().Existe(idInstitucion));
    }

    @Test
    void testAltaInstitucionDuplicadaLanzaExcepcion() throws InstitucionYaExisteExcepcion {
        String nombre = "ORT_" + System.nanoTime();
        controlador.AltaInstitucion(nombre, "www.ort.edu.uy", "Universidad ORT");

        assertThrows(InstitucionYaExisteExcepcion.class, () -> {
            controlador.AltaInstitucion(nombre, "www.ort.edu.uy", "Universidad ORT");
        });
    }

    @Test
    void testAltaPatrocinioExitoso() throws CostoExcedidoException, PatrocinioYaExiste, InstitucionYaExisteExcepcion {
        String nombreInstitucion = "UCU_" + System.nanoTime();
        int idInstitucion = ManejadorInstitucion.getInstance()
                .Crear(nombreInstitucion, "www.ucu.edu.uy", "Universidad Catolica");

        String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
        int idTipoRegistro = crearTipoRegistro(nombreEdicionTipo, new BigDecimal("50.0"));

        controlador.AltaPatrocinio(
                nombreEdicionTipo,
                idInstitucion,
                NivelPatrocinio.PLATA,
                new BigDecimal("500"),
                idTipoRegistro,
                LocalDate.now(),
                1,
                "cod1" + System.nanoTime(),
                nombreInstitucion
        );
    }

    @Test
    void testAltaPatrocinioCostoExcedido() throws InstitucionYaExisteExcepcion {
        String nombreInstitucion = "ORT_" + System.nanoTime();
        int idInstitucion = ManejadorInstitucion.getInstance()
                .Crear(nombreInstitucion, "www.ort.edu.uy", "Universidad ORT");

        String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
        int idTipoRegistro = crearTipoRegistro(nombreEdicionTipo, new BigDecimal("100.0"));

        BigDecimal aportePequeno = new BigDecimal("100");

        assertThrows(CostoExcedidoException.class, () -> {
            controlador.AltaPatrocinio(
                    nombreEdicionTipo,
                    idInstitucion,
                    NivelPatrocinio.ORO,
                    aportePequeno,
                    idTipoRegistro,
                    LocalDate.now(),
                    5,
                    "cod2" + System.nanoTime(),
                    nombreInstitucion
            );
        });
    }

    @Test
    void testAltaPatrocinioDuplicado() throws CostoExcedidoException, PatrocinioYaExiste, InstitucionYaExisteExcepcion {
        String nombreInstitucion = "FING_" + System.nanoTime();
        int idInstitucion = ManejadorInstitucion.getInstance()
                .Crear(nombreInstitucion, "www.fing.edu.uy", "Facultad de Ingenieria");

        String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
        int idTipoRegistro = crearTipoRegistro(nombreEdicionTipo, new BigDecimal("50.0"));

        String nombreEdicionPatrocinio = "EdicionPatrocinio_" + System.nanoTime();

        controlador.AltaPatrocinio(
                nombreEdicionPatrocinio,
                idInstitucion,
                NivelPatrocinio.ORO,
                new BigDecimal("500"),
                idTipoRegistro,
                LocalDate.now(),
                1,
                "cod3" + System.nanoTime(),
                nombreInstitucion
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
                    "cod4" + System.nanoTime(),
                    nombreInstitucion
            );
        });
    }

    @Test
    void testObtenerDetalles() throws CostoExcedidoException, PatrocinioYaExiste, InstitucionYaExisteExcepcion {
        String nombreInstitucion = "FING_" + System.nanoTime();
        int idInstitucion = ManejadorInstitucion.getInstance()
                .Crear(nombreInstitucion, "www.fing.edu.uy", "Facultad de Ingenieria");

        String nombreEdicionTipo = "Edicion2025_" + System.nanoTime();
        int idTipoRegistro = crearTipoRegistro(nombreEdicionTipo, new BigDecimal("50.0"));

        String nombreEdicionPatrocinio = "EdicionPatrocinio_" + System.nanoTime();

        controlador.AltaPatrocinio(
                nombreEdicionPatrocinio,
                idInstitucion,
                NivelPatrocinio.ORO,
                new BigDecimal("500"),
                idTipoRegistro,
                LocalDate.now(),
                1,
                "cod5" + System.nanoTime(),
                nombreInstitucion
        );

        // Caso exitoso, existe el patrocinio
        var dtp = controlador.ObtenerDetalles(idInstitucion, nombreEdicionPatrocinio);
        assertNotNull(dtp);
        assertEquals(idInstitucion, dtp.getIdInstitucion());
        assertEquals(nombreEdicionPatrocinio, dtp.getNombreEdicion());

        // Caso null, patrocinio no existe
        var dtpInexistente = controlador.ObtenerDetalles(idInstitucion, "NombreInexistente");
        assertNull(dtpInexistente);
    }

    @Test
    void testObtenerInstituciones() throws InstitucionYaExisteExcepcion {
        controlador.AltaInstitucion("UDELAR", "www.udelar.edu.uy", "Universidad de la Republica");
        controlador.AltaInstitucion("ORT", "www.ort.edu.uy", "Universidad ORT");

        var instituciones = controlador.obtenerInstituciones();
        assertEquals(2, instituciones.size());
        assertTrue(instituciones.stream().anyMatch(i -> i.getNombre().equals("UDELAR")));
        assertTrue(instituciones.stream().anyMatch(i -> i.getNombre().equals("ORT")));
    }

    @Test
    void testObtenerTiposRegistro() {
        String nombreEdicion = "Edicion2025";
        int idTipo1 = crearTipoRegistro(nombreEdicion, new BigDecimal("50.0"));
        int idTipo2 = crearTipoRegistro(nombreEdicion, new BigDecimal("100.0"));

        var tipos = controlador.obtenerTiposRegistro();
        assertTrue(tipos.stream().anyMatch(t -> t.getId() == idTipo1));
        assertTrue(tipos.stream().anyMatch(t -> t.getId() == idTipo2));
    }
    @Test
    void testListarEventosYEdiciones() throws InstitucionYaExisteExcepcion {
        ManejadorEvento me = ManejadorEvento.getInstance();
        me.Clear();
        me.Crear("Evento1", "Desc1", "SIG1", java.time.LocalDate.now(), java.util.Set.of("Cat1"));
        me.AgregarEdicionAEvento("Evento1", "EdicionA");
        me.AgregarEdicionAEvento("Evento1", "EdicionB");

        me.Crear("Evento2", "Desc2", "SIG2", java.time.LocalDate.now(), java.util.Set.of("Cat2"));
        me.AgregarEdicionAEvento("Evento2", "EdicionX");

        Map<String, java.util.List<String>> eventosYEdiciones = controlador.listarEventosYEdiciones();

        
        assertTrue(eventosYEdiciones.containsKey("Evento1"));
        assertTrue(eventosYEdiciones.containsKey("Evento2"));
        assertEquals(2, eventosYEdiciones.get("Evento1").size());
        assertTrue(eventosYEdiciones.get("Evento1").contains("EdicionA"));
        assertTrue(eventosYEdiciones.get("Evento1").contains("EdicionB"));

        assertEquals(1, eventosYEdiciones.get("Evento2").size());
        assertTrue(eventosYEdiciones.get("Evento2").contains("EdicionX"));
    }
    @Test
    void testObtenerTiposRegistroPorEdicion() {
        String edicion1 = "Edicion2025_A";
        String edicion2 = "Edicion2025_B";

        int idTipo1 = crearTipoRegistro(edicion1, new BigDecimal("50.0"));
        int idTipo2 = crearTipoRegistro(edicion1, new BigDecimal("100.0"));
        int idTipo3 = crearTipoRegistro(edicion2, new BigDecimal("200.0"));

        var listaEdicion1 = controlador.obtenerTiposRegistroPorEdicion(edicion1);
        assertEquals(2, listaEdicion1.size());
        assertTrue(listaEdicion1.stream().anyMatch(t -> t.getId() == idTipo1));
        assertTrue(listaEdicion1.stream().anyMatch(t -> t.getId() == idTipo2));

        var listaEdicion2 = controlador.obtenerTiposRegistroPorEdicion(edicion2);
        assertEquals(1, listaEdicion2.size());
        assertEquals(idTipo3, listaEdicion2.get(0).getId());

        var listaInexistente = controlador.obtenerTiposRegistroPorEdicion("NoExiste");
        assertTrue(listaInexistente.isEmpty());
    }

}
