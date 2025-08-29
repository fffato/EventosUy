package logica;
import datatypes.DTCategoria;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTEvento;
import datatypes.DTPatrocinio;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import datatypes.DTEvento;
import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEventoExistenteException;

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
	
	public Map<String,DTEvento> ObtenerEventos(){ 
		ManejadorEvento m = ManejadorEvento.getInstance();
		return m.Get() ;
	}
	
	public Map<String,DTCategoria> ObtenerCategorias(){
		ManejadorCategoria m = ManejadorCategoria.getInstance();
		return m.Get();
	}

	public DTEdicionExtendido ObtenerDTExtendidoEdicion(String nomEdicion) {
		ManejadorEdicion me = ManejadorEdicion.getInstance();
		DTEdicion dt = me.Obtener(nomEdicion);
		
		ManejadorRegistro mr = ManejadorRegistro.getInstance();
		List<DTRegistro> regs = mr.getRegistrosDeEdicion(nomEdicion);
		
		ManejadorPatrocinio mp = ManejadorPatrocinio.getInstance();
		List<DTPatrocinio> patrocinios = mp.getPatrociniosPorNombreEdicion(nomEdicion);
		
		Set<Integer> idstpr = dt.getIds();//obtengo los id's de tiporegistro
		List<DTTipoRegistro> tiposreg = new ArrayList<>();
		ManejadorTipoRegistro mtp = ManejadorTipoRegistro.getInstance(); //para cada id busca el DTTipoRegistro
		for(Integer id: idstpr) {
			DTTipoRegistro dtt = mtp.obtener(id);
			tiposreg.add(dtt);
			
		}
		
		return new DTEdicionExtendido(dt,tiposreg,regs,patrocinios);
	}
	
}
