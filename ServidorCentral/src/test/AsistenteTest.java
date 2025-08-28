package test;

import logica.Asistente;
import logica.ManejadorRegistro;
import logica.Registro;
import datatypes.DTAsistente;
import datatypes.DTRegistro;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Arrays;

class AsistenteTest {

    private Asistente asistente;

    @BeforeEach
    void setUp() {
        asistente = new Asistente("asistente1", "Rocio", "ro@gmail.com", "Garcia", LocalDate.of(2004, 1, 8), 10);
        ManejadorRegistro.getInstance().reset(); 
    }

    @Test
    void testConstructorYGettersSetters() {
        // Getters
        assertEquals("asistente1", asistente.getNickname());
        assertEquals("Rocio", asistente.getNombre());
        assertEquals("ro@gmail.com", asistente.getMail());
        assertEquals("Garcia", asistente.getApellido());
        assertEquals(LocalDate.of(2004, 1, 8), asistente.getFechaNac());
        assertEquals(10, asistente.getIdInstitucion());

        // Setters
        asistente.setApellido("Pereyra");
        assertEquals("Pereyra", asistente.getApellido());

        asistente.setFechaNac(LocalDate.of(2005, 1, 8));
        assertEquals(LocalDate.of(2005, 1, 8), asistente.getFechaNac());

        asistente.setIdInstitucion(29);
        assertEquals(29, asistente.getIdInstitucion());
    }

    @Test
    void testGetDT() {
        DTAsistente dt = asistente.getDT();
        assertEquals("asistente1", dt.getNickname());
        assertEquals("Rocio", dt.getNombre());
        assertEquals("ro@gmail.com", dt.getMail());
        assertEquals("Garcia", dt.getApellido());
        assertEquals(LocalDate.of(2004, 1, 8), dt.getFechaNac());
        assertEquals(10, dt.getIdInstitucion());
        assertTrue(dt.getRegistros().isEmpty());
    }

    @Test
    void testRegistrosYIds() {
        ManejadorRegistro manejador = ManejadorRegistro.getInstance();

        // Agregar registros
        int id1 = manejador.addRegistro(
                100, 1, asistente.getNickname(), "Edicion1",
                BigDecimal.valueOf(150.0), LocalDateTime.of(2023, 1, 1, 10, 0)
        );

        int id2 = manejador.addRegistro(
                101, 2, asistente.getNickname(), "Edicion2",
                BigDecimal.valueOf(200.0), LocalDateTime.of(2023, 2, 2, 15, 30)
        );

        List<DTRegistro> registros = asistente.getRegistros();
        assertEquals(2, registros.size());

        // Validar IDs
        List<Integer> ids = asistente.getIdsRegistros();
        assertEquals(Arrays.asList(id1, id2), ids);

        // Validar contenido
        DTRegistro r1 = registros.stream().filter(r -> r.getId() == id1).findFirst().orElse(null);
        assertNotNull(r1);
        assertEquals("Edicion1", r1.getNombreEdicion());
        assertEquals(asistente.getNickname(), r1.getNicknameAsistente());

        DTRegistro r2 = registros.stream().filter(r -> r.getId() == id2).findFirst().orElse(null);
        assertNotNull(r2);
        assertEquals("Edicion2", r2.getNombreEdicion());
        assertEquals(asistente.getNickname(), r2.getNicknameAsistente());
    }
}