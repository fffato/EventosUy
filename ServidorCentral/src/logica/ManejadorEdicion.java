package logica;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;

import datatypes.EstadoEdicion;

import datatypes.DTEdicion;
import datatypes.DTTipoRegistro;

public class ManejadorEdicion {
    private static ManejadorEdicion instance;

    private final Map<String, Edicion> ediciones = new HashMap<>();

    private ManejadorEdicion() {}

    public static ManejadorEdicion getInstance() {
        if (instance == null) {
        	instance = new ManejadorEdicion();
        }
        return instance;
    }

    public void agregar(Edicion ed) {
        String key = ed.getNombre();
        ediciones.put(key, ed);
    }
    
    public void crear(String nombre, String sigla, LocalDateTime inicio, LocalDateTime fin,
            String ciudad, String pais, String nombreOrganizador, LocalDateTime fechaCreacion, String img) {
    	Edicion edi = new Edicion(nombre, sigla, inicio, fin, ciudad, pais, nombreOrganizador, fechaCreacion, EstadoEdicion.INGRESADA, img);
    	agregar(edi);
    }

    public boolean existe(String nombre) { 
    	return ediciones.containsKey(nombre); 
    }

    public DTEdicion Obtener(String nombre) {
        DTEdicion dte = null;
        if (ediciones.get(nombre)!=null) {
        	Edicion ed = ediciones.get(nombre);
        	dte = ed.getDt();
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
        if (nombreEdicion == null || nombreTipoRegistro == null) return false;
        
        Edicion ed = ediciones.get(nombreEdicion);
        if (ed == null) return false;
        
        return ed.getTiposRegistro().stream()
                .anyMatch(dt -> nombreTipoRegistro.equals(dt.getNombre()));
    }
    
    public boolean agregarTipoAEdicion(String nombreEdicion, int idTipo) {
        Edicion ed = ediciones.get(nombreEdicion);
        return ed != null && ed.agregarTipoRegistroId(idTipo);
    }
    
    public void clear() {
    	this.ediciones.clear();
    }

    public List<DTTipoRegistro> getTiposRegistroDeEdicion(String nombreEdicion) {
        List<DTTipoRegistro> tipos = new ArrayList<>();
        
        Edicion ed = ediciones.get(nombreEdicion);
        if (ed != null) {
            tipos = ed.getTiposRegistro();
        }
        
        return tipos;

    }
    
    /**
     * Actualiza el estado de una Edicion.
     * 
     * @param edicion Nombre de la edicion.
     * @param estado Nuevo estado de la edicion.
     * @throws IllegalArgumentException Si la edicion no existe.
     */
    public void setEstadoEdicion(String edicion, EstadoEdicion estado) throws IllegalArgumentException {
    	if (!this.ediciones.containsKey(edicion))
    		throw new IllegalArgumentException("La edicion " + edicion + "no existe.");
    	
    	this.ediciones.get(edicion).setEstado(estado);
    }
    
    public boolean EsAceptada(String edicion) throws IllegalArgumentException {
    	if (!this.ediciones.containsKey(edicion))
    		throw new IllegalArgumentException("La edicion " + edicion + "no existe.");

    	return this.ediciones.get(edicion).getEstado() == EstadoEdicion.ACEPTADA;
    }
    
    public List<DTEdicion> ObtenerEdiciones() {
    	return this.ediciones.values().stream().map(e -> e.getDt()).toList();
    }

}

