package logica;

import java.util.HashMap;
import java.util.Map;
import java.math.BigDecimal;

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
	
	public void crear(String nombre, String descripcion, BigDecimal costo, int cupo, String nombreEdicion) {
	        TipoRegistro tr = new TipoRegistro(nombre, descripcion, costo, cupo, nombreEdicion);
	        agregar(tr);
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

    public DTTipoRegistro getDt(int id) {
        tipoRegistro = tipos.get(id);

        return new DTTipoRegistro(
                tipoRegistro.getNombre(), tipoRegistro.getDescripcion(),
                tipoRegistro.getCosto(), tipoRegistro.getCupo(),
                tipoRegistro.getNombreEdicion()
        );
    }

	public Map<Integer, TipoRegistro> getTodos() {
		return Map.copyOf(tipos);
	}
}

