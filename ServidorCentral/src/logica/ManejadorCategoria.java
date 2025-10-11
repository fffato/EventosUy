package logica;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import datatypes.DTCategoria;

public class ManejadorCategoria {
	private static ManejadorCategoria instance;
	private Map<String, Categoria> categorias;

	public static ManejadorCategoria getInstance() {
		if (instance == null) {
			instance = new ManejadorCategoria();
		}
		return instance;
	}

	private ManejadorCategoria() {
		categorias = new HashMap<>();
	}

	public void agregar(Categoria categoria) {
		String nombre = categoria.getNombre();
		categorias.put(nombre, categoria);
	}

	public Boolean existe(String nombre) {
		return categorias.get(nombre) != null;

	}

	public DTCategoria buscar(String nombre) {
		DTCategoria dtc = null;
		if (categorias.get(nombre) != null)
			dtc = categorias.get(nombre).getDT();

		return dtc;

	}

	public void eliminar(String nombre) {
		categorias.remove(nombre);
	}

	public Map<String, DTCategoria> get() {
		Map<String, DTCategoria> resu = new HashMap<>();
		for (Entry<String, Categoria> entry : categorias.entrySet()) {
			String clave = entry.getKey();
			DTCategoria dte = entry.getValue().getDT();
			resu.put(clave, dte);
		}
		return resu;
	}

	public List<String> obtenerEventosCat(String nombre) {
		Categoria categoria = categorias.get(nombre);
		return categoria.getEventos();

	}

	public void agregarEventos(List<String> eventos, String nombre) {
		Categoria categoria = categorias.get(nombre);
		List<String> aux = categoria.getEventos();
		aux.addAll(eventos);
		categoria.setEventos(aux);

	}

	public void crear(String nombre) {
		Categoria categoria = new Categoria(nombre);
		categorias.put(nombre, categoria);
	}

	public void clear() {
		categorias.clear();
	}

	public List<String> getNombres() {
		return new ArrayList<>(this.categorias.keySet());
	}
}
