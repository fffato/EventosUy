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

	public void AltaDeEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta,
			Set<String> categorias) throws NombreEventoExistenteException;

	public void AltaDeCategoria(String nombre) throws NombreCategoriaExistenteException;

	public Map<String, DTEvento> ObtenerEventos();

	public Map<String, DTCategoria> ObtenerCategorias();

	public DTEvento ConsultaDeEvento(String nombre);

	public DTEdicionExtendido ObtenerDTExtendidoEdicion(String nombreEdicion);

	public Set<String> listarEventos();

	public Set<String> obtenerEdiciones(String nombreEvento);

	public void AltaDeTipoDeRegistro(String nombre, String descripcion, BigDecimal costo, int cupo,
			String nombreEdicion) throws NombreTipoDeRegistroParaEdicionExistenteException;

	public void AltaRegistroAEvento(String nicknameAsistente, String nombreEdicion, int idTipoRegistro,
			LocalDateTime fechaRegistro, BigDecimal costo)
			throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException;

	public DTDatosRegistroAEdicionDeEvento GetDatosRegistroAEdicionDeEvento();

	public DTConsultaRegistroAEvento ConsultaRegistroAEvento();

	public void AltaDeEdicion(String nombreEvento, String nicknameOrganizador, String nombreEdicion, String sigla,
			String ciudad, String pais, LocalDateTime inicio, LocalDateTime fin, LocalDateTime fechaCreacion)
			throws NombreEdicionYaExiste;

	public List<DTTipoRegistro> listarTiposRegistroDeEdicion(String nombreEdicion);

	public DTAltaEdicionEvento GetDatosAltaEdicionEvento();

	public Map<String, DTEdicion> getEdiciones(String nombre);
	
	public Set<String> ObtenerEdicionesAceptadas(String nombreEvento) throws IllegalArgumentException;
	
	/**
	 * Actualiza el estado de una Edicion.
	 * 
	 * @param edicion Nombre de la edicion.
	 * @param nuevoEstado El nuevo estado.
	 */
	public void ActualizarEstadoEdicion(String edicion, EstadoEdicion nuevoEstado);
	
	/**
	 * 
	 * @return Lista de categorias en el sistema.
	 */
	public List<String> GetCategorias();
	
	public String obtenerNombreEventoDeEdicion(String nombreEdicion);

}
