package logica;

import java.util.Map;
import java.util.Set;

import datatypes.DTUsuario;
import datatypes.DTAsistente;
import datatypes.DTOrganizador;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.time.LocalDate;

public class ManejadorUsuario {
	private static ManejadorUsuario instance = null;
	private Map<String, Usuario> usuarios;

	private ManejadorUsuario() {
		usuarios = new HashMap<>();
	}

	public static ManejadorUsuario getInstance() {
		if (instance == null) {
			instance = new ManejadorUsuario();
		}
		return instance;
	}

	public void agregarUsuario(Usuario Usuario) {
		usuarios.put(Usuario.getNickname(), Usuario);
	}

	public void crearOrganizador(String nickname, String nombre, String mail, String password, String descripcion,
			String webSite, String img) {
		Organizador organizador = new Organizador(nickname, nombre, mail, password, descripcion, webSite, img);
		agregarUsuario(organizador);
	}

	public void crearAsistente(String nickname, String nombre, String mail, String password, String apellido,
			LocalDate fechaNac, int idInstitucion, String img) {
		Asistente asistente = new Asistente(nickname, nombre, mail, password, apellido, fechaNac, idInstitucion, img);
		agregarUsuario(asistente);
	}

	public void borrarUsuario(String nickname) {
		usuarios.remove(nickname);
	}

	public DTUsuario getUsuario(String nickname) {
		Usuario usuario = usuarios.get(nickname);
		if (usuario == null)
			return null;
		return usuario.getDT();
	}

