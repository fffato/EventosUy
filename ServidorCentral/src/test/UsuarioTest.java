package test;

import logica.Usuario;
import datatypes.DTUsuario;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsuarioTest {
	

    static class UsuarioEjemplo extends Usuario {
        public UsuarioEjemplo(String nickname, String nombre, String mail,String contrasena) {
            super(nickname, nombre, mail,contrasena);
        }
    }
    @Test
	 void TestConstructorSettersyDestructor() {
  
     Usuario usuario1 = new UsuarioEjemplo("usuario1", "Lucia", "lucia@mail.com","123");
    
     // getters y constructor
     
        assertEquals("usuario1", usuario1.getNickname(), "El nickname no coincide");
        assertEquals("Lucia", usuario1.getNombre(), "El nombre no coincide");
        assertEquals("lucia@mail.com", usuario1.getMail(), "El mail no coincide");
        assertEquals("123", usuario1.getContrasena());
    //testeo setters
        usuario1.setNickname("usuario2");
        usuario1.setNombre("Carlos");
        usuario1.setMail("carlos@mail.com");
        usuario1.setContrasena("12345");

        assertEquals("usuario2", usuario1.getNickname(), "El nickname modificado no coincide");
        assertEquals("Carlos", usuario1.getNombre(), "El nombre modificado no coincide");
        assertEquals("carlos@mail.com", usuario1.getMail(), "El mail modificado no coincide");
        assertEquals("12345", usuario1.getContrasena(),"La contrasena modificada no coincide");
    //getDT
        DTUsuario dto = usuario1.getDT();
        assertEquals("usuario2", dto.getNickname(), "El DTO devuelve un nickname incorrecto");
        assertEquals("Carlos", dto.getNombre(), "El DTO devuelve un nombre incorrecto");
        assertEquals("carlos@mail.com", dto.getMail(), "El DTO devuelve un mail incorrecto");
        assertEquals("12345", dto.getContrasena(),"El DTO devuelve una contrasena incorrecta");
    }
}