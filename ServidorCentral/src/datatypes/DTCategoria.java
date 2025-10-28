package datatypes;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTCategoria {
	private String nombre;
	private List<String> eventos; // Lista de nombres de los eventos
    
    public DTCategoria() {}

	public DTCategoria(String nombre, List<String> events) {
		this.nombre = nombre;
		this.eventos = new ArrayList<>(events);
	}

	public String getNombre() {
		return this.nombre;
	}

	public List<String> getEventos() {
		return new ArrayList<>(this.eventos);
	}

	@Override
	public String toString() {

		return nombre;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof DTCategoria))
			return false;

		DTCategoria other = (DTCategoria) o;
		return Objects.equals(this.nombre, other.nombre) && Objects.equals(this.eventos, other.eventos);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre, eventos);
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setEventos(List<String> eventos) {
		this.eventos = eventos;
	}

}
