package logica;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import datatypes.DTAsistente;
import datatypes.DTRegistro;

public class Asistente extends Usuario {
	private String apellido;
	private LocalDate fechaNac;
	private int idInstitucion;
	// private List<Integer> idRegistros;
	private Set<String> seguidos;    
    private Set<String> seguidores;
	
	public Asistente(String nickname, String nombre, String mail, String password, String apellido, LocalDate fechaNac,
			int idInstitucion, String img) {
		super(nickname, nombre, mail, password, img);
		this.apellido = apellido;
		this.fechaNac = fechaNac;
		this.idInstitucion = idInstitucion;
		// this.idRegistros= new ArrayList<>();
		this.seguidos = new HashSet<>();
        this.seguidores = new HashSet<>();
	}

	public LocalDate getFechaNac() {
		return fechaNac;
	}

	public void setFechaNac(LocalDate fechaNac) {
		this.fechaNac = fechaNac;
	}

	public String getApellido() {
		return this.apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public Integer getIdInstitucion() {
		return this.idInstitucion;
	}

	public void setIdInstitucion(Integer idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public List<DTRegistro> getRegistros() {
		return ManejadorRegistro.getInstance().getRegistrosDeAsistente(this.getNickname());
	}

	public List<Integer> getIdsRegistros() {
		List<DTRegistro> registros = ManejadorRegistro.getInstance().getRegistrosDeAsistente(this.getNickname());

		return registros.stream().map(DTRegistro::getId).collect(Collectors.toList());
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

	public DTAsistente getDT() {
		return new DTAsistente(
				this.getNickname(),
				this.getNombre(),
				this.getMail(),
				this.getPassword(),
				this.apellido,
				this.fechaNac, 
				this.idInstitucion, 
				new ArrayList<>(this.getIdsRegistros()), 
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
