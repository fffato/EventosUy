package logica;
import java.util.Map;
import java.util.HashMap;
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
	public void Agregar(Institucion i) {
		i.setId(contadorIds++);
		Integer id = i.getId();
		instituciones.put(id, i);
	}
	public Institucion Get(int id) {
		Institucion i = instituciones.get(id);
		return i;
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
}
