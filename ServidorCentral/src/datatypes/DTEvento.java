package datatypes;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class DTEvento {
	private String nombre;
	private String descripcion;
	private String sigla;
	private LocalDate fechaAlta ;
	private Set<String> Ediciones; 
	private Set<String> Categorias; 
	
	
	public DTEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta, Set<String> categorias, Set<String> ediciones) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.sigla = sigla;
		this.fechaAlta = fechaAlta;
		this.Categorias = new HashSet<>(categorias);
		this.Ediciones = new HashSet<>(ediciones);
		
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
	
	public Set<String> getCategorias(){
		return new HashSet<>(this.Categorias);
	}
	
	public Set<String> getEdiciones(){
		return new HashSet<>(this.Ediciones); 
	}
	@Override
	public String toString() {
		return "DTEvento{"+ "nombre: "+nombre+" descripcion: "+descripcion+" sigla: "+sigla+" fecha de alta: "+fechaAlta+" categorias:  "+Categorias+" ediciones: "+Ediciones+"}"; 
	            
	}
	
	
	
}
