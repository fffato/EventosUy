package logica;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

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
            String ciudad, String pais) {
    	Edicion edi = new Edicion(nombre, sigla, inicio, fin, ciudad, pais);
    	agregar(edi);
    }

    public boolean existe(String nombre) { 
    	return ediciones.containsKey(nombre); 
    }

    public Edicion get(String nombre) {
    	return ediciones.get(nombre); 
    }

    public void borrar(String nombre) { 
    	ediciones.remove(nombre); 
    }

    public Map<String, Edicion> getTodos() {
        return Map.copyOf(ediciones);
    }
}
