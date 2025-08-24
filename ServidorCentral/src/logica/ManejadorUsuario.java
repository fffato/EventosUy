package logica;
import java.util.Map;
import java.util.HashMap;

public class ManejadorUsuario {
	private static ManejadorUsuario instance= null;

	private Map<String, Usuario> usuarios;
	
	private ManejadorUsuario(){
		usuarios= new HashMap<>();
	}
	
	public static ManejadorUsuario getInstance() {
		if (instance== null) {
			instance= new ManejadorUsuario();
		}
		return instance;
	}
	
	public void agregarUsuario(Usuario Usuario) {
		usuarios.put(Usuario.getNickname(),Usuario);
	}

	public void borrarUsuario(String nickname) {
		usuarios.remove(nickname);
	}
	
	public Usuario getUsuario(String nickname) {
		return usuarios.get(nickname);
	}
	
	public Map<String, Usuario> getUsuarios() {
		return usuarios;
		
	}

	public void setUsuarios(Map<String, Usuario> usuarios) {
		this.usuarios = usuarios;
	}
	
	public void setUsuario(Usuario usuario) {
	    this.usuarios.put(usuario.getNickname(), usuario);
	}
	
	
	public boolean existe(String nickname) {
		return usuarios.containsKey(nickname);
	}
	

}
