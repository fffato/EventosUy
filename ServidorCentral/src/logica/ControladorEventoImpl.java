package logica;
import datatypes.DTEvento;
import java.time.LocalDate;
import java.util.Set;


import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEventoExistenteException;
import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;
import datatypes.DTTipoRegistro;


import java.util.Map;
import java.math.BigDecimal;
import java.util.List;


public class ControladorEventoImpl implements ControladorEvento {

	public ControladorEventoImpl() {}

	
	public void AltaDeEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta, Set<String> categorias) throws NombreEventoExistenteException {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		if(!manejadorEvento.Existe(nombre)) {
			manejadorEvento.Crear(nombre, descripcion, sigla, fechaAlta, categorias); //crea y agrega al manejdaor el evento creado
		}else {throw  new NombreEventoExistenteException ("Ya existe un evento de nombre  "+nombre); }
		
	}
	
	
	public void AltaDeCategoria(String nombre)throws NombreCategoriaExistenteException{
		ManejadorCategoria manejadorCategoria = ManejadorCategoria.getInstance();
		if(!manejadorCategoria.Existe(nombre)) {
			manejadorCategoria.Crear(nombre);
		}else {throw new NombreCategoriaExistenteException("Ya existe una categoria de nombre "+nombre);}
	}
	
	
	public DTEvento ConsultaDeEvento(String nombre) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		return manejadorEvento.Obtener(nombre);
		
	}
	

	//funciones para alta de tipo registro:
	
	@Override
	public Set<String> listarEventos() {
		Map<String, DTEvento> eventos = ManejadorEvento.getInstance().Get();
		return Set.copyOf(eventos.keySet()); // devuelve los nombres de los eventos
	}
		
	@Override
	public Set<String> obtenerEdiciones(String nombreEvento) {
		return ManejadorEvento.getInstance().GetEdicionesDeEvento(nombreEvento);
	}
		
	@Override
	public void AltaDeTipoDeRegistro(String nombre, String descripcion, BigDecimal costo, int cupo, String nombreEdicion)throws NombreTipoDeRegistroParaEdicionExistenteException{
		ManejadorTipoRegistro manejadorTipoRegistro = ManejadorTipoRegistro.getInstance();
		ManejadorEdicion manejadorEdicion = ManejadorEdicion.getInstance();
			
		if (!manejadorEdicion.edicionTieneTipo(nombreEdicion, nombre)) {
			int idCreado = manejadorTipoRegistro.crear(nombre, descripcion, costo, cupo, nombreEdicion);
			manejadorEdicion.agregarTipoAEdicion(nombreEdicion, idCreado); //notifica a la edicion correspondiente
		}
		else {throw new NombreTipoDeRegistroParaEdicionExistenteException("Ya existe el tipo '" + nombre + "' en la edición '" + nombreEdicion + "'.");
		}	
	}
	
	//funciones para consulta de tipo de registro: 

    public List<DTTipoRegistro> listarTiposRegistroDeEdicion(String nombreEdicion) {
    	ManejadorEdicion manejadorEdicion = ManejadorEdicion.getInstance();
        return manejadorEdicion.getTiposRegistroDeEdicion(nombreEdicion);
    }
	
}
