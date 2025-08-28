package logica;

import java.util.HashSet;
import java.util.Set;

public class Categoria {
	private String nombre;
	Set<String> eventos; //nombres de eventos a los que pertenece
	

	public Categoria(String nombre) {
		this.nombre = nombre;
		this.eventos = new HashSet<>();
		
	}
	
	public void setNombre(String n) {
		this.nombre = n;
		
	}
	public String getNombre() {
		return nombre;
	}
	
	public Set<String> getEventos() {
		return new HashSet<>(this.eventos);
	}
	
	public void setEventos(Set<String> eventos) {
		this.eventos = new HashSet<>( eventos);
	}
	public String toString() {
		return nombre;
	}
	
	
}
