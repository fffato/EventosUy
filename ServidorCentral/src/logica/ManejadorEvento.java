package logica;

import java.util.HashMap;
import java.util.Map;

public class ManejadorEvento {
	private Map<String, Evento> Eventos;
	private static ManejadorEvento instance;
	
	public static ManejadorEvento getInstance() {
		if(instance== null) 
			instance = new ManejadorEvento();
		
		return instance;
	}
	private ManejadorEvento() {
		Eventos = new HashMap<>();
	}
	
	public void Agregar(Evento event) {
		String nombre = event.getNombre();
		Eventos.put(nombre,event);
	}
	
	public Evento Obtener(String nombre) {
		Evento e = Eventos.get(nombre);
		return e;
	}
	
	public void Borrar(String nombre) {
		Eventos.remove(nombre);
	}
	
	public Map<String, Evento> Get(){
		return Eventos;
	}
	
	public Boolean Existe(String nombre) {
		return (Eventos.get(nombre)!=null);
		
		
	}
	
	public void Clear() {// agregada para facilitar el testing 
		Eventos.clear();
	}
	
	
	
}
