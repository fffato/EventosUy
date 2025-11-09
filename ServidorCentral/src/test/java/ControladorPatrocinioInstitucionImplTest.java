package test.java;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import datatypes.DTEdicion;
import datatypes.DTInstitucion;
import datatypes.DTPatrocinio;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEvento;
import datatypes.NivelPatrocinio;
import excepciones.CostoExcedidoException;
import excepciones.InstitucionYaExisteExcepcion;
import excepciones.PatrocinioYaExiste;
import logica.ControladorPatrocinioInstitucionImpl;
import logica.ManejadorEdicion;
import logica.ManejadorEvento;
import logica.ManejadorInstitucion;
import logica.ManejadorPatrocinio;
import logica.ManejadorTipoRegistro;

class ControladorPatrocinioInstitucionImplTest {

    private ControladorPatrocinioInstitucionImpl ctrl;
    
    private String evento;

    // Helpers
    private int crearInstitucion(String nombre) {
        return ManejadorInstitucion.getInstance().crear(nombre, "web", "desc", "img");
    }

    private int crearTipoRegistro(String nombreEdicion, String nom, BigDecimal costo, int cupo) {
        return ManejadorTipoRegistro.getInstance().crear(nom, "desc", costo, cupo, nombreEdicion);
    }

    private void crearEdicion(String nombre, String evento) {
        // La existencia de la edición alcanza
        ManejadorEdicion.getInstance().crear(
                nombre, /*sigla*/ "SIG",
                LocalDateTime.now().plusDays(10),
                LocalDateTime.now().plusDays(12),
                "MVD", "UY", "org1",
                LocalDateTime.now(),
                "img", "urlVideo", evento
        );
    }

    @BeforeEach
    void resetearSingletons() {
        // LIMPIEZAS necesarias entre tests
        ManejadorInstitucion.getInstance().reset();     // borra instituciones
        ManejadorInstitucion.getInstance().reiniciarContador(); // vuelve a 1
        ManejadorTipoRegistro.getInstance().reset();    // borra tipos
        ManejadorTipoRegistro.getInstance().clear();    // (por si tu reset no limpia IDs)
        ManejadorPatrocinio.getInstance().clear();      // borra patrocinios
        ManejadorEdicion.getInstance().clear();         // borra ediciones
        ManejadorEvento.getInstance().clear();
        // (No necesitamos ManejadorEvento/Categoria/Usuario/Registro para estos tests)
        ctrl = new ControladorPatrocinioInstitucionImpl();
        ManejadorEvento.getInstance().crear("ev", "desc", "E", LocalDate.now(), Set.of("img"), "img", EstadoEvento.ENCURSO);
        this.evento = "ev";
    }

    @Nested
    class AltaInstitucionTests {

        @Test
        @DisplayName("altaInstitucion: OK crea una institución nueva")
        void altaInstitucionOk() throws Exception {
            ctrl.altaInstitucion("Intendencia", "web", "desc", "img");
            List<DTInstitucion> insts = ctrl.obtenerInstituciones();
            assertEquals(1, insts.size());
            assertEquals("Intendencia", insts.get(0).getNombre());
        }

        @Test
        @DisplayName("altaInstitucion: nombre duplicado lanza InstitucionYaExisteExcepcion")
        void altaInstitucion_duplicada() throws Exception {
            ctrl.altaInstitucion("UTE", "w", "d", "i");
            assertThrows(InstitucionYaExisteExcepcion.class,
                    () -> ctrl.altaInstitucion("UTE", "w2", "d2", "i2"));
        }
    }

    @Nested
    class AltaPatrocinioTests {

        @Test
        @DisplayName("altaPatrocinio: OK con límites válidos (costo entradas ≤ 20% del aporte)")
        void altaPatrocinio_ok() throws Exception {
            int idInst = crearInstitucion("Antel");
            String ed = "EDEV01";
            crearEdicion(ed, evento);
            // 20% de 10000 = 2000.  costo tipo = 500 ⇒ con 4 entradas = 2000 (válido)
            int idTipo = crearTipoRegistro(ed, "General", new BigDecimal("500"), 100);

            ctrl.altaPatrocinio(ed, idInst, NivelPatrocinio.ORO, new BigDecimal("10000"),
                    idTipo, LocalDate.now(), 4, "CODE-1", "Antel");

            List<DTPatrocinio> todos = ctrl.obtenerPatrocinios();
            assertEquals(1, todos.size());
            DTPatrocinio p = todos.get(0);
            assertEquals("CODE-1", p.getCodigoPromocional());
            assertEquals(ed, p.getNombreEdicion());
            assertEquals(idInst, p.getIdInstitucion());
        }

