package logica;

import java.util.HashMap;
import java.util.Map;

public class ManejadorTipoRegistro {
 private static ManejadorTipoRegistro instance;

 private final Map<Integer, TipoRegistro> tipos = new HashMap<>(); // el final se asegura que siempre sea la misma coleccion
 private int ultimoID = 0;
 
 private ManejadorTipoRegistro() {}

 public static ManejadorTipoRegistro getInstance() {
     if (instance == null) {
    	 instance = new ManejadorTipoRegistro();
     }
     return instance;
 }

 public int agregar(TipoRegistro tipo) { //agrega nuevo tipo y devuelve el id generado
     int id = ++ultimoID;
     tipo.setId(id);
     tipos.put(id, tipo);
     return id;
 }

 public void borrar(int id) {
     tipos.remove(id);
 }

 public boolean existe(int id) {
     return tipos.containsKey(id);
 }

 public TipoRegistro get(int id) {
     return tipos.get(id);
 }

 public Map<Integer, TipoRegistro> getTodos() {
     return Map.copyOf(tipos);
 }
}


