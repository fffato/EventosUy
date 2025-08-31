package logica;

import java.util.HashMap;
import java.util.Map;
import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

import datatypes.DTTipoRegistro;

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
	
	public void agregar(TipoRegistro tipo) { //agrega nuevo tipo
		int id = ++ultimoID;
		tipo.setId(id);
		tipos.put(id, tipo);
	}
	
	public int crear(String nombre, String descripcion, BigDecimal costo, int cupo, String nombreEdicion) {
	    TipoRegistro tr = new TipoRegistro(nombre, descripcion, costo, cupo, nombreEdicion);
	    agregar(tr);                 
	    return tr.getId();        
	}


	public void borrar(int id) {
		tipos.remove(id);
	}		

	public boolean existe(int id) {
		return tipos.containsKey(id);
	}

	public DTTipoRegistro obtener(int id) { 
		DTTipoRegistro dtt = null;
		if(tipos.get(id)!=null) {
			TipoRegistro tr = tipos.get(id);
			dtt = tr.getDt();
		}
		return dtt;
	}
	
	public Map<Integer, DTTipoRegistro> getTodos() {
	    Map<Integer, DTTipoRegistro> copia = new HashMap<>();
	    for (var e : tipos.entrySet()) {
	    	copia.put(e.getKey(), e.getValue().getDt());
	    }
	    return Map.copyOf(copia);
	}

	public void reset() {
        tipos.clear();
    }

    public void clear() {
        this.tipos.clear();
    }
    public List<DTTipoRegistro> obtenerPorEdicion(String nombreEdicion) {
        List<DTTipoRegistro> resultado = new ArrayList<>();
        for (TipoRegistro tr : tipos.values()) {
            if (tr.getNombreEdicion().equals(nombreEdicion)) {
                resultado.add(tr.getDt());
            }
        }
        return resultado;
    }


}

