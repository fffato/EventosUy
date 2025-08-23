package test;

import logica.ManejadorRegistro;
import logica.Registro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ManejadorRegistroTest {

    private ManejadorRegistro manejador;

    @BeforeEach
    public void setUp() {
        manejador = ManejadorRegistro.getInstance();
        manejador.clear();
    }

    private Registro crearRegistro(int id, String nickname, String edicion) {
        return new Registro(
                id,
                1,                // idPatrocinio
                1,                // idTipoRegistro
                nickname,
                edicion,
                new BigDecimal("100.50"),
                LocalDateTime.now()
        );
    }

    @Test
    public void testSingleton() {
        ManejadorRegistro m1 = ManejadorRegistro.getInstance();
        ManejadorRegistro m2 = ManejadorRegistro.getInstance();
        assertSame(m1, m2, "El manejador debe ser singleton");
    }

    @Test
    public void testAddAndGetRegistroById() {
        Registro r1 = crearRegistro(1, "user1", "EdicionA");
        manejador.addRegistro(r1);

        Registro obtenido = manejador.getRegistroById(1);
        assertNotNull(obtenido);
        assertEquals("user1", obtenido.getNicknameAsistente());
        assertEquals("EdicionA", obtenido.getNombreEdicion());
    }

    @Test
    public void testGetRegistroByIdNotFound() {
        assertNull(manejador.getRegistroById(999), "Debe devolver null si no existe el registro");
    }

    @Test
    public void testGetRegistrosDeAsistente() {
        Registro r1 = crearRegistro(1, "juan", "EdicionA");
        Registro r2 = crearRegistro(2, "maria", "EdicionB");
        Registro r3 = crearRegistro(3, "juan", "EdicionC");

        manejador.addRegistro(r1);
        manejador.addRegistro(r2);
        manejador.addRegistro(r3);

        List<Registro> registrosJuan = manejador.getRegistrosDeAsistente("juan");
        assertEquals(2, registrosJuan.size());
        assertTrue(registrosJuan.stream().allMatch(r -> r.getNicknameAsistente().equalsIgnoreCase("juan")));
    }

    @Test
    public void testGetRegistrosDeEdicion() {
        Registro r1 = crearRegistro(1, "juan", "EdicionA");
        Registro r2 = crearRegistro(2, "maria", "EdicionA");
        Registro r3 = crearRegistro(3, "pedro", "EdicionB");

        manejador.addRegistro(r1);
        manejador.addRegistro(r2);
        manejador.addRegistro(r3);

        List<Registro> registrosEdicionA = manejador.getRegistrosDeEdicion("EdicionA");
        assertEquals(2, registrosEdicionA.size());
        assertTrue(registrosEdicionA.stream().allMatch(r -> r.getNombreEdicion().equalsIgnoreCase("EdicionA")));
    }

    @Test
    public void testGetRegistros() {
        Registro r1 = crearRegistro(1, "juan", "EdicionA");
        Registro r2 = crearRegistro(2, "maria", "EdicionB");

        manejador.addRegistro(r1);
        manejador.addRegistro(r2);

        List<Registro> registros = manejador.getRegistros();
        assertEquals(2, registros.size());
    }

    @Test
    public void testClear() {
        Registro r1 = crearRegistro(1, "juan", "EdicionA");
        manejador.addRegistro(r1);

        assertFalse(manejador.getRegistros().isEmpty());

        manejador.clear();
        assertTrue(manejador.getRegistros().isEmpty(), "Después de clear debe estar vacío");
    }

    @Test
    public void testAddRegistroSobrescribeSiIdExiste() {
        Registro r1 = crearRegistro(1, "juan", "EdicionA");
        Registro r2 = crearRegistro(1, "maria", "EdicionB");

        manejador.addRegistro(r1);
        manejador.addRegistro(r2);

        Registro obtenido = manejador.getRegistroById(1);
        assertEquals("maria", obtenido.getNicknameAsistente(), "Debe sobrescribir el registro anterior con el mismo id");
    }
}
