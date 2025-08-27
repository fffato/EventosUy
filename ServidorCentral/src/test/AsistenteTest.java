package test;
import logica.Asistente;
import datatypes.DTAsistente;
import datatypes.DTUsuario;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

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
	
}
}