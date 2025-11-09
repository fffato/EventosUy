package logica;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import datatypes.DTEdicion;
import datatypes.DTInstitucion;
import datatypes.DTPatrocinio;
import datatypes.DTTipoRegistro;
import datatypes.NivelPatrocinio;
import excepciones.CostoExcedidoException;
import excepciones.InstitucionYaExisteExcepcion;
import excepciones.PatrocinioYaExiste;

public class ControladorPatrocinioInstitucionImpl implements ControladorPatrocinioInstitucion {

	@Override
	public void altaInstitucion(String nombre, String website, String descripcion, String img64)//img64 tiene que ser en base64 una imagen
			throws InstitucionYaExisteExcepcion {
		boolean existe = ManejadorInstitucion.getInstance().obtener().values().stream()
				.anyMatch(i -> i.getNombre().equalsIgnoreCase(nombre));
		if (existe) {
			throw new InstitucionYaExisteExcepcion("Ya existe una institución con el nombre '" + nombre + "'.");
		}
		
		// si viene vacío → usar base64 default
	    if (img64 == null || img64.isBlank()) {
	        img64 ="";
	    }
		ManejadorInstitucion.getInstance().crear(nombre, website, descripcion, img64);
	}

	@Override
	public void altaPatrocinio(String nombreEdicion, int idInstitucion, NivelPatrocinio nivel, BigDecimal aporte,
			int idTipoRegistro, LocalDate fecha, int cantidadEntradasPatrocinadas, String codigoPatrocinio,
			String nombreInstitucion) throws CostoExcedidoException, PatrocinioYaExiste {

		ManejadorPatrocinio mjdrPatrocinio = ManejadorPatrocinio.getInstance();
		
		if (aporte.compareTo(BigDecimal.ZERO) <= 0)
			throw new IllegalArgumentException("El aporte no puede ser cero.");
		
		if (mjdrPatrocinio.codigoPatrocinioYaUsado(codigoPatrocinio))
			throw new IllegalArgumentException("El codigo de patrocinio " + codigoPatrocinio + " ya esta siendo usado.");
		
		if (mjdrPatrocinio.getPatrocinio(idInstitucion, nombreEdicion) != null) {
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
			throw new CostoExcedidoException("El costo de los registros gratuitos (" + costoEntradas
					+ ") supera el 20% del aporte (" + limite + ").");
		}

		ManejadorPatrocinio mjdrPatrocinio2 = ManejadorPatrocinio.getInstance();
		mjdrPatrocinio2.addPatrocinio(idInstitucion, nombreEdicion, aporte, codigoPatrocinio, fecha,
				cantidadEntradasPatrocinadas, nivel, nombreInstitucion, idTipoRegistro);
	}

	@Override
	public DTPatrocinio obtenerDetalles(int idInstitucion, String nombreEdicion) {
		DTPatrocinio dtp = ManejadorPatrocinio.getInstance().getPatrocinio(idInstitucion, nombreEdicion);
		return dtp;
	}

	public List<DTInstitucion> obtenerInstituciones() {
		return ManejadorInstitucion.getInstance().obtener().values().stream().collect(Collectors.toList());
	}

	public List<DTTipoRegistro> obtenerTiposRegistro() {
		return new ArrayList<>(ManejadorTipoRegistro.getInstance().getTodos().values());
	}

	public Map<String, List<String>> listarEventosYEdiciones() {
		Map<String, List<String>> resultado = new HashMap<>();
		ManejadorEvento mjdrEvento = ManejadorEvento.getInstance();
		for (String nombreEvento : mjdrEvento.get().keySet()) {
			List<String> ediciones = new ArrayList<>(mjdrEvento.getEdicionesDeEvento(nombreEvento));
			resultado.put(nombreEvento, ediciones);
		}
		return resultado;
	}

	public List<DTTipoRegistro> obtenerTiposRegistroPorEdicion(String nombreEdicion) {
		return ManejadorTipoRegistro.getInstance().obtenerPorEdicion(nombreEdicion);
	}

	public DTEdicion obtenerDTEdicion(String nombreEdicion) {
		return ManejadorEdicion.getInstance().obtener(nombreEdicion);
	}

	@Override
	public List<DTPatrocinio> obtenerPatrocinios() {
		return ManejadorPatrocinio.getInstance().getPatrocinios();
	}

	@Override
	public DTPatrocinio obtenerPatrocinioPorId(int idPatrocinio) {
		return ManejadorPatrocinio.getInstance().getPatrocinioPorId(idPatrocinio);
	}

	@Override
	public DTPatrocinio obtenerPatrocinioPorInstitucionEvento(int idInstitucion, String nombreEdicion)
			throws IllegalArgumentException {
		DTPatrocinio patrocinio = ManejadorPatrocinio.getInstance().getPatrocinio(idInstitucion, nombreEdicion);

		if (patrocinio == null)
			throw new IllegalArgumentException(
					"La institucion " + idInstitucion + "no patrocina la edicion " + nombreEdicion);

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

	@Override
	public List<DTPatrocinio> obtenerPatrociniosIdInstitucion(int idInstitucion) {
		return ManejadorPatrocinio.getInstance().getPatrociniosPorIdInstitucion(idInstitucion);
	}
	
	
	
	
	
}