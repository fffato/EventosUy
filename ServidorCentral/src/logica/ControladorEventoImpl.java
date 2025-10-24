package logica;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import datatypes.DTAltaEdicionEvento;
import datatypes.DTAsistente;
import datatypes.DTCategoria;
import datatypes.DTConsultaRegistroAEvento;
import datatypes.DTDatosRegistroAEdicionDeEvento;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTEvento;
import datatypes.DTPatrocinio;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;
import datatypes.EstadoEvento;
import excepciones.AsistenteYaEstaRegistradoException;
import excepciones.NoHayCuposTipoRegistroException;
import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEdicionYaExiste;
import excepciones.NombreEventoExistenteException;
import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;

public class ControladorEventoImpl implements ControladorEvento {

	public ControladorEventoImpl() {
	}

	@Override
	public void altaDeEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta,
			Set<String> categorias, String img) throws NombreEventoExistenteException {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		if (!manejadorEvento.existe(nombre)) {
			
			//al crear un evento, setteamos el estado en EnCurso
			manejadorEvento.crear(nombre, descripcion, sigla, fechaAlta, categorias, img, EstadoEvento.ENCURSO); // crea y agrega al manejdaor
																							// el evento creado
		} else {
			throw new NombreEventoExistenteException("Ya existe un evento de nombre  " + nombre);
		}

	}

	@Override
	public void altaDeCategoria(String nombre) throws NombreCategoriaExistenteException {
		ManejadorCategoria manejadorCategoria = ManejadorCategoria.getInstance();
		if (manejadorCategoria.existe(nombre))
			throw new NombreCategoriaExistenteException("Ya existe una categoria de nombre " + nombre);

		manejadorCategoria.crear(nombre);
	}

	@Override
	public DTEvento consultaDeEvento(String nombre) {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		return manejadorEvento.obtener(nombre);

	}

	@Override
	public Map<String, DTEvento> obtenerEventos() {
		return ManejadorEvento.getInstance().get();
	}

	@Override
	public Map<String, DTCategoria> obtenerCategorias() {
		return ManejadorCategoria.getInstance().get();
	}

	@Override
	public DTEdicionExtendido obtenerDTExtendidoEdicion(String nomEdicion) {
		DTEdicionExtendido dtresu = null;

		ManejadorEdicion mjdrEdicion = ManejadorEdicion.getInstance();
		DTEdicion edicion = mjdrEdicion.obtener(nomEdicion);
		if (edicion != null) {
			ManejadorRegistro mjdrRegistro = ManejadorRegistro.getInstance();
			List<DTRegistro> regs = mjdrRegistro.getRegistrosDeEdicion(nomEdicion);

			ManejadorPatrocinio mjdrPatrocinio = ManejadorPatrocinio.getInstance();
			List<DTPatrocinio> patrocinios = mjdrPatrocinio.getPatrociniosPorNombreEdicion(nomEdicion);

			Set<Integer> idstpr = edicion.getTiposRegistro(); // obtengo los id's de tiporegistro
			List<DTTipoRegistro> tiposreg = new ArrayList<>();
			ManejadorTipoRegistro mtp = ManejadorTipoRegistro.getInstance(); // para cada id busca el DTTipoRegistro
			for (Integer id : idstpr) {
				DTTipoRegistro dtt = mtp.obtener(id);
				tiposreg.add(dtt);

			}
			dtresu = new DTEdicionExtendido(edicion, tiposreg, regs, patrocinios);

		}
		return dtresu;
	}

	// funciones para alta de tipo registro:

	@Override
	public Set<String> listarEventos() {
		Map<String, DTEvento> eventos = ManejadorEvento.getInstance().get();
		return Set.copyOf(eventos.keySet()); // devuelve los nombres de los eventos
	}

	@Override
	public Set<String> obtenerEdiciones(String nombreEvento) {
		return ManejadorEvento.getInstance().getEdicionesDeEvento(nombreEvento);
	}

	@Override
	public void altaDeTipoDeRegistro(String nombre, String descripcion, BigDecimal costo, int cupo,
			String nombreEdicion) throws NombreTipoDeRegistroParaEdicionExistenteException {
		if (ManejadorEdicion.getInstance().edicionTieneTipo(nombreEdicion, nombre))
			throw new NombreTipoDeRegistroParaEdicionExistenteException(
					"Ya existe el tipo '" + nombre + "' en la edición '" + nombreEdicion + "'.");

		int idNuevoTipoRegistro = ManejadorTipoRegistro.getInstance().crear(nombre, descripcion, costo, cupo, nombreEdicion);
		ManejadorEdicion.getInstance().agregarTipoAEdicion(nombreEdicion, idNuevoTipoRegistro);
	}

	@Override
	public void altaDeEdicion(String nombreEvento, String nicknameOrganizador, String nombreEdicion, String sigla,
			String ciudad, String pais, LocalDateTime inicio, LocalDateTime fin, LocalDateTime fechaCreacion,
			String img, String urlVideo) throws NombreEdicionYaExiste {
		ManejadorEdicion manejadorEdicion = ManejadorEdicion.getInstance();
		if (manejadorEdicion.existe(nombreEdicion))
			throw new NombreEdicionYaExiste("La edicion " + nombreEdicion + " ya existe.");

		if (inicio.compareTo(fin) > 0)
			throw new IllegalArgumentException("La fecha de inicio debe ser anterior a la de fin");

		manejadorEdicion.crear(nombreEdicion, sigla, inicio, fin, ciudad, pais, nicknameOrganizador, fechaCreacion,
				img, urlVideo);

		ManejadorEvento.getInstance().agregarEdicionAEvento(nombreEvento, nombreEdicion);
		ManejadorUsuario.getInstance().agregarEdicionAOrganizador(nicknameOrganizador, nombreEdicion);

	}

	// funciones para consulta de tipo de registro:

	public List<DTTipoRegistro> listarTiposRegistroDeEdicion(String nombreEdicion) {
		ManejadorEdicion manejadorEdicion = ManejadorEdicion.getInstance();
		return manejadorEdicion.getTiposRegistroDeEdicion(nombreEdicion);

	}

	public boolean existeEvento() {
		return true;
	} // prueba para los merge)

	@Override
	public void altaRegistroAEvento(String nicknameAsistente, String nombreEdicion, int idTipoRegistro,
			LocalDateTime fechaRegistro, BigDecimal costo)
			throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException {
		int NO_PATROCINIO = -1;

		ManejadorTipoRegistro mjdrTipoRegistro = ManejadorTipoRegistro.getInstance();
		ManejadorRegistro mjdrRegistro = ManejadorRegistro.getInstance();

		DTTipoRegistro tipoRegistro = mjdrTipoRegistro.obtener(idTipoRegistro);

		int cantRegistrosOcupados = mjdrRegistro.getCantRegistrosPorNombreEdicionYIdTipoRegistro(nombreEdicion,
				idTipoRegistro);

		boolean cuposSaturados = tipoRegistro.getCupo() == cantRegistrosOcupados;
		if (cuposSaturados)
			throw new NoHayCuposTipoRegistroException("Los cupos del tipo de registro ya estan saturados.");

		boolean yaEstaRegistrado = mjdrRegistro.estaRegistradoAsistenteAEdicion(nicknameAsistente, nombreEdicion);
		if (yaEstaRegistrado)
			throw new AsistenteYaEstaRegistradoException("El asistente ya esta registrado a esa edicion.");

		//cuando se da de alta un registro, se envia false para la asistencia ya que tiene que ser marcada por el asistente
		mjdrRegistro.addRegistro(NO_PATROCINIO, idTipoRegistro, nicknameAsistente, nombreEdicion,
				tipoRegistro.getCosto(), fechaRegistro, false);
	}

	@Override
	public DTDatosRegistroAEdicionDeEvento getDatosRegistroAEdicionDeEvento() {
		return new DTDatosRegistroAEdicionDeEvento(ManejadorEvento.getInstance().get(),
				ManejadorEdicion.getInstance().getTodos(), ManejadorTipoRegistro.getInstance().getTodos(),
				ManejadorUsuario.getInstance().getAsistentes());
	}

	@Override
	public DTConsultaRegistroAEvento consultaRegistroAEvento() {
		ManejadorUsuario mjdrUsuarios = ManejadorUsuario.getInstance();
		ManejadorRegistro mjdrRegistros = ManejadorRegistro.getInstance();

		Map<String, DTAsistente> asistentes = mjdrUsuarios.getAsistentes();
		Map<String, List<DTRegistro>> registrosDeUsuario = new HashMap<>();

		for (String nickname : asistentes.keySet())
			registrosDeUsuario.put(nickname, mjdrRegistros.getRegistrosDeAsistente(nickname));

		return new DTConsultaRegistroAEvento(asistentes, registrosDeUsuario,
				ManejadorTipoRegistro.getInstance().getTodos());
	}

	@Override
	public DTAltaEdicionEvento getDatosAltaEdicionEvento() {
		return new DTAltaEdicionEvento(ManejadorUsuario.getInstance().getOrganizadores(),
				ManejadorEvento.getInstance().get());
	}

	public Map<String, DTEdicion> getEdiciones(String nombre) {
		ManejadorEvento mjdrEvent = ManejadorEvento.getInstance();
		ManejadorEdicion mjdrEdi = ManejadorEdicion.getInstance();
		DTEvento event = mjdrEvent.obtener(nombre);
		Map<String, DTEdicion> ediciones = new HashMap<>();
		Set<String> edis = event.getEdiciones();
		for (String ed : edis) {
			DTEdicion edi = mjdrEdi.obtener(ed);
			ediciones.put(ed, edi);
		}
		return ediciones;
	}

	@Override
	public void actualizarEstadoEdicion(String edicion, EstadoEdicion nuevoEstado) {
		try {
			ManejadorEdicion.getInstance().setEstadoEdicion(edicion, nuevoEstado);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public Set<String> obtenerEdicionesAceptadas(String nombreEvento) throws IllegalArgumentException {
		Set<String> ediciones = ManejadorEvento.getInstance().getEdicionesDeEvento(nombreEvento);
		Set<String> resultado = new HashSet<String>();

		for (String edicion : ediciones)
			if (ManejadorEdicion.getInstance().esAceptada(edicion))
				resultado.add(edicion);

		return resultado;
	}

	@Override
	public List<String> getCategorias() {
		return ManejadorCategoria.getInstance().getNombres();
	}

	@Override
	public void altaRegistroAEventoPatrocinado(String nicknameAsistente, String nombreEdicion, int idTipoRegistro,
			LocalDateTime fechaRegistro, int idPatrocinio)
			throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException {
		ManejadorTipoRegistro mjdrTipoRegistro = ManejadorTipoRegistro.getInstance();
		ManejadorRegistro mjdrRegistro = ManejadorRegistro.getInstance();

		DTTipoRegistro tipoRegistro = mjdrTipoRegistro.obtener(idTipoRegistro);

		int cantRegistrosOcupados = mjdrRegistro.getCantRegistrosPorNombreEdicionYIdTipoRegistro(nombreEdicion,
				idTipoRegistro);

		boolean cuposSaturados = tipoRegistro.getCupo() == cantRegistrosOcupados;
		if (cuposSaturados)
			throw new NoHayCuposTipoRegistroException("Los cupos del tipo de registro ya estan saturados.");

		boolean yaEstaRegistrado = mjdrRegistro.estaRegistradoAsistenteAEdicion(nicknameAsistente, nombreEdicion);
		if (yaEstaRegistrado)
			throw new AsistenteYaEstaRegistradoException("El asistente ya esta registrado a esa edicion.");

		//cuando se da de alta un registro, se envia false para la asistencia ya que tiene que ser marcada por el asistente
		mjdrRegistro.addRegistro(idPatrocinio, idTipoRegistro, nicknameAsistente, nombreEdicion, new BigDecimal("0"),
				fechaRegistro, false);

	}

	@Override
	public List<DTEdicion> obtenerEdiciones() {
		return ManejadorEdicion.getInstance().obtenerEdiciones();
	}

	public Map<Integer, DTTipoRegistro> getTodosTipoRegistro() {
		ManejadorTipoRegistro mtr = ManejadorTipoRegistro.getInstance();
		return mtr.getTodos();
	}

	@Override
	public Map<String, DTEdicion> getEdiciones() {
		return ManejadorEdicion.getInstance().getTodos();
	}
	@Override
	public Map<String, DTEdicion> getTodosEdiciones() {
		ManejadorEdicion mjdrEdicion = ManejadorEdicion.getInstance();
		return mjdrEdicion.getTodos();
	}

	@Override
	public String obtenerNombreEventoDeEdicion(String nombreEdicion) {
		if (nombreEdicion == null || nombreEdicion.isBlank())
			return null;

		ManejadorEvento mjdrEvento = ManejadorEvento.getInstance();

		for (String nombreEvento : mjdrEvento.get().keySet()) {

			Set<String> ediciones = mjdrEvento.getEdicionesDeEvento(nombreEvento);
			if (ediciones != null && ediciones.contains(nombreEdicion)) {
				return nombreEvento;
			}
		}
		return null; // no se encontró ningún evento que tenga esa edición
	}

	@Override
	public BigDecimal obtenerCostoTipoRegistro(int idTipoRegistro) {
		if (idTipoRegistro <= 0) {
			throw new IllegalArgumentException("ID de tipo de registro inválido: " + idTipoRegistro);
		}

		ManejadorTipoRegistro mtr = ManejadorTipoRegistro.getInstance();
		DTTipoRegistro tipoRegistro = mtr.obtener(idTipoRegistro);
		if (tipoRegistro == null) {
			throw new IllegalArgumentException("No existe un tipo de registro con id " + idTipoRegistro);
		}

		BigDecimal costo = tipoRegistro.getCosto();
		if (costo == null) {
			throw new IllegalStateException("El costo del tipo de registro id " + idTipoRegistro + " es nulo");
		}

		return costo;
	}

	@Override
	public DTEdicion obtenerDTEdicion(String nombreEdicion) {
		if (nombreEdicion == null || nombreEdicion.isBlank()) {
			throw new IllegalArgumentException("Nombre de edición vacío");
		}
		return ManejadorEdicion.getInstance().obtener(nombreEdicion);
	}
	
	@Override
	public void marcarAsistencia(int idRegistro, boolean asistencia) {
	    boolean existe = ManejadorRegistro.getInstance().marcarAsistencia(idRegistro, asistencia);
	    if (!existe) {
	    	throw new IllegalArgumentException("No existe registro con id " + idRegistro);
	    }
	}
	
	@Override
	public void finalizarEvento(String nombreEvento) {
	    if (nombreEvento == null || nombreEvento.isBlank())
	        throw new IllegalArgumentException("Nombre de evento vacio");

	    boolean existe = ManejadorEvento.getInstance().setEstadoEvento(nombreEvento, EstadoEvento.FINALIZADO);
	    
	    if (!existe)
	        throw new IllegalArgumentException("No existe evento " + nombreEvento);
	}
	
	public void archivarEdicion(String nombreEdicion) {
		if (nombreEdicion == null || nombreEdicion.isBlank()) {
			throw new IllegalArgumentException("Nombre de edicion vacio");
		}
		ManejadorEdicion.getInstance().archivarEdicion(nombreEdicion);
	}
	
	public Set<String> obtenerEdicionesArchivadasOrganizador(String nombreOrganizador){//obtengo todas las ediciones y me quedo con las son del organizador y estan archivadas
		Map<String, DTEdicion> ediciones = ManejadorEdicion.getInstance().getTodos();
	    Set<String> resultado = ediciones.entrySet().stream()
	        .filter(e -> e.getValue().getNombreOrganizador().equals(nombreOrganizador)
	                && ManejadorEdicion.getInstance().estaArchivada(e.getKey()))
	        .map(Map.Entry::getKey)
	        .collect(Collectors.toSet());
	    return resultado;
	}
	
	public Set<String> obtenerEdicionesArchivadasEvento(String nombreEvento){
		Set<String> ediciones = ManejadorEvento.getInstance().getEdicionesDeEvento(nombreEvento);
		Set<String> resultado = new HashSet<String>();
		
		for (String edicion : ediciones)
			if (ManejadorEdicion.getInstance().estaArchivada(edicion))
				resultado.add(edicion);

		return resultado;
	}

}

