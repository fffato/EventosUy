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

class AsistenteTest{
	@Test
	
	void verificarConstructorGettersySetters(){
		Asistente crearAsistente= new Asistente("asistente1", "Rocio", "ro@gmail.com", "Garcia", LocalDate.of(2004, 01, 8),10);
        //get nickname
        assertEquals("asistente1", crearAsistente.getNickname(), "El nickname esta mal.");
        //get nombre
        assertEquals("Rocio", crearAsistente.getNombre(), "El Nombre esta mal.");
        //get mail
        assertEquals("ro@gmail.com", crearAsistente.getMail(),"El mail esta mal.");
        //get apellido
        assertEquals("Garcia", crearAsistente.getApellido(), "El apellido esta mal.");
        //get date
        assertEquals(LocalDate.of(2004, 01, 8), crearAsistente.getFechaNac(), "La fecha esta mal");
        //get id institucion
        assertEquals(10, crearAsistente.getIdInstitucion(), "El id esta mal.");
        
        //getDT
        DTAsistente dtA= crearAsistente.getDT();
        assertEquals("asistente1", dtA.getNickname(), "El dtA devuelve mal el Nickname");
        assertEquals("Rocio", dtA.getNombre(), "El dtA devuelve mal el nombre");
        assertEquals("ro@gmail.com", dtA.getMail(), "El dtA devuelve mal el mail");
        assertEquals("Garcia", dtA.getApellido(),"El dtA devuelve mal el apellido");
        assertEquals(LocalDate.of(2004, 01, 8), dtA.getFechaNac(), "El dtA devuelve mal la fecha de nacimiento");
        assertEquals(10, dtA.getIdInstitucion(), "El dtA devuelve mal el id de la institucion");
        
        crearAsistente.setApellido("Pereyra");
        assertEquals("Pereyra", crearAsistente.getApellido(), "El apellido esta mal.");
        crearAsistente.setFechaNac(LocalDate.of(2005,01,8));
        assertEquals(LocalDate.of(2005, 01, 8), crearAsistente.getFechaNac(), "La fecha esta mal");
        crearAsistente.setIdInstitucion(29);
        assertEquals(29, crearAsistente.getIdInstitucion(), "El id esta mal.");
        
        ManejadorRegistro manejadorRegistro = ManejadorRegistro.getInstance();
        int id1 = manejadorRegistro.addRegistro(100, 1, "asistente1", "Edicion1",
                new BigDecimal("50.00"), LocalDateTime.now());
        int id2 = manejadorRegistro.addRegistro(101, 2, "asistente1", "Edicion2",
                new BigDecimal("75.00"), LocalDateTime.now());
        List<Registro> registros = crearAsistente.getRegistros();
        assertEquals(2, registros.size(), "El asistente debería tener 2 registros");
        for (Registro r : registros) {
            assertEquals("asistente1", r.getNicknameAsistente(), "El registro no pertenece al asistente");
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
