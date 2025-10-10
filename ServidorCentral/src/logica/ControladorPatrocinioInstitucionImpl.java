package logica;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

import excepciones.CostoExcedidoException;
import excepciones.InstitucionYaExisteExcepcion;
import excepciones.PatrocinioYaExiste;
import datatypes.NivelPatrocinio;
import datatypes.DTTipoRegistro;
import datatypes.DTPatrocinio;
import datatypes.DTEdicion;
import datatypes.DTInstitucion;

public class ControladorPatrocinioInstitucionImpl implements ControladorPatrocinioInstitucion {

	@Override	
	public void AltaInstitucion(String nombre, String website, String descripcion, String img) throws InstitucionYaExisteExcepcion {
		boolean existe = ManejadorInstitucion.getInstance().Obtener().values().stream()
                .anyMatch(i -> i.getNombre().equalsIgnoreCase(nombre));
		if (existe) {
			throw new InstitucionYaExisteExcepcion("Ya existe una institución con el nombre '" + nombre + "'.");		}
		ManejadorInstitucion.getInstance().Crear(nombre, website, descripcion, img);
	}

	public void AltaPatrocinio(String nombreEdicion, int idInstitucion, NivelPatrocinio nivel, BigDecimal aporte,
	        int idTipoRegistro, LocalDate fecha, int cantidadEntradasPatrocinadas, String codigoPatrocinio,String nombreInstitucion)
	        throws CostoExcedidoException, PatrocinioYaExiste {

	    if (ManejadorPatrocinio.getInstance().getPatrocinio(idInstitucion, nombreEdicion) != null) {
	        throw new PatrocinioYaExiste(
	            "Ya existe un patrocinio de esta institucion para la edicion " + nombreEdicion);
	    }
	    
	    if (!ManejadorTipoRegistro.getInstance().existe(idTipoRegistro))
	    	throw new IllegalArgumentException("El tipo de registro con id " + idTipoRegistro + " no existe.");

	    DTTipoRegistro tipo = ManejadorTipoRegistro.getInstance().obtener(idTipoRegistro);
	    BigDecimal cantEntradas = new BigDecimal(cantidadEntradasPatrocinadas);
	    BigDecimal costoEntradas = tipo.getCosto().multiply(cantEntradas);
	    BigDecimal limite = aporte.multiply(new BigDecimal("0.2"));

	    if (costoEntradas.compareTo(limite) > 0) {
	        throw new CostoExcedidoException(
	            "El costo de los registros gratuitos (" + costoEntradas
	            + ") supera el 20% del aporte (" + limite + ").");
	    }

	    ManejadorPatrocinio.getInstance().addPatrocinio(
	        idInstitucion, nombreEdicion, aporte, codigoPatrocinio,
	        fecha, cantidadEntradasPatrocinadas, nivel, nombreInstitucion, idTipoRegistro
	    );
	}
	public DTPatrocinio ObtenerDetalles(int idInstitucion,String nombreEdicion) {
		DTPatrocinio dtp = ManejadorPatrocinio.getInstance().getPatrocinio(idInstitucion, nombreEdicion);
	return dtp;
	}	
	
	public List<DTInstitucion> obtenerInstituciones() {
        return ManejadorInstitucion.getInstance().Obtener().values().stream()
                .collect(Collectors.toList());
    }
	public List<DTTipoRegistro> obtenerTiposRegistro() {
        return new ArrayList<>(ManejadorTipoRegistro.getInstance().getTodos().values());
    }
	public Map<String, List<String>> listarEventosYEdiciones() {
        Map<String, List<String>> resultado = new HashMap<>();
        ManejadorEvento me = ManejadorEvento.getInstance();
        for (String nombreEvento : me.Get().keySet()) {
            List<String> ediciones = new ArrayList<>(me.GetEdicionesDeEvento(nombreEvento));
            resultado.put(nombreEvento, ediciones);
        }
        return resultado;
    }
	public List<DTTipoRegistro> obtenerTiposRegistroPorEdicion(String nombreEdicion) {
	    return ManejadorTipoRegistro.getInstance().obtenerPorEdicion(nombreEdicion);
	}
	public DTEdicion obtenerDTEdicion(String nombreEdicion) {
		ManejadorEdicion me = ManejadorEdicion.getInstance();
		return me.Obtener(nombreEdicion);
	}

	@Override
	public List<DTPatrocinio> ObtenerPatrocinios() {
		return ManejadorPatrocinio.getInstance().getPatrocinios();
	}

	@Override
	public DTPatrocinio ObtenerPatrocinioPorId(int idPatrocinio) {
		return ManejadorPatrocinio.getInstance().getPatrocinioPorId(idPatrocinio);
	}

	@Override
	public DTPatrocinio ObtenerPatrocinioPorInstitucionEvento(int idInstitucion, String nombreEdicion)
			throws IllegalArgumentException {
		DTPatrocinio patrocinio = ManejadorPatrocinio.getInstance().getPatrocinio(idInstitucion, nombreEdicion);
		
		if (patrocinio == null)
			throw new IllegalArgumentException("La institucion " + idInstitucion + "no patrocina la edicion " + nombreEdicion);
		
		return patrocinio;
	}

	
	@Override
	public int obtenerIdPatrocinioPorCodigoPromocional(String codigoPromocional) {
	    if (codigoPromocional == null || codigoPromocional.isBlank()) {
	        throw new IllegalArgumentException("Código promocional vacío");
	    }
	    
	    String code = codigoPromocional.trim();

	    ManejadorPatrocinio manejador = ManejadorPatrocinio.getInstance();
	    List<DTPatrocinio> lista = manejador.getPatrocinios(); 

	    for (DTPatrocinio p : lista) {
	        String cod = p.getCodigoPromocional();
	        if (cod != null && cod.trim().equalsIgnoreCase(code)) {
	            return p.getId();
	        }
	    }

	    throw new IllegalArgumentException("No existe un patrocinio con código " + code);
	}

	public List<DTPatrocinio> obtenerPatrociniosIdInstitucion(int id) {
		ManejadorPatrocinio m = ManejadorPatrocinio.getInstance();
		List<DTPatrocinio> patrocinios = m.getPatrociniosPorIdInstitucion(id);
		
		return patrocinios;
	}
}