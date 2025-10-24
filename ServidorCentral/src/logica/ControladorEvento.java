package logica;

import datatypes.DTAltaEdicionEvento;
import datatypes.DTCategoria;
import datatypes.DTEdicionExtendido;
import datatypes.DTEvento;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;
import java.util.Set;

import java.math.BigDecimal;

import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEdicionYaExiste;
import excepciones.NombreEventoExistenteException;

import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;

import datatypes.DTConsultaRegistroAEvento;
import datatypes.DTDatosRegistroAEdicionDeEvento;
import datatypes.DTEdicion;
import excepciones.AsistenteYaEstaRegistradoException;
import excepciones.NoHayCuposTipoRegistroException;

public interface ControladorEvento {

	public void altaDeEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta,
			Set<String> categorias, String img) throws NombreEventoExistenteException;

	public void altaDeCategoria(String nombre) throws NombreCategoriaExistenteException;

	public Map<String, DTEvento> obtenerEventos();

	public Map<String, DTCategoria> obtenerCategorias();

	public DTEvento consultaDeEvento(String nombre);

	public DTEdicionExtendido obtenerDTExtendidoEdicion(String nombreEdicion);

	public Set<String> listarEventos();

	public Set<String> obtenerEdiciones(String nombreEvento);

	public void altaDeTipoDeRegistro(String nombre, String descripcion, BigDecimal costo, int cupo,
			String nombreEdicion) throws NombreTipoDeRegistroParaEdicionExistenteException;

	public void altaRegistroAEvento(String nicknameAsistente, String nombreEdicion, int idTipoRegistro,
			LocalDateTime fechaRegistro, BigDecimal costo)
			throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException;

	public DTDatosRegistroAEdicionDeEvento getDatosRegistroAEdicionDeEvento();

	public DTConsultaRegistroAEvento consultaRegistroAEvento();

	public void altaDeEdicion(String nombreEvento, String nicknameOrganizador, String nombreEdicion, String sigla,
			String ciudad, String pais, LocalDateTime inicio, LocalDateTime fin, LocalDateTime fechaCreacion,
			String img, String urlVideo) throws NombreEdicionYaExiste;

	public List<DTTipoRegistro> listarTiposRegistroDeEdicion(String nombreEdicion);

	public DTAltaEdicionEvento getDatosAltaEdicionEvento();

	public Map<String, DTEdicion> getEdiciones(String nombre);

	public Set<String> obtenerEdicionesAceptadas(String nombreEvento) throws IllegalArgumentException;

	public Map<String, DTEdicion> getEdiciones();

	/**
	 * Actualiza el estado de una Edicion.
	 * 
	 * @param edicion     Nombre de la edicion.
	 * @param nuevoEstado El nuevo estado.
	 */
	public void actualizarEstadoEdicion(String edicion, EstadoEdicion nuevoEstado);

	/**
	 * 
	 * @return Lista de categorias en el sistema.
	 */
	public List<String> getCategorias();

	/**
	 * Registra a un asistente en una edición de evento patrocinado, validando
	 * previamente la disponibilidad de cupos para el tipo de registro y evitando
	 * registros duplicados del mismo asistente en la misma edición.
	 *
	 * <p>
	 * El método realiza las siguientes validaciones:
	 * <ul>
	 * <li>Verifica que el tipo de registro especificado no haya alcanzado su límite
	 * de cupos.</li>
	 * <li>Comprueba que el asistente no esté ya registrado en la edición dada.</li>
	 * </ul>
	 * Si alguna de estas condiciones no se cumple, se lanzará la excepción
	 * correspondiente.
	 * </p>
	 *
	 * @param nicknameAsistente el nickname del asistente que se desea registrar
	 * @param nombreEdicion     el nombre de la edición del evento a la cual se
	 *                          registrará el asistente
	 * @param idTipoRegistro    el identificador del tipo de registro que se desea
	 *                          utilizar
	 * @param fechaRegistro     la fecha y hora en la que se realiza el registro
	 *                          <<<<<<< HEAD
	 * @param idPatrocinio      el identificador del patrocinio asociado al registro
	 *                          =======
	 * @param costo             el costo asociado al registro (aunque el método
	 *                          utiliza el costo definido en el tipo de registro)
	 * @param idPatrocinio      el identificador del patrocinio asociado al registro
	 *
	 *                          >>>>>>> usuarios-dinamica
	 * @throws NoHayCuposTipoRegistroException    si el tipo de registro no tiene
	 *                                            cupos disponibles
	 * @throws AsistenteYaEstaRegistradoException si el asistente ya se encuentra
	 *                                            registrado en la edición indicada
	 */
	public void altaRegistroAEventoPatrocinado(String nicknameAsistente, String nombreEdicion, int idTipoRegistro,
			LocalDateTime fechaRegistro, int idPatrocinio)
			throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException;

	/**
	 * Obtiene todas las ediciones en el sistema, la lista puede ser vacia en caso
	 * de que no exista ninguna.
	 * 
	 * @return Lista de {@link DTEdicion} representando las ediciones en el sistema;
	 *         puede ser vacia.
	 */
	public List<DTEdicion> obtenerEdiciones();

	public Map<Integer, DTTipoRegistro> getTodosTipoRegistro();

	public Map<String, DTEdicion> getTodosEdiciones();

	public String obtenerNombreEventoDeEdicion(String nombreEdicion);

	public BigDecimal obtenerCostoTipoRegistro(int idTipoRegistro);

	public DTEdicion obtenerDTEdicion(String nombreEdicion);

	public void marcarAsistencia(int idRegistro, boolean asistencia);
	
	public void finalizarEvento(String nombreEvento);
	
	public void archivarEdicion(String nombreEdicion);
	
	public Set<String> obtenerEdicionesArchivadasOrganizador(String nombreOrganizador); //Devuelve las ediciones archivadas de un organizador 
	
	public Set<String> obtenerEdicionesArchivadasEvento(String nombreOrganizador); //Devuelve las ediciones archivadas de un evento
}
