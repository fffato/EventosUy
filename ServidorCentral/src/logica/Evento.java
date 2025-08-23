package logica;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Evento {
	private String nombre;
	private String descripcion;
	private String sigla;
	private LocalDate fechaAlta ;
	private Set<String> Ediciones; //los nombres de ediciones son unicos
	private Set<String> Categorias; //nombres de categoria unicos
	
	public Evento(String nom, String desc, String sigla, LocalDate fechaAlta, Set<String> categorias) {
		this.nombre = nom;
		this.descripcion= desc;
		this.sigla = sigla;
		this.fechaAlta = fechaAlta;
		this.Categorias = categorias;
		this.Ediciones = new HashSet<>(); //no acepta repetidos, es mas rapido, NO se guardan en orden
		
	}
	

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}
	
	
	public LocalDate getFechaAlta() {
		return fechaAlta;
	}


	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}


	public Set<String> getEdiciones() {
		return Ediciones;
	}


	public void setEdiciones(Set<String> ediciones) {
		Ediciones = ediciones;
	}


	public Set<String> getCategorias() {
		return Categorias;
	}
	

	public void setCategorias(Set<String> categorias) {
		Categorias = categorias;
	}
	
	public String toString() {
		return "Evento: "+nombre+" Sigla: "+sigla+" Descripcion: "+descripcion;
	}

	


}
