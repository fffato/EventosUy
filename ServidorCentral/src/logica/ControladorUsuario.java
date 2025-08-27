package logica;
import datatypes.DTUsuario;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;

import java.time.LocalDate;
import java.util.Map;

public class ControladorUsuario implements IControladorUsuario {
	
	private ManejadorUsuario manejador;
	public ControladorUsuario() {
		
	}
	
	public Map<String, DTUsuario> Listar(){
		manejador= manejador.getInstance();		
		return manejador.getUsuarios();
	}
	
	public void ModificarAsistente(String nickname, String nombre, String apellido, LocalDate fechaNacimiento) {
		manejador= manejador.getInstance();
		manejador.modificarDatosAsistente(nickname, nombre, apellido, fechaNacimiento);
	}
	
	public void ModificarOrganizador(String nickname, String nombre, String descripcion, String webSite) {
		manejador= manejador.getInstance();
		manejador.modificarDatosOrganizador(nickname, nombre, descripcion, webSite);
	}
	
	
	public DTUsuario Leer(String nickname) {
		manejador= manejador.getInstance();
		Usuario u= manejador.getUsuario(nickname);
		return u.getDT();
	
	}
	
	public void AltaDeAsistente(String nickname, String nombre, String mail, String apellido, LocalDate fechaNacimiento, Integer idInstitucion) throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		manejador= manejador.getInstance();
		if (manejador.existe(nickname)) {
			throw new UsuarioExistenteExcepcion("El nombre del usuario ya esta en uso.");
		}
		if (manejador.existeMail(mail)) {
			throw new MailExistenteExcepcion("El mail del usuario ya esta en uso");
		}
		manejador.crearAsistente(nickname, nombre, mail, apellido, fechaNacimiento, idInstitucion);
	}
	
	public void AltaDeOrganizador(String nickname, String nombre, String mail, String descripcion, String webSite)throws MailExistenteExcepcion, UsuarioExistenteExcepcion{
		manejador= manejador.getInstance();
		if (manejador.existe(nickname)) {
			throw new UsuarioExistenteExcepcion("El nombre del usuario ya esta en uso.");
		}
		if (manejador.existeMail(mail)) {
			throw new MailExistenteExcepcion("El mail del usuario ya esta en uso.");
		}
		manejador.crearOrganizador(nickname, nombre, mail, descripcion, webSite);
	}
	
}
