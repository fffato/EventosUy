package test;

import datatypes.DTAsistente;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;


class DTAsistenteTest {

    @Test
    void verificarConstructorYGetters() {
    	// creo una lista de registros para el constructor
    	List<Integer> registros = Arrays.asList(100,200,300);

        DTAsistente asistenteDTO = new DTAsistente("asist002","Lucia","lucia@mail.com","contr","Fernandez", LocalDate.of(2000, 3, 15), 5,registros, "noimage.png");

        assertEquals("asist002", asistenteDTO.getNickname(), "El nickname esta mal");
        assertEquals("Lucia", asistenteDTO.getNombre(), "El nombre esta mal");
        assertEquals("lucia@mail.com", asistenteDTO.getMail(), "El mail esta mal");

 
        assertEquals("Fernandez", asistenteDTO.getApellido(), "El apellido esta mal");
        assertEquals(LocalDate.of(2000, 3, 15), asistenteDTO.getFechaNac(), "La fecha de nacimiento esta mal");
        assertEquals(5, asistenteDTO.getIdInstitucion(), "El id de institución esta mal");
        
        assertEquals(registros, asistenteDTO.getRegistros(),"La lista de registros esta mal.");
    }
}
