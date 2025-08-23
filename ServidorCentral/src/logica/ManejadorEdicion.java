package logica;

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
        if (ediciones.containsKey(key)) {
            throw new IllegalArgumentException("Ya existe una edición con nombre: " + key);
        }
        ediciones.put(key, ed);
    }

    public boolean existe(String nombre) { return ediciones.containsKey(nombre); }

    public Edicion get(String nombre) { return ediciones.get(nombre); }

    public void borrar(String nombre) { ediciones.remove(nombre); }

    public Map<String, Edicion> getTodos() {
        return Map.copyOf(ediciones);
    }
}