	public Map<String, DTUsuario> getUsuarios() {
		Map<String, DTUsuario> dtUsuarios = new HashMap<>();
		for (Map.Entry<String, Usuario> entry : usuarios.entrySet()) {
			String key = entry.getKey();
			Usuario usuario = entry.getValue();
			dtUsuarios.put(key, usuario.getDT());
		}
		return dtUsuarios;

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

	public boolean existeMail(String mail) {
		for (Usuario u : usuarios.values()) {
			if (u.getMail().equalsIgnoreCase(mail)) {
				return true;
			}
		}
		return false;
	}

	public void reset() {
		usuarios.clear();
	}

	public void modificarDatosAsistente(String nickname, String nombre, String password, String apellido,
			LocalDate fechaNacimiento, String img) {
		Usuario usuario = usuarios.get(nickname);
		if (usuario != null && usuario instanceof Asistente) {
			Asistente asistente = (Asistente) usuario;
			asistente.setNickname(nickname);
			asistente.setNombre(nombre);
			asistente.setApellido(apellido);
			asistente.setFechaNac(fechaNacimiento);
			asistente.setPassword(password);
			asistente.setImg(img);
		}
	}

	public void modificarDatosOrganizador(String nickname, String nombre, String password, String descripcion,
			String webSite, String img) {
		Usuario usuario = usuarios.get(nickname);
		if (usuario != null && usuario instanceof Organizador) {
			Organizador organizador = (Organizador) usuario;
			organizador.setNickname(nickname);
			organizador.setNombre(nombre);
			organizador.setDescripcion(descripcion);
			organizador.setWebSite(webSite);
			organizador.setPassword(password);
			organizador.setImg(img);
		}
	}

	public List<String> getIdUsuarios() {
		List<String> lista = new ArrayList<>();
		for (Usuario us : usuarios.values())
			lista.add(us.getNickname());
		return lista;
	}

	public void agregarEdicionAOrganizador(String nickname, String edicion) throws IllegalArgumentException {
		Organizador organizador = (Organizador) usuarios.get(nickname);

		if (organizador == null)
			throw new IllegalArgumentException(
					"El usuario con nickname " + nickname + " no es un organizador o no existe.");

		organizador.agregarEdicion(edicion);
	}

	public Organizador getOrganizador(String nickname) throws IllegalArgumentException {
		Organizador organizador = (Organizador) usuarios.get(nickname);
		if (organizador == null)
			throw new IllegalArgumentException("El organizador " + nickname + " no existe");
		return organizador;
	}

	public Map<String, DTAsistente> getAsistentes() {
		Map<String, DTAsistente> asistentes = new HashMap<>();
		Asistente asistente;

		for (Usuario u : usuarios.values())
			if (u instanceof Asistente) {
				asistente = (Asistente) u;
				asistentes.put(asistente.getNickname(), asistente.getDT());
			}

		return asistentes;
	}

	public Map<String, DTOrganizador> getOrganizadores() {
		Map<String, DTOrganizador> organizadores = new HashMap<>();
		Organizador organizador;
		for (Usuario u : usuarios.values())
			if (u instanceof Organizador) {
				organizador = (Organizador) u;
				organizadores.put(organizador.getNickname(), organizador.getDT());
			}
		return organizadores;
	}
	
	// seguir
	public void seguir(String followerNickname, String targetNickname) {
	    if (followerNickname == null || targetNickname == null)
	        throw new IllegalArgumentException("Nicknames no pueden ser null");
	    if (followerNickname.equals(targetNickname))
	        throw new IllegalArgumentException("Un usuario no puede seguirse a sí mismo");

	    Usuario follower = usuarios.get(followerNickname);
	    Usuario target   = usuarios.get(targetNickname);
	    if (follower == null) throw new IllegalArgumentException("No existe follower: " + followerNickname);
	    if (target   == null) throw new IllegalArgumentException("No existe target: " + targetNickname);

	    Set<String> seguidosFollower = null;
	    if (follower instanceof Asistente) seguidosFollower = ((Asistente) follower).getSeguidos();
	    else if (follower instanceof Organizador) seguidosFollower = ((Organizador) follower).getSeguidos();

	    Set<String> seguidoresDeTarget = null;
	    if (target instanceof Asistente) seguidoresDeTarget = ((Asistente) target).getSeguidores();
	    else if (target instanceof Organizador) seguidoresDeTarget = ((Organizador) target).getSeguidores();

	    seguidosFollower.add(targetNickname);
	    seguidoresDeTarget.add(followerNickname);
	}
	
	// dejar de seguir
	public void dejarDeSeguir(String followerNickname, String targetNickname) {
	    if (followerNickname == null || targetNickname == null)
	        throw new IllegalArgumentException("Nicknames no pueden ser null");
	    if (followerNickname.equals(targetNickname)) 
	    	throw new IllegalArgumentException("Un usuario no puede seguirse a sí mismo");
	    
	    Usuario follower = usuarios.get(followerNickname);
	    Usuario target   = usuarios.get(targetNickname);
	    if (follower == null) throw new IllegalArgumentException("No existe follower: " + followerNickname);
	    if (target   == null) throw new IllegalArgumentException("No existe target: " + targetNickname);

	    Set<String> seguidosFollower = null;
	    if (follower instanceof Asistente) seguidosFollower = ((Asistente) follower).getSeguidos();
	    else if (follower instanceof Organizador) seguidosFollower = ((Organizador) follower).getSeguidos();
	    
	    Set<String> seguidoresDeTarget = null;
	    if (target instanceof Asistente) seguidoresDeTarget = ((Asistente) target).getSeguidores();
	    else if (target instanceof Organizador) seguidoresDeTarget = ((Organizador) target).getSeguidores();
	    
	   seguidosFollower.remove(targetNickname);
	   seguidoresDeTarget.remove(followerNickname);
	}
	
	// listar seguidos
	public Set<String> getSeguidosNicknames(String nickname) {
	    Usuario u = usuarios.get(nickname);
	    if (u == null) throw new IllegalArgumentException("No existe usuario: " + nickname);
	    
	    Set<String> seguidos = null;
	    
	    if (u instanceof Asistente) seguidos = ((Asistente) u).getSeguidos();
	    if (u instanceof Organizador) seguidos = ((Organizador) u).getSeguidos();
	    
	    return seguidos;
	}
	
	// listar seguidores 
	public Set<String> getSeguidoresNicknames(String nickname) {
	    Usuario u = usuarios.get(nickname);
	    if (u == null) throw new IllegalArgumentException("No existe usuario: " + nickname);

	    Set<String> seguidores = null;

	    if (u instanceof Asistente) seguidores = ((Asistente) u).getSeguidores();
	    if (u instanceof Organizador) seguidores = ((Organizador) u).getSeguidores();

	    return seguidores;
	}



}
