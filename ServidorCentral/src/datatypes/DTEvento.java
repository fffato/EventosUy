package datatypes;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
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

    public DTEvento() {}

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

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public void setEdiciones(Set<String> ediciones) {
		this.ediciones = ediciones;
	}

	public void setCategorias(Set<String> categorias) {
		this.categorias = categorias;
	}

	public void setImg(String img) {
		this.img = img;
	}

	public void setEstado(EstadoEvento estado) {
		this.estado = estado;
	}

	public void setVisitas(int visitas) {
		this.visitas = visitas;
	}
	
}