        @Test
        @DisplayName("altaPatrocinio: aporte ≤ 0 lanza IllegalArgumentException")
        void altaPatrocinio_aporteCero() {
            int idInst = crearInstitucion("MIEM");
            String ed = "EDEV02";
            crearEdicion(ed, evento);
            int idTipo = crearTipoRegistro(ed, "VIP", new BigDecimal("100"), 50);

            assertThrows(IllegalArgumentException.class, () ->
                    ctrl.altaPatrocinio(ed, idInst, NivelPatrocinio.PLATA, BigDecimal.ZERO,
                            idTipo, LocalDate.now(), 1, "CODE-0", "MIEM"));
        }

        @Test
        @DisplayName("altaPatrocinio: código de patrocinio repetido lanza IllegalArgumentException")
        void altaPatrocinioCodigoRepetido() throws Exception {
            int idInst = crearInstitucion("BSE");
            String ed = "EDEV03";
            crearEdicion(ed, evento);
            int idTipo = crearTipoRegistro(ed, "General", new BigDecimal("1000"), 100);

            ctrl.altaPatrocinio(ed, idInst, NivelPatrocinio.BRONCE, new BigDecimal("10000"),
                    idTipo, LocalDate.now(), 1, "UNICO", "BSE");

            // mismo código en otro patrocinio (aunque sea otra institución/edición) debería fallar
            int idInst2 = crearInstitucion("BROU");
            crearEdicion("EDEV04", evento);
            int idTipo2 = crearTipoRegistro("EDEV04", "General", new BigDecimal("1000"), 100);

            assertThrows(IllegalArgumentException.class, () ->
                    ctrl.altaPatrocinio("EDEV04", idInst2, NivelPatrocinio.BRONCE, new BigDecimal("10000"),
                            idTipo2, LocalDate.now(), 1, "UNICO", "BROU"));
        }

        @Test
        @DisplayName("altaPatrocinio: tipo inexistente lanza IllegalArgumentException")
        void altaPatrocinioTipoInexistente() {
            int idInst = crearInstitucion("CUTCSA");
            String ed = "EDEV05";
            crearEdicion(ed, evento);

            assertThrows(IllegalArgumentException.class, () ->
                    ctrl.altaPatrocinio(ed, idInst, NivelPatrocinio.PLATA, new BigDecimal("10000"),
                            /*idTipo*/ 9999, LocalDate.now(), 1, "X", "CUTCSA"));
        }

        @Test
        @DisplayName("altaPatrocinio: costo de entradas supera 20% → CostoExcedidoException")
        void altaPatrocinio_costoExcede20() {
            int idInst = crearInstitucion("ANCAP");
            String ed = "EDEV06";
            crearEdicion(ed, evento);
            // 20% de 1000 = 200. tipo = 60 ⇒ 4 entradas = 240 > 200 ⇒ debe fallar
            int idTipo = crearTipoRegistro(ed, "Estudiante", new BigDecimal("60"), 100);

            assertThrows(CostoExcedidoException.class, () ->
                    ctrl.altaPatrocinio(ed, idInst, NivelPatrocinio.ORO, new BigDecimal("1000"),
                            idTipo, LocalDate.now(), 4, "ANCAP-1", "ANCAP"));
        }

        @Test
        @DisplayName("altaPatrocinio: misma institución + edición repetidos → PatrocinioYaExiste")
        void altaPatrocinio_duplicadoMismaInstitucionYEdicion() throws Exception {
            int idInst = crearInstitucion("UTE");
            String ed = "EDEV07";
            crearEdicion(ed, evento);
            int idTipo = crearTipoRegistro(ed, "General", new BigDecimal("100"), 100);

            ctrl.altaPatrocinio(ed, idInst, NivelPatrocinio.PLATA, new BigDecimal("2000"),
                    idTipo, LocalDate.now(), 1, "UTE-1", "UTE");

            assertThrows(PatrocinioYaExiste.class, () ->
                    ctrl.altaPatrocinio(ed, idInst, NivelPatrocinio.ORO, new BigDecimal("5000"),
                            idTipo, LocalDate.now(), 1, "UTE-2", "UTE"));
        }
    }

    @Nested
    class QueryTests {

