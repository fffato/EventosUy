package logica;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ManejadorCategoria {
	private static ManejadorCategoria instance;
	Map<String,Categoria> Categorias;
	
	public static ManejadorCategoria getInstance() {
		if(instance == null) {
			instance = new ManejadorCategoria();
		}
		return instance;
	}
	
	private ManejadorCategoria() {
		Categorias = new HashMap<>();
	}
	
	public void Agregar(Categoria c) {
		String nombre = c.getNombre();
		Categorias.put( nombre, c);
	}
	
	public Boolean Existe(String nombre) {
		return (Categorias.get(nombre)!=null);
		
	}
	public Categoria Buscar(String nombre) {
		Categoria c = null;
		if(Categorias.get(nombre)!=null)
			c =  Categorias.get(nombre);
		return c;
		
	}
	
	public void Eliminar(String nombre) {
		Categorias.remove(nombre);
	}
	 public Map<String, Categoria> Get(){
		 return Categorias;
	 }
	 
	 public Set<String> ObtenerEventosCat(String nombre){
		 Categoria c = Categorias.get(nombre);
		 return c.getEventos();
		 
	 }
	 public void AgregarEventos(Set<String> eventos, String nombre) {
		 Categoria c = Categorias.get(nombre);
		 Set<String>aux = c.getEventos();
		 aux.addAll(eventos);
		 c.setEventos(aux);
				 
	 }
	 public void Crear(String nombre) {
		 Categoria c = new Categoria(nombre);
		 Categorias.put(nombre, c);
	 }
	 public void clear() {
		 Categorias.clear();
	 }
	 
	 
	
	
}
