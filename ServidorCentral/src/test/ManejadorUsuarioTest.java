package test;

import logica.Asistente;
import logica.ManejadorUsuario;
import logica.Organizador;
import logica.Usuario;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.HashMap;


class ManejadorUsuarioTest {

	class UsuarioPrueba extends Usuario {
        public UsuarioPrueba(String nickname, String nombre, String mail) {
            super(nickname, nombre, mail);
        }
	}

	 @Test
    void verificar(){
		//get instance
    	ManejadorUsuario manejador = ManejadorUsuario.getInstance();
    	//creo un map d usuarios
        manejador.setUsuarios(new HashMap<>());
        
        //creo usuarios y los agrego  al map de usuarios
        Usuario usuario1 = new UsuarioPrueba("usuario 1", "Lucia", "lucia@mail.com");
        Usuario usuario2 = new UsuarioPrueba("usuario 2", "Carlos", "carlos@mail.com");
    
        manejador.agregarUsuario(usuario1);
        manejador.agregarUsuario(usuario2);

        assertEquals(usuario1, manejador.getUsuario("usuario 1"), "El usuario 1 no se obtuvo correctamente");
        assertEquals(usuario2, manejador.getUsuario("usuario 2"), "El usuario 2 no se obtuvo correctamente");
        
        //testeo la funcion existe
        assertTrue(manejador.existe("usuario 1"), "usuario 1 debería existir");
        assertFalse(manejador.existe("usuario 3"), "usuario 3 no debería existir");
        
        //testeo el borrar usuario
        manejador.borrarUsuario("usuario 1");

        assertFalse(manejador.existe("usuario 1"), "usuario 1 debería haber sido borrado");
        assertTrue(manejador.existe("usuario 2"), "usuario 2 debería seguir existiendo");
        
        //testeo settear un usuario
        manejador.setUsuario(usuario1);
        assertTrue(manejador.existe("usuario 1"), "usuario 1 debería existir después de setUsuario");
        assertEquals(usuario1, manejador.getUsuario("usuario 1"), "El usuario obtenido no coincide con usuario1");
        
        manejador.crearOrganizador("org1", "organizador 1", "org1@mail.com", "Descripcion1", "www.org1.com");
        assertNotNull(manejador.getUsuario("org1"), "El organizador no fue agregado correctamente");
        assertTrue(manejador.getUsuario("org1") instanceof Organizador, "El usuario creado debería ser un Organizador");
        
        LocalDate fechaNac = LocalDate.of(1995, 5, 10);
        manejador.crearAsistente("asistente1", "asistente 1", "asis1@mail.com", "Apellido1", fechaNac, 123);
        assertNotNull(manejador.getUsuario("asistente1"), "El asistente no fue agregado correctamente");
        assertTrue(manejador.getUsuario("asistente1") instanceof Asistente, "El usuario creado debería ser un Asistente");

        // testeo obtener el map completo de usuarios
        var todosLosUsuarios = manejador.getUsuarios();
        assertEquals(4, todosLosUsuarios.size(), "El tamaño del mapa de usuarios es incorrecto"); // ahora tenemos 4 usuarios
        assertTrue(todosLosUsuarios.containsKey("usuario 1"), "Falta usuario 1 en el mapa");
        assertTrue(todosLosUsuarios.containsKey("usuario 2"), "Falta usuario 2 en el mapa");
        assertTrue(todosLosUsuarios.containsKey("org1"), "Falta org1 en el mapa");
        assertTrue(todosLosUsuarios.containsKey("asistente1"), "Falta asist1 en el mapa");
    }
}