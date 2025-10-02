package test;

import datatypes.DTUsuario;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class DTUsuarioTest {

    @Test
    void verificarConstructorYGetters() {
        
        DTUsuario usuarioDTO = new DTUsuario("usuario123", "Valeria", "valeria@mail.com","123");

        
        assertEquals("usuario123", usuarioDTO.getNickname(), "El nickname no coincide");
        assertEquals("Valeria", usuarioDTO.getNombre(), "El nombre no coincide");
        assertEquals("valeria@mail.com", usuarioDTO.getMail(), "El mail no coincide");
        assertEquals("123", usuarioDTO.getContrasena(), "La contrasena no coincide");
    }
}