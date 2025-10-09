package logica;
import datatypes.DTEvento;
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
	private String img;

	public Evento(String nom, String desc, String sigla, LocalDate fechaAlta, Set<String> categorias, String img) {
		this.nombre = nom;
		this.descripcion= desc;
		this.sigla = sigla;
		this.fechaAlta = fechaAlta; 
		this.Categorias = new HashSet<>(categorias);
		this.Ediciones = new HashSet<>(); //no acepta repetidos, es mas rapido, NO se guardan en orden
		this.img = img;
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


	public Set<String> getEdiciones() { //retorna un set nuevo con los mismos elementos de ediciones
		Set<String> Edi = new HashSet<>(Ediciones);
		return Edi;
	}


	public void setEdiciones(Set<String> ediciones) {
		this.Ediciones = new HashSet<>(ediciones);
	}


	public Set<String> getCategorias() {
		return new HashSet<>(Categorias);
	}
	

	public void setCategorias(Set<String> categorias) {
		this.Categorias = new HashSet<> (categorias);
	}
	
	public String toString() {
		return nombre;
	}
	
	public DTEvento getDT() {
		DTEvento dtevento = new DTEvento(this.nombre, this.descripcion, this.sigla, this.fechaAlta, this.Categorias, this.Ediciones, img);
		return dtevento;
	}
	public DTEvento getDt() {
		return new DTEvento(nombre, descripcion, sigla, fechaAlta, Categorias, Ediciones, img);
	}

    public void agregarEdicion(String nombreEdicion) {
        this.Ediciones.add(nombreEdicion);
    }

	public String getImg() {
		return img;
	}

	public void setImg(String img) {
		this.img = img;
	}
}

