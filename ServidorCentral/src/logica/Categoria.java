package logica;

import java.util.ArrayList;
import java.util.List;

import datatypes.DTCategoria;

public class Categoria {
	private String nombre;
	private List<String> eventos;  // nombres de eventos a los que pertenece

	public Categoria(String nombre) {
		this.nombre = nombre;
		this.eventos = new ArrayList<>();

	}

	public void setNombre(String nombre) {
		this.nombre = nombre;

	}

	public String getNombre() {
		return nombre;
	}

	public List<String> getEventos() {
		return new ArrayList<>(eventos);
	}

	public void setEventos(List<String> eventos) {
		this.eventos = new ArrayList<>(eventos);
	}

	public String toString() {
		return nombre;
	}

	public DTCategoria getDT() {
		return new DTCategoria(nombre, (ArrayList<String>) eventos);
	}

}
