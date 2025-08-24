package test;

import logica.Edicion;
import logica.ManejadorTipoRegistro;
import logica.TipoRegistro;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EdicionTest {

    @Test
    void testConstructorYGetters() {
        LocalDateTime inicio = LocalDateTime.of(2025, 5, 10, 9, 0);
        LocalDateTime fin    = LocalDateTime.of(2025, 5, 12, 18, 0);

        var ed = new Edicion("Jornadas 2025", "J25", inicio, fin, "Montevideo", "Uruguay");

        assertEquals("Jornadas 2025", ed.getNombre());
        assertEquals("J25", ed.getSigla());
        assertEquals(inicio, ed.getInicio());
        assertEquals(fin, ed.getFin());
        assertEquals("Montevideo", ed.getCiudad());
        assertEquals("Uruguay", ed.getPais());
    }

    @Test
    void testSetters() {
        LocalDateTime inicio = LocalDateTime.of(2025, 6, 1, 9, 0);
        LocalDateTime fin    = LocalDateTime.of(2025, 6, 3, 18, 0);

        var ed = new Edicion("Original", "O25", inicio, fin, "Ciudad A", "Pais A");

        ed.setNombre("Nueva");
        ed.setSigla("N25");
        ed.setInicio(inicio.plusDays(1));
        ed.setFin(fin.plusDays(1));
        ed.setCiudad("Ciudad B");
        ed.setPais("Pais B");

        assertEquals("Nueva", ed.getNombre());
        assertEquals("N25", ed.getSigla());
        assertEquals(inicio.plusDays(1), ed.getInicio());
        assertEquals(fin.plusDays(1), ed.getFin());
        assertEquals("Ciudad B", ed.getCiudad());
        assertEquals("Pais B", ed.getPais());
    }

    @Test
    void testToString() {
        var ed = new Edicion(
                "Conf 2025", "C25",
                LocalDateTime.now(), LocalDateTime.now().plusDays(2),
                "MVD", "UY"
        );

        String s = ed.toString();
        assertTrue(s.contains("Edicion"));
        assertTrue(s.contains("Conf 2025"));
        assertTrue(s.contains("tipos:0"));
    }


    @Test
    void testIDs() {
        var ed = new Edicion(
                "Evento X", "X1",
                LocalDateTime.now(), LocalDateTime.now().plusDays(1),
                "Ciudad", "Pais"
        );

        assertTrue(ed.agregarTipoRegistroId(10));
        assertTrue(ed.agregarTipoRegistroId(20));
        assertFalse(ed.agregarTipoRegistroId(20)); // set no duplica
        assertTrue(ed.quitarTipoRegistroId(20));
        assertFalse(ed.getTiposRegistroIds().contains(20));
    }

    @Test
    void testGetTiposRegistroIdsValidos() {
        var mt = ManejadorTipoRegistro.getInstance();

        var ed = new Edicion(
                "Jornadas", "J25",
                LocalDateTime.now(), LocalDateTime.now().plusDays(2),
                "Montevideo", "Uruguay"
        );

        var trG = new TipoRegistro("General", "Acceso", new BigDecimal("1000.00"), 200, "Jornadas");
        mt.agregar(trG);
        var trE = new TipoRegistro("Estudiante", "Desc", new BigDecimal("500.50"), 120, "Jornadas");
        mt.agregar(trE);

        assertTrue(ed.agregarTipoRegistroId(trG.getId()));
        assertTrue(ed.agregarTipoRegistroId(trE.getId()));

        List<TipoRegistro> lista = ed.getTiposRegistro();
        assertEquals(2, lista.size());
        assertTrue(lista.contains(trG));
        assertTrue(lista.contains(trE));

        assertTrue(ed.quitarTipoRegistroId(trE.getId()));
        assertEquals(1, ed.getTiposRegistro().size());
    }
}