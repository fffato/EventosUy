package logica;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.util.Map.Entry;

import datatypes.DTCategoria;
import datatypes.DTEvento;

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
	public DTCategoria Buscar(String nombre) {
		DTCategoria dtc = null;
		if(Categorias.get(nombre)!=null)
			dtc = Categorias.get(nombre).getDT();
		
		return dtc;
		
	}
	
	public void Eliminar(String nombre) {
		Categorias.remove(nombre);
	}
	 public Map<String, DTCategoria> Get(){
		 Map<String,DTCategoria> resu = new HashMap<>();
			for(Entry<String, Categoria> entry: Categorias.entrySet() ) {
				String clave = entry.getKey();
				DTCategoria dte = entry.getValue().getDT();
				resu.put(clave, dte);
			}
		return resu;
	 }
	 
	 public List<String> ObtenerEventosCat(String nombre){
		 Categoria c = Categorias.get(nombre);
		 return c.getEventos();
		 
	 }
	 public void AgregarEventos(List<String> eventos, String nombre) {
		 Categoria c = Categorias.get(nombre);
		 List<String>aux = c.getEventos();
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

	 public List<String> GetNombres() {
		return new ArrayList<>(this.Categorias.keySet());
	 }
}