        @Test
        @DisplayName("obtenerDetalles devuelve el patrocinio buscado por (institución, edición)")
        void obtenerDetalles_ok() throws Exception {
            int idInst = crearInstitucion("Antel");
            String ed = "EDEV08";
            crearEdicion(ed, evento);
            int idTipo = crearTipoRegistro(ed, "General", new BigDecimal("100"), 10);

            ctrl.altaPatrocinio(ed, idInst, NivelPatrocinio.BRONCE, new BigDecimal("2000"),
                    idTipo, LocalDate.now(), 1, "A-DET", "Antel");

            DTPatrocinio p = ctrl.obtenerDetalles(idInst, ed);
            assertNotNull(p);
            assertEquals("A-DET", p.getCodigoPromocional());
        }

        @Test
        @DisplayName("obtenerPatrocinioPorId: ok y error cuando no existe")
        void obtenerPatrocinioPorId_okYError() throws Exception {
            int idInst = crearInstitucion("BROU");
            String ed = "EDEV09";
            crearEdicion(ed, evento);
            int idTipo = crearTipoRegistro(ed, "General", new BigDecimal("100"), 10);

            ctrl.altaPatrocinio(ed, idInst, NivelPatrocinio.BRONCE, new BigDecimal("2000"),
                    idTipo, LocalDate.now(), 1, "B-ID", "BROU");

            // Tomo el ID con la API pública (por código)
            int id = ctrl.obtenerIdPatrocinioPorCodigoPromocional("B-ID");
            DTPatrocinio ok = ctrl.obtenerPatrocinioPorId(id);
            assertEquals("B-ID", ok.getCodigoPromocional());

            assertThrows(IllegalArgumentException.class, () -> ctrl.obtenerPatrocinioPorId(999999));
        }

        @Test
        @DisplayName("obtenerPatrocinioPorInstitucionEvento: lanza cuando no existe la relación")
        void obtenerPatrocinioPorInstitucionEvento_error() {
            int idInst = crearInstitucion("MIEM");
            String ed = "EDEV10";
            crearEdicion(ed, evento);

            assertThrows(IllegalArgumentException.class,
                    () -> ctrl.obtenerPatrocinioPorInstitucionEvento(idInst, ed));
        }

        @Test
        @DisplayName("obtenerIdPatrocinioPorCodigoPromocional: ok y error por inexistente/vacío")
        void obtenerIdPorCodigo_okYErrores() throws Exception {
            int idInst = crearInstitucion("CUTCSA");
            String ed = "EDEV11";
            crearEdicion(ed, evento);
            int idTipo = crearTipoRegistro(ed, "General", new BigDecimal("100"), 10);

            ctrl.altaPatrocinio(ed, idInst, NivelPatrocinio.PLATA, new BigDecimal("2000"),
                    idTipo, LocalDate.now(), 1, "CCC-1", "CUTCSA");

            int id = ctrl.obtenerIdPatrocinioPorCodigoPromocional("  ccc-1 "); // case-insensitive + trim
            assertTrue(id > 0);

            assertThrows(IllegalArgumentException.class,
                    () -> ctrl.obtenerIdPatrocinioPorCodigoPromocional(""));
            assertThrows(IllegalArgumentException.class,
                    () -> ctrl.obtenerIdPatrocinioPorCodigoPromocional("NO-EXISTE"));
        }
    }

    @Test
    @DisplayName("obtenerTiposRegistro: devuelve la lista de TR creados (vía manejador)")
    void obtenerTiposRegistro_ok() {
        crearEdicion("EDEV12", evento);
        int id1 = crearTipoRegistro("EDEV12", "Gen", new BigDecimal("50"), 100);
        int id2 = crearTipoRegistro("EDEV12", "VIP", new BigDecimal("100"), 50);

        List<DTTipoRegistro> tipos = ctrl.obtenerTiposRegistro();
        assertEquals(2, tipos.size());
        assertTrue(tipos.stream().anyMatch(t -> t.getId() == id1));
        assertTrue(tipos.stream().anyMatch(t -> t.getId() == id2));
    }

    @Test
    @DisplayName("obtenerDTEdicion: devuelve la edición creada en el manejador")
    void obtenerDTEdicion_ok() {
        crearEdicion("EDEV13", evento);
        DTEdicion dt = ctrl.obtenerDTEdicion("EDEV13");
        assertNotNull(dt);
        assertEquals("EDEV13", dt.getNombre());
    }
}
