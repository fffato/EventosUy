package logica;

import java.util.List;
import java.util.Set;

import datatypes.DTOrganizador;

import java.util.ArrayList;
import java.util.HashSet;

public class Organizador extends Usuario {
	private String descripcion;
	private String webSite;
	private List<String> nombreEdiciones;
	private Set<String> seguidos;    
    private Set<String> seguidores;
	
	public Organizador(String nickname, String nombre, String mail, String password, String descripcion, String webSite,
			String img) {
		super(nickname, nombre, mail, password, img);
		this.descripcion = descripcion;
		this.webSite = webSite;
		this.nombreEdiciones = new ArrayList<>();
		this.seguidos = new HashSet<>();
        this.seguidores = new HashSet<>();
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setWebSite(String webSite) {
		this.webSite = webSite;
	}

	public String getWebSite() {
		return this.webSite;
	}

	public void agregarEdicion(String nombreEdicion) {
		nombreEdiciones.add(nombreEdicion);
	}

	public List<String> getEdiciones() {
		return nombreEdiciones;
	}

	public void setEdiciones(List<String> nombreEdiciones) {
		this.nombreEdiciones = nombreEdiciones;
	}

	public void setSeguidos(Set<String> seguidos) { 
	    this.seguidos = seguidos; 
	}

	public void setSeguidores(Set<String> seguidores) { 
	    this.seguidores = seguidores; 
	}

	public Set<String> getSeguidos() { 
	    return seguidos; 
	}

	public Set<String> getSeguidores() { 
	    return seguidores; 
	}
	
	public DTOrganizador getDT() {
		return new DTOrganizador(
				this.getNickname(),
				this.getNombre(), 
				this.getMail(), 
				this.getPassword(), 
				this.descripcion, 
				this.webSite,
				new ArrayList<>(this.getEdiciones()), 
				getImg(), 
				new ArrayList<>(this.getSeguidos()), 
				new ArrayList<>(this.getSeguidores())
			);
	}

//nuevas funciones para seguir
	
    public boolean seguir(String nickname) {
        if (nickname == null || nickname.isBlank()) return false;
        return seguidos.add(nickname); // true si no estaba
    }

    public boolean dejarDeSeguir(String nickname) {
        if (nickname == null || nickname.isBlank()) return false;
        return seguidos.remove(nickname);
    }

    public boolean agregarSeguidor(String nickname) {
        if (nickname == null || nickname.isBlank()) return false;
        return seguidores.add(nickname);
    }

    public boolean quitarSeguidor(String nickname) {
        if (nickname == null || nickname.isBlank()) return false;
        return seguidores.remove(nickname);
    }

    //sigo a nickname?
    public boolean estaSiguiendo(String nickname) {
        return nickname != null && seguidos.contains(nickname);
    }

    //nickname me sigue?
    public boolean esSeguidoPor(String nickname) {
        return nickname != null && seguidores.contains(nickname);
    }

    public int cantidadSeguidos() { 
    	return seguidos.size(); 
    }
    
    public int cantidadSeguidores() {
    	return seguidores.size(); 
    }

    public List<String> listarSeguidosNicknames() {
    	return List.copyOf(seguidos); 
    }
    
    public List<String> listarSeguidoresNicknames() {
    	return List.copyOf(seguidores); 
    }
}
