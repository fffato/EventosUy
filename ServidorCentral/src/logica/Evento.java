package logica;

import datatypes.DTEvento;
import datatypes.EstadoEdicion;
import datatypes.EstadoEvento;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Evento {
	private String nombre;
	private String descripcion;
	private String sigla;
	private LocalDate fechaAlta;
	private Set<String> ediciones;  // los nombres de ediciones son unicos
	private Set<String> categorias;  // nombres de categoria unicos
	private String img;
	private EstadoEvento estado;

	public Evento(String nom, String desc, String sigla, LocalDate fechaAlta, Set<String> categorias, String img, EstadoEvento estado) {
		this.nombre = nom;
		this.descripcion = desc;
		this.sigla = sigla;
		this.fechaAlta = fechaAlta;
		this.categorias = new HashSet<>(categorias);
		this.ediciones = new HashSet<>(); // no acepta repetidos, es mas rapido, NO se guardan en orden
		this.img = img;
		this.estado = estado;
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

	public Set<String> getEdiciones() { // retorna un set nuevo con los mismos elementos de ediciones
		Set<String> Edi = new HashSet<>(ediciones);
		return Edi;
	}

	public void setEdiciones(Set<String> ediciones) {
		this.ediciones = new HashSet<>(ediciones);
	}

	public Set<String> getCategorias() {
		return new HashSet<>(categorias);
	}

	public void setCategorias(Set<String> categorias) {
		this.categorias = new HashSet<>(categorias);
	}

	public String toString() {
		return nombre;
	}

	public DTEvento getDT() {
		DTEvento dtevento = new DTEvento(this.nombre, this.descripcion, this.sigla, this.fechaAlta, this.categorias,
				this.ediciones, img, estado);
		return dtevento;
	}

	public DTEvento getDt() {
		return new DTEvento(nombre, descripcion, sigla, fechaAlta, categorias, ediciones, img, estado);
	}

	public void agregarEdicion(String nombreEdicion) {
		this.ediciones.add(nombreEdicion);
	}

	public String getImg() {
		return img;
	}

	public void setImg(String img) {
		this.img = img;
	}
	
	public EstadoEvento getEstado() {
		return estado;
	}

	public void setEstado(EstadoEvento estado) {
		this.estado = estado;
	}
}
