package logica;

import java.util.Set;
import java.util.ArrayList;
import java.util.HashSet;
import datatypes.DTInstitucion;

public class Institucion {
	private int idInstitucion; // unico
	private String nombre; // unico tambien
	private String website;
	private String descripcion;
	private Set<String> asistentes; // coleccion de identificadores de asistentes
	private String img64;

	public Institucion(int idInstitucion, String nombre, String website, String descripcion, String img64) {
		this.nombre = nombre;
		this.website = website;
		this.descripcion = descripcion;
		this.asistentes = new HashSet<>();
		this.idInstitucion = idInstitucion;
		this.img64 = img64;
	}

	public int getId() {
		return idInstitucion;
	}

	public void setId(int idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getWebsite() {
		return website;
	}

	public void setWebsite(String website) {
		this.website = website;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<String> getAsistentes() {
		return asistentes;
	}

	public void setAsistentes(Set<String> asistentes) {
		this.asistentes = asistentes;
	}

	public void agregarAsistente(String nick) {
		asistentes.add(nick);
	}

	public DTInstitucion getDt() {
		return new DTInstitucion(idInstitucion, nombre, website, descripcion, new ArrayList<>(asistentes), img64);
	}

	public String getimagen64() {
		return img64;
	}
	public void setImg64(String img64) {
		this.img64 = img64;
	}



}
