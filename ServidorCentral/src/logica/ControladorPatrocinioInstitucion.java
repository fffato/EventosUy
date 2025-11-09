package logica;

import java.math.BigDecimal;
import java.time.LocalDate;

import datatypes.NivelPatrocinio;
import datatypes.DTPatrocinio;
import excepciones.CostoExcedidoException;
import excepciones.InstitucionYaExisteExcepcion;
import excepciones.PatrocinioYaExiste;
import datatypes.DTEdicion;
import datatypes.DTInstitucion;
import java.util.Map;
import datatypes.DTTipoRegistro;
import java.util.List;

public interface ControladorPatrocinioInstitucion {
	void altaInstitucion(String nombre, String website, String descripcion, String img64)
			throws InstitucionYaExisteExcepcion;

	void altaPatrocinio(String nombreEdicion, int idInstitucion, NivelPatrocinio nivel, BigDecimal aporte,
			int idTipoRegistro, LocalDate fecha, int cantidadEntradasPatrocinadas, String codigoPatrocinio,
			String nombreInstitucion) throws CostoExcedidoException, PatrocinioYaExiste;

	DTPatrocinio obtenerDetalles(int idInstitucion, String nombreEdicion);

	public List<DTInstitucion> obtenerInstituciones();

	public List<DTTipoRegistro> obtenerTiposRegistro();

	public Map<String, List<String>> listarEventosYEdiciones();

	public List<DTTipoRegistro> obtenerTiposRegistroPorEdicion(String nombreEdicion);

	public DTEdicion obtenerDTEdicion(String nombreEdicion);

	/**
	 * Retorna la lista completa de patrocinios en el sistema, representados como
	 * {@link DTPatrocinio}. La lista puede ser vacia en caso de que ninguno exista.
	 * 
	 * @return Lista de objetos {@link DTPatrocinio} de patrocinios en el sistema;
	 *         puede ser vacia.
	 */
	public List<DTPatrocinio> obtenerPatrocinios();

	/**
	 * Devuelve un patrocinio unico, dado su identificador. En caso de no existir se
	 * lanza una excpecion.
	 * 
	 * @param idPatrocinio identificador del patrocinio buscado.
	 * @return un objeto {@link DTPatrocinio} representando el Patrocinio buscado,
	 *         en caso de que exista.
	 * @throws IllegalArgumentException si no existe un Patrocinio con el
	 *                                  identificador recibido por parametro.
	 */
	public DTPatrocinio obtenerPatrocinioPorId(int idPatrocinio) throws IllegalArgumentException;

	/**
	 * Devuelve un patrocinio dada la institucion que patrocina y la edicion
	 * patrocinada. En caso de que la institucion no patrocine la edicion se lanza
	 * una excpecion.
	 * 
	 * @param idInstitucion identificador de la institucion patrocinadora.
	 * @param nombreEdicion nombre de la edicion patrocinada
	 * @return Un objeto {@link DTPatrocinio} reprenstando el Patrocinio de la
	 *         Institucion a la Edicion.
	 * @throws IllegalArgumentException si la institucion no patrocina la edicion.
	 */
	public DTPatrocinio obtenerPatrocinioPorInstitucionEvento(int idInstitucion, String nombreEdicion)
			throws IllegalArgumentException;

	public int obtenerIdPatrocinioPorCodigoPromocional(String codigoPromocional);

	public List<DTPatrocinio> obtenerPatrociniosIdInstitucion(int idInstitucion);


}
