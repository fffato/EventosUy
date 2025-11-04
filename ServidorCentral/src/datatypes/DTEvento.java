package datatypes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTEvento {
	private String nombre;
	private String descripcion;
	private String sigla;
	
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fechaAlta;
	
	private ArrayList<String> ediciones;
	private ArrayList<String> categorias;
	private String img;
	private EstadoEvento estado;
	private int visitas;

    public DTEvento() {}

	public DTEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta, ArrayList<String> categorias,
			ArrayList<String> ediciones, String img, EstadoEvento estado, int visitas) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.sigla = sigla;
		this.fechaAlta = fechaAlta;
		this.categorias = new ArrayList<>(categorias);
		this.ediciones = new ArrayList<>(ediciones);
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

	public ArrayList<String> getCategorias() {
		return new ArrayList<>(this.categorias);
	}

	public ArrayList<String> getEdiciones() {
		return new ArrayList<>(this.ediciones);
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

	public void setEdiciones(ArrayList<String> ediciones) {
		this.ediciones = ediciones;
	}

	public void setCategorias(ArrayList<String> categorias) {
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
