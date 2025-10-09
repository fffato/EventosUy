package logica;
import java.util.Map;
import java.util.HashMap;
import datatypes.DTInstitucion;
public class ManejadorInstitucion {
	
	private Map<Integer,Institucion> instituciones;
	private static ManejadorInstitucion instance;
	private int contadorIds = 1; //genera los id's unicos
	
	public static ManejadorInstitucion getInstance() {
		if (instance == null)
			instance = new ManejadorInstitucion();
		
		return instance;
	}
	private ManejadorInstitucion() {
		instituciones = new HashMap<>();
	}
	public DTInstitucion Get(int id) {
		DTInstitucion dti = null;
		if (instituciones.get(id)!=null) {
			Institucion i = instituciones.get(id);
			dti = i.getDt();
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
	public void Borrar(int id) {
		instituciones.remove(id);
	}
	public Map<Integer, DTInstitucion> Obtener(){
		Map<Integer, DTInstitucion> res = new HashMap<>();
		for (Institucion i : instituciones.values())
			res.put(i.getId(), i.getDt());
		return res;
	}
	public boolean Existe(int id) {
		return (instituciones.get(id)!=null);
	}
	public void reiniciarContador() {
		this.contadorIds=1;
	}
	public int Crear(String nombre,String website,String descripcion, String img) {
		Institucion nuevaI = new Institucion(contadorIds++,nombre,website,descripcion, img);
		instituciones.put(nuevaI.getId(), nuevaI);
		return nuevaI.getId();	
	}
	public void reset() {
        instituciones.clear();
    }
	
}
