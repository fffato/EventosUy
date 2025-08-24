package test;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import logica.Registro;

import datatypes.DTRegistro;

import static org.junit.jupiter.api.Assertions.*;

class RegistroTest {

    @Test
    void testConstructorCompletoYGetters() {
        LocalDateTime fecha = LocalDateTime.of(2025, 8, 23, 15, 30);

        Registro r = new Registro(
                1,
                10,
                20,
                "asistente123",
                "Edicion2025",
                new BigDecimal("250.75"),
                fecha
        );

        assertEquals(1, r.getId());
        assertEquals(10, r.getIdPatrocinio());
        assertEquals(20, r.getIdTipoRegistro());
        assertEquals("asistente123", r.getNicknameAsistente());
        assertEquals("Edicion2025", r.getNombreEdicion());
        assertEquals(new BigDecimal("250.75"), r.getCosto());
        assertEquals(fecha, r.getFecha());
    }

    @Test
    void testSettersYGetters() {
        Registro r = new Registro();

        r.setIdPatrocinio(101);
        r.setIdTipoRegistro(202);
        r.setNicknameAsistente("tester");
        r.setNombreEdicion("EdicionTest");
        r.setCosto(new BigDecimal("99.99"));
        LocalDateTime fecha = LocalDateTime.of(2025, 1, 1, 12, 0);
        r.setFecha(fecha);

        assertEquals(101, r.getIdPatrocinio());
        assertEquals(202, r.getIdTipoRegistro());
        assertEquals("tester", r.getNicknameAsistente());
        assertEquals("EdicionTest", r.getNombreEdicion());
        assertEquals(new BigDecimal("99.99"), r.getCosto());
        assertEquals(fecha, r.getFecha());
    }

    @Test
    void testIdSoloTieneGetter() {
        Registro r = new Registro(5, 50, 60, "nick", "EdicionX",
                                  new BigDecimal("10.00"), LocalDateTime.now());
        assertEquals(5, r.getId());

        assertThrows(NoSuchMethodException.class,
                () -> Registro.class.getDeclaredMethod("setId", int.class));
    }
    
    @Test
    void testGetDTRegistro() {
    	LocalDateTime fecha = LocalDateTime.now();
    	Registro r = new Registro(5, 50, 60, "nick", "EdicionX",
                new BigDecimal("10.00"), fecha);
    	
    	DTRegistro dt = r.getDTRegistro();
    	assertEquals(5, dt.getId());
    	assertEquals(50, dt.getIdPatrocinio());
    	assertEquals(60, dt.getIdTipoRegistro());
    	assertEquals("nick", dt.getNicknameAsistente());
    	assertEquals("EdicionX", dt.getNombreEdicion());
    	assertEquals(new BigDecimal("10.00"), dt.getCosto());
    	assertEquals(fecha, dt.getFecha());
    }
}
