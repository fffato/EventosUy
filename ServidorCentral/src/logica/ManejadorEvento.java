package logica;

import datatypes.DTEdicion;
import datatypes.DTEvento;
import datatypes.EstadoEvento;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class ManejadorEvento {
	private Map<String, Evento> eventos;
	private static ManejadorEvento instance;

	public static ManejadorEvento getInstance() {
		if (instance == null)
			instance = new ManejadorEvento();

		return instance;
	}

	private ManejadorEvento() {
		eventos = new HashMap<>();
	}

	public void crear(String nom, String desc, String sigla, LocalDate fechaAlta, Set<String> categorias, String img, EstadoEvento estado) {
		Evento evento = new Evento(nom, desc, sigla, fechaAlta, categorias, img, estado, 0);
		eventos.put(nom, evento);
	}

	public void agregar(Evento event) {
		String nombre = event.getNombre();
		eventos.put(nombre, event);
	}

	public DTEvento obtener(String nombre) {
		Evento evento = eventos.get(nombre);
		if (evento == null)
			return null;
		return evento.getDT();
	}

	public void borrar(String nombre) {
		eventos.remove(nombre);
	}

	public Map<String, DTEvento> get() {
		Map<String, DTEvento> resu = new HashMap<>();
		for (Entry<String, Evento> entry : eventos.entrySet()) {
			String clave = entry.getKey();
			DTEvento dte = entry.getValue().getDT();
			resu.put(clave, dte);
		}
		return resu;
	}

	public Boolean existe(String nombre) {
		return eventos.get(nombre) != null;

	}

	public Set<String> getEdicionesDeEvento(String nombre) {
		Set<String> ediciones = new HashSet<>();
		if (eventos.get(nombre) != null) {
			Evento evento = eventos.get(nombre);
			ediciones = evento.getEdiciones();
		}
		return ediciones;
	}

	public Set<String> getCategoriasDeEvento(String nombre) {
		Set<String> categorias = new HashSet<>();
		if (eventos.get(nombre) != null) {
			Evento evento = eventos.get(nombre);
			categorias = evento.getCategorias();
		}
		return categorias;
	}

	public void agregarCategoriasAEvento(String nombre, Set<String> categorias) {
		if (eventos.get(nombre) != null) {
			Evento evento = eventos.get(nombre);
			Set<String> cat = evento.getCategorias();
			cat.addAll(categorias); // cat tiene las categorias anteriores mas las nuevas
			evento.setCategorias(cat);
		}
	}

	public void agregarEdicionesAEvento(String nombre, Set<String> ediciones) {
		if (eventos.get(nombre) != null) {
			Evento evento = eventos.get(nombre);
			Set<String> edi = evento.getEdiciones();
			edi.addAll(ediciones); // edi tiene losnombres de las ediciones anteriores mas las nuevas
			evento.setEdiciones(edi);
		}
	}

	public void clear() {// agregada para facilitar el testing
		eventos.clear();
	}

	public void agregarEdicionAEvento(String nombreEvento, String nombreEdicion) {
		Evento evento = eventos.get(nombreEvento);
		if (evento == null)
			return;

		evento.agregarEdicion(nombreEdicion);
	}

	//logica para caso de uso finalizar evento
	public void setEstadoEvento(String nombreEvento, EstadoEvento nuevoEstado) {
		if (!existe(nombreEvento))
			throw new IllegalArgumentException("El evento " + nombreEvento + " no existe.");
		
	    eventos.get(nombreEvento).setEstado(nuevoEstado);
	}

	public List<DTEdicion> getEdicionesArchivadasPorEvento(String evento) {
		// TODO Auto-generated method stub
		return null;
	}

	public void agregarVisita(String evento) {
		eventos.get(evento).aumentarVisitas();
	}

}
