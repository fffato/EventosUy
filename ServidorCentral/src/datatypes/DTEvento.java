package datatypes;

import java.time.LocalDate;
import java.util.HashSet;

import java.util.Objects;

import java.util.Set;

public class DTEvento {
	private String nombre;
	private String descripcion;
	private String sigla;
	private LocalDate fechaAlta;
	private Set<String> ediciones;
	private Set<String> categorias;
	private String img;
	private EstadoEvento estado;
	private int visitas;

	public DTEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta, Set<String> categorias,
			Set<String> ediciones, String img, EstadoEvento estado, int visitas) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.sigla = sigla;
		this.fechaAlta = fechaAlta;
		this.categorias = new HashSet<>(categorias);
		this.ediciones = new HashSet<>(ediciones);
		this.img = img;
		this.estado = estado;
		this.visitas = visitas;
	}

	public String getNombre() {
		return this.nombre;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public String getSigla() {
		return this.sigla;
	}

	public LocalDate getFechaAlta() {
		return this.fechaAlta;
	}

	public Set<String> getCategorias() {
		return new HashSet<>(this.categorias);
	}

	public Set<String> getEdiciones() {
		return new HashSet<>(this.ediciones);
	}

	@Override
	public String toString() {
		return nombre;

	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof DTEvento))
			return false;
		DTEvento other = (DTEvento) o;
		return Objects.equals(nombre, other.nombre) && Objects.equals(descripcion, other.descripcion)
				&& Objects.equals(sigla, other.sigla) && Objects.equals(fechaAlta, other.fechaAlta)
				&& Objects.equals(categorias, other.categorias) && Objects.equals(ediciones, other.ediciones);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre, descripcion, sigla, fechaAlta, categorias, ediciones);
	}

	public String getImg() {
		return img;
	}

	public EstadoEvento getEstado() {
		return estado;
	}

	public int getVisitas() {
		return visitas;
	}
	
}
