package logica;

import java.util.Map;
import java.util.HashMap;
import datatypes.DTInstitucion;

public class ManejadorInstitucion {

	private Map<Integer, Institucion> instituciones;
	private static ManejadorInstitucion instance;
	private int contadorIds = 1; // genera los id's unicos

	public static ManejadorInstitucion getInstance() {
		if (instance == null)
			instance = new ManejadorInstitucion();

		return instance;
	}

	private ManejadorInstitucion() {
		instituciones = new HashMap<>();
	}

	public DTInstitucion get(int idInstitucion) {
		DTInstitucion dti = null;
		if (instituciones.get(idInstitucion) != null) {
			Institucion institucion = instituciones.get(idInstitucion);
			dti = institucion.getDt();
		}
		return dti;
	}

	public int getId(String nombre) {

		for (Institucion i : instituciones.values()) {
			if (i.getNombre().equals(nombre)) {
				return i.getId();
			}
		}
		return -1; // si no existe

	}

	public void borrar(int idInstitucion) {
		instituciones.remove(idInstitucion);
	}

	public Map<Integer, DTInstitucion> obtener() {
		Map<Integer, DTInstitucion> res = new HashMap<>();
		for (Institucion i : instituciones.values())
			res.put(i.getId(), i.getDt());
		return res;
	}

	public boolean existe(int idInstitucion) {
		return instituciones.get(idInstitucion) != null;
	}

	public void reiniciarContador() {
		this.contadorIds = 1;
	}

	public int crear(String nombre, String website, String descripcion, String img64) {
		Institucion nuevaI = new Institucion(contadorIds++, nombre, website, descripcion, img64);
		instituciones.put(nuevaI.getId(), nuevaI);
		return nuevaI.getId();
	}

	public void reset() {
		instituciones.clear();
	}

}
