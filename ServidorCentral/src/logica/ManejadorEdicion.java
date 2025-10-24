package logica;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import datatypes.DTEdicion;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;

public class ManejadorEdicion {
	private static ManejadorEdicion instance;

	private final Map<String, Edicion> ediciones = new HashMap<>();

	private ManejadorEdicion() {
	}

	public static ManejadorEdicion getInstance() {
		if (instance == null) {
			instance = new ManejadorEdicion();
		}
		return instance;
	}

	public void agregar(Edicion edicion) {
		String key = edicion.getNombre();
		ediciones.put(key, edicion);
	}

	public void crear(String nombre, String sigla, LocalDateTime inicio, LocalDateTime fin, String ciudad, String pais,
			String nombreOrganizador, LocalDateTime fechaCreacion, String img, String urlVideo) {
		Edicion edi = new Edicion(nombre, sigla, inicio, fin, ciudad, pais, nombreOrganizador, fechaCreacion,
				EstadoEdicion.INGRESADA, img, urlVideo);
		agregar(edi);
	}

	public boolean existe(String nombre) {
		return ediciones.containsKey(nombre);
	}

	public DTEdicion obtener(String nombre) {
		DTEdicion dte = null;
		if (ediciones.get(nombre) != null) {
			Edicion edicion = ediciones.get(nombre);
			dte = edicion.getDt();
		}
		return dte;
	}

	public void borrar(String nombre) {
		ediciones.remove(nombre);
	}

	public Map<String, DTEdicion> getTodos() {
		Map<String, DTEdicion> copia = new HashMap<>();
		for (Map.Entry<String, Edicion> e : ediciones.entrySet()) {
			copia.put(e.getKey(), e.getValue().getDt());
		}
		return Map.copyOf(copia);
	}

	public boolean edicionTieneTipo(String nombreEdicion, String nombreTipoRegistro) {
		if (nombreEdicion == null || nombreTipoRegistro == null)
			return false;

		Edicion edicion = ediciones.get(nombreEdicion);
		if (edicion == null)
			return false;

		return edicion.getTiposRegistro().stream().anyMatch(dt -> nombreTipoRegistro.equals(dt.getNombre()));
	}

	public boolean agregarTipoAEdicion(String nombreEdicion, int idTipo) {
		Edicion edicion = ediciones.get(nombreEdicion);
		return edicion != null && edicion.agregarTipoRegistroId(idTipo);
	}

	public void clear() {
		this.ediciones.clear();
	}

	public List<DTTipoRegistro> getTiposRegistroDeEdicion(String nombreEdicion) {
		List<DTTipoRegistro> tipos = new ArrayList<>();

		Edicion edicion = ediciones.get(nombreEdicion);
		if (edicion != null) {
			tipos = edicion.getTiposRegistro();
		}

		return tipos;

	}

	/**
	 * Actualiza el estado de una Edicion.
	 * 
	 * @param edicion Nombre de la edicion.
	 * @param estado  Nuevo estado de la edicion.
	 * @throws IllegalArgumentException Si la edicion no existe.
	 */
	public void setEstadoEdicion(String edicion, EstadoEdicion estado) throws IllegalArgumentException {
		if (!this.ediciones.containsKey(edicion))
			throw new IllegalArgumentException("La edicion " + edicion + "no existe.");

		this.ediciones.get(edicion).setEstado(estado);
	}

	public boolean esAceptada(String edicion) throws IllegalArgumentException {
		if (!this.ediciones.containsKey(edicion))
			throw new IllegalArgumentException("La edicion " + edicion + "no existe.");

		return this.ediciones.get(edicion).getEstado() == EstadoEdicion.ACEPTADA;
	}
	
	public List<DTEdicion> obtenerEdiciones() {
		return this.ediciones.values().stream().map(e -> e.getDt()).toList();
	}
	
	public void archivarEdicion(String nombreEdicion) throws IllegalArgumentException{
		if (!this.ediciones.containsKey(nombreEdicion))
			throw new IllegalArgumentException("La edicion " + nombreEdicion + "no existe.");
		this.ediciones.get(nombreEdicion).setArchivada(true);
	}
	
	public boolean estaArchivada(String edicion) throws IllegalArgumentException{
		if (!this.ediciones.containsKey(edicion))
			throw new IllegalArgumentException("La edicion " + edicion + "no existe.");
		
		return this.ediciones.get(edicion).estaArchivada();
		
	}
}
