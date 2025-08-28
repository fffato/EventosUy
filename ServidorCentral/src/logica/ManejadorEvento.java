package logica;
import datatypes.DTEvento;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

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
	
	public void Crear(String nom, String desc, String sigla, LocalDate fechaAlta, Set<String> categorias) {
		Evento e = new Evento(nom, desc, sigla, fechaAlta,categorias);
		Eventos.put(nom, e);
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
	
	public Set<String> GetEdicionesDeEvento(String nombre){
		Set<String> ediciones = new HashSet<>();
		if(Eventos.get(nombre)!=null) {
		Evento e = Eventos.get(nombre);
		ediciones = e.getEdiciones();
		}
		return ediciones;
	}
	
	public Set<String> GetCategoriasDeEvento(String nombre){
		Set<String> categorias = new HashSet<>();
		if(Eventos.get(nombre)!=null) {
		Evento e = Eventos.get(nombre);
		categorias = e.getCategorias();
		}
		return categorias;
	}
	
	public void AgregarCategoriasAEvento(String nombre, Set<String>categorias) {
		if(Eventos.get(nombre)!=null) {
			Evento e = Eventos.get(nombre);
			Set<String> cat = e.getCategorias();
			cat.addAll(categorias); //cat  tiene las categorias anteriores mas las nuevas
			e.setCategorias(cat);
		}
	}
	
	public void AgregarEdicionesAEvento(String nombre, Set<String>ediciones) {
		if(Eventos.get(nombre)!=null) {
			Evento e = Eventos.get(nombre);
			Set<String> edi = e.getEdiciones();
			edi.addAll(ediciones); //edi tiene losnombres de las ediciones anteriores mas las nuevas
			e.setEdiciones(edi);
		}
	}
	
	
	public void Clear() {// agregada para facilitar el testing 
		Eventos.clear();
	}
	
	public DTEvento getDTEvento(String nombre) {
		Evento e = Eventos.get(nombre);
		DTEvento dtevento = e.getDT();
		return dtevento;
	}
	
}
