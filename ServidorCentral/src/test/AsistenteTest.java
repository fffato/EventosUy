package test;
import logica.Asistente;
import logica.ManejadorRegistro;
import logica.Registro;
import datatypes.DTAsistente;
import datatypes.DTUsuario;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
	
	/*
	DTAsistente dtA= crearAsistente.getDT();
	assertEquals("asistente1", dtA.getNickname(), "El dtA devuelve mal el Nickname");
	assertEquals("Rocio", dtA.getNombre(), "El dtA devuelve mal el nombre");
	assertEquals("ro@gmail.com", dtA.getMail(), "El dtA devuelve mal el mail");
	assertEquals("Garcia", dtA.getApellido(),"El dtA devuelve mal el apellido");
	assertEquals(LocalDate.of(2004, 01, 8), dtA.getFechaNac(), "El dtA devuelve mal la fecha de nacimiento");
	assertEquals(10, dtA.getIdInstitucion(), "El dtA devuelve mal el id de la institucion");
	*/
	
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

    assertTrue(registros.stream().anyMatch(r -> r.getId() == id1), "Debe contener el ID del primer registro");
    assertTrue(registros.stream().anyMatch(r -> r.getId() == id2), "Debe contener el ID del segundo registro");
	
}
}