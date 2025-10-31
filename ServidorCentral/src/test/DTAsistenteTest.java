package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import datatypes.DTAsistente;

class DTAsistenteTest {

	@Test
	void verificarConstructorYGetters() {
		// creo una lista de registros para el constructor
		ArrayList<Integer> registros = new ArrayList<Integer>(100);
		registros.add(200);
		registros.add(300);

		DTAsistente asistenteDTO = new DTAsistente("asist002", "Lucia", "lucia@mail.com", "contr", "Fernandez",
				LocalDate.of(2000, 3, 15), 5, registros, "noimage.png", null, null);

		assertEquals("asist002", asistenteDTO.getNickname(), "El nickname esta mal");
		assertEquals("Lucia", asistenteDTO.getNombre(), "El nombre esta mal");
		assertEquals("lucia@mail.com", asistenteDTO.getMail(), "El mail esta mal");

		assertEquals("Fernandez", asistenteDTO.getApellido(), "El apellido esta mal");
		assertEquals(LocalDate.of(2000, 3, 15), asistenteDTO.getFechaNac(), "La fecha de nacimiento esta mal");
		assertEquals(5, asistenteDTO.getIdInstitucion(), "El id de institución esta mal");

		assertEquals(registros, asistenteDTO.getRegistros(), "La lista de registros esta mal.");
	}
}
