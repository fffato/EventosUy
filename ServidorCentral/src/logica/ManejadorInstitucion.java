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
		DTInstitucion dti = null;
		if (instituciones.get(nombre)!=null) {
			Institucion i = instituciones.get(nombre);
			dti = i.getDt();
		}
		return dti.getId();
	}
	public void Borrar(int id) {
		instituciones.remove(id);
	}
	public Map<Integer,Institucion> Obtener(){
		return instituciones;
	}
	public boolean Existe(int id) {
		return (instituciones.get(id)!=null);
	}
	public void reiniciarContador() {
		this.contadorIds=1;
	}
	public int Crear(String nombre,String website,String descripcion) {
		Institucion nuevaI = new Institucion(contadorIds++,nombre,website,descripcion);
		instituciones.put(nuevaI.getId(), nuevaI);
		return nuevaI.getId();	
	}
	
}
