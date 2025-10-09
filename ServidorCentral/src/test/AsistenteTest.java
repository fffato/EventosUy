package test;

import datatypes.DTAsistente;
import datatypes.DTRegistro;
import logica.Asistente;
import logica.ManejadorRegistro;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AsistenteTest {
    private Asistente asistente;
    private ManejadorRegistro manejador;
    @BeforeEach 
    public void setUp() {
        asistente = new Asistente("nick123","Juan","juan@test.com","hssjd2","Pérez",LocalDate.of(1990, 5, 15),42, "noimage.png");
        manejador = ManejadorRegistro.getInstance();
        manejador.clear(); 
    }
    @Test
    public void testConstructorAndGetters() {
        assertEquals("nick123", asistente.getNickname());
        assertEquals("Juan", asistente.getNombre());
        assertEquals("juan@test.com", asistente.getMail());
        assertEquals("Pérez", asistente.getApellido());
        assertEquals(LocalDate.of(1990, 5, 15), asistente.getFechaNac());
        assertEquals(42, asistente.getIdInstitucion());
    }
    @Test
    public void testSetters() {
        asistente.setApellido("Gómez");
        asistente.setFechaNac(LocalDate.of(2000, 1, 1));
        asistente.setIdInstitucion(99);

        assertEquals("Gómez", asistente.getApellido());
        assertEquals(LocalDate.of(2000, 1, 1), asistente.getFechaNac());
        assertEquals(99, asistente.getIdInstitucion());
    }
       
    @Test
    public void testGetRegistrosAndIdsRegistros() {
        // Uso el addRegistro real de tu ManejadorRegistro
        int id1 = manejador.addRegistro(
                10, 100, "nick123", "Edicion1",
                new BigDecimal("150.50"), LocalDateTime.now()
        );

        int id2 = manejador.addRegistro(
                20, 200, "nick123", "Edicion2",
                new BigDecimal("200.00"), LocalDateTime.now()
        );

        List<DTRegistro> registros = asistente.getRegistros();
        assertEquals(2, registros.size());

        List<Integer> ids = asistente.getIdsRegistros();
        assertEquals(Arrays.asList(id1, id2), ids);
    }
    @Test
    public void testGetDT() {
        DTAsistente dto = asistente.getDT();
        assertEquals("nick123", dto.getNickname());
        assertEquals("Juan", dto.getNombre());
        assertEquals("juan@test.com", dto.getMail());
        assertEquals("Pérez", dto.getApellido());
        assertEquals(LocalDate.of(1990, 5, 15), dto.getFechaNac());
        assertEquals(42, dto.getIdInstitucion());
        assertEquals(Collections.emptyList(), dto.getRegistros());
    }
}

