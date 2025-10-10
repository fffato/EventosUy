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
import excepciones.AsistenteYaEstaRegistradoException;
import excepciones.NoHayCuposTipoRegistroException;
import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEdicionYaExiste;
import excepciones.NombreEventoExistenteException;
import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;

public class ControladorEventoImpl implements ControladorEvento {

	public ControladorEventoImpl() {}

	
	public void AltaDeEvento(String nombre, String descripcion, String sigla, LocalDate fechaAlta, Set<String> categorias, String img) throws NombreEventoExistenteException {
		ManejadorEvento manejadorEvento = ManejadorEvento.getInstance();
		if(!manejadorEvento.Existe(nombre)) {
			manejadorEvento.Crear(nombre, descripcion, sigla, fechaAlta, categorias, img); //crea y agrega al manejdaor el evento creado
		}else {throw  new NombreEventoExistenteException ("Ya existe un evento de nombre  "+nombre); }
		
	}
	
	
	public void AltaDeCategoria(String nombre)throws NombreCategoriaExistenteException{
		ManejadorCategoria manejadorCategoria = ManejadorCategoria.getInstance();
		if(manejadorCategoria.Existe(nombre))
			throw new NombreCategoriaExistenteException("Ya existe una categoria de nombre "+nombre);
		
		manejadorCategoria.Crear(nombre);				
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
		DTEdicionExtendido dtresu= null; 
		
		ManejadorEdicion me = ManejadorEdicion.getInstance();
		DTEdicion dt = me.Obtener(nomEdicion);
		if(dt!=null) {
		ManejadorRegistro mr = ManejadorRegistro.getInstance();
		List<DTRegistro> regs = mr.getRegistrosDeEdicion(nomEdicion);
		
		ManejadorPatrocinio mp = ManejadorPatrocinio.getInstance();
		List<DTPatrocinio> patrocinios = mp.getPatrociniosPorNombreEdicion(nomEdicion);
		
		Set<Integer> idstpr = dt.getTiposRegistro();//obtengo los id's de tiporegistro
		List<DTTipoRegistro> tiposreg = new ArrayList<>();
		ManejadorTipoRegistro mtp = ManejadorTipoRegistro.getInstance(); //para cada id busca el DTTipoRegistro
		for(Integer id: idstpr) {
			DTTipoRegistro dtt = mtp.obtener(id);
			tiposreg.add(dtt);
			
		}
		dtresu = new DTEdicionExtendido(dt,tiposreg,regs,patrocinios);

		}
		return dtresu;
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
	public void AltaDeTipoDeRegistro(String nombre, String descripcion,
                                     BigDecimal costo, int cupo, 
                                     String nombreEdicion)
                                     throws NombreTipoDeRegistroParaEdicionExistenteException {
        if (ManejadorEdicion.getInstance().edicionTieneTipo(nombreEdicion, nombre))
            throw new NombreTipoDeRegistroParaEdicionExistenteException(
                "Ya existe el tipo '" + nombre + "' en la edición '" + nombreEdicion + "'."
            );

        int id = ManejadorTipoRegistro.getInstance().crear(nombre, descripcion, costo, cupo, nombreEdicion);
        ManejadorEdicion.getInstance().agregarTipoAEdicion(nombreEdicion, id);
	}

    public void AltaDeEdicion(String nombreEvento, String nicknameOrganizador,
                              String nombreEdicion, String sigla, String ciudad,
                              String pais, LocalDateTime inicio, LocalDateTime fin,
                              LocalDateTime fechaCreacion, String img)
                              throws NombreEdicionYaExiste {
        ManejadorEdicion manejadorEdicion = ManejadorEdicion.getInstance();
        if (manejadorEdicion.existe(nombreEdicion))
            throw new NombreEdicionYaExiste("La edicion " + nombreEdicion + " ya existe.");

        if (inicio.compareTo(fin) > 0)
            throw new IllegalArgumentException("La fecha de inicio debe ser anterior a la de fin");

        manejadorEdicion.crear(
            nombreEdicion, sigla, 
            inicio, fin,
            ciudad, pais,
            nicknameOrganizador, fechaCreacion, img
        );

        ManejadorEvento.getInstance().AgregarEdicionAEvento(nombreEvento, nombreEdicion);
        ManejadorUsuario.getInstance().agregarEdicionAOrganizador(nicknameOrganizador, nombreEdicion);

    }
	
	//funciones para consulta de tipo de registro: 

    public List<DTTipoRegistro> listarTiposRegistroDeEdicion(String nombreEdicion) {
    	ManejadorEdicion manejadorEdicion = ManejadorEdicion.getInstance();
        return manejadorEdicion.getTiposRegistroDeEdicion(nombreEdicion);

    }
    
	public boolean existeEvento() { return true;} //prueba para los merge)
	
    public void AltaRegistroAEvento(String nicknameAsistente, String nombreEdicion, int idTipoRegistro, LocalDateTime fechaRegistro, BigDecimal costo) 
            throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException {
        int NO_PATROCINIO = -1; 

        ManejadorTipoRegistro mjdrTipoRegistro = ManejadorTipoRegistro.getInstance();
        ManejadorRegistro mjdrRegistro = ManejadorRegistro.getInstance();

        DTTipoRegistro tipoRegistro = mjdrTipoRegistro.obtener(idTipoRegistro);

        int cantRegistrosOcupados = mjdrRegistro.getCantRegistrosPorNombreEdicionYIdTipoRegistro(nombreEdicion, idTipoRegistro);

        boolean cuposSaturados = tipoRegistro.getCupo() == cantRegistrosOcupados;
        if (cuposSaturados)
            throw new NoHayCuposTipoRegistroException("Los cupos del tipo de registro ya estan saturados.");

        boolean yaEstaRegistrado = mjdrRegistro.estaRegistradoAsistenteAEdicion(nicknameAsistente, nombreEdicion);
        if (yaEstaRegistrado)
            throw new AsistenteYaEstaRegistradoException("El asistente ya esta registrado a esa edicion.");
        
        mjdrRegistro.addRegistro(
            NO_PATROCINIO, idTipoRegistro, 
            nicknameAsistente, nombreEdicion,
            tipoRegistro.getCosto(), fechaRegistro
        );
    }

    public DTDatosRegistroAEdicionDeEvento GetDatosRegistroAEdicionDeEvento() {
        return new DTDatosRegistroAEdicionDeEvento(
            ManejadorEvento.getInstance().Get(),
            ManejadorEdicion.getInstance().getTodos(),
            ManejadorTipoRegistro.getInstance().getTodos(),
            ManejadorUsuario.getInstance().getAsistentes()
        );
    }

    public DTConsultaRegistroAEvento ConsultaRegistroAEvento() {
        ManejadorUsuario mjdrUsuarios = ManejadorUsuario.getInstance();
        ManejadorRegistro mjdrRegistros = ManejadorRegistro.getInstance();

        Map<String, DTAsistente> asistentes = mjdrUsuarios.getAsistentes();
        Map<String, List<DTRegistro>> registrosDeUsuario = new HashMap<>();

        for (String nickname : asistentes.keySet())
            registrosDeUsuario.put(nickname, mjdrRegistros.getRegistrosDeAsistente(nickname));

        return new DTConsultaRegistroAEvento(asistentes, registrosDeUsuario, ManejadorTipoRegistro.getInstance().getTodos());
    }
    
    public DTAltaEdicionEvento GetDatosAltaEdicionEvento() {
    	return new DTAltaEdicionEvento(
    		ManejadorUsuario.getInstance().getOrganizadores(),
    		ManejadorEvento.getInstance().Get()
    	);
    }
    
    public Map<String,DTEdicion> getEdiciones(String nombre){
    	ManejadorEvento mjdrEvent = ManejadorEvento.getInstance();
    	ManejadorEdicion mjdrEdi = ManejadorEdicion.getInstance();
    	DTEvento event = mjdrEvent.Obtener(nombre);
    	Map<String,DTEdicion> ediciones = new HashMap<>();
    	Set<String> edis = event.getEdiciones();
    	for(String ed:edis) {
    		DTEdicion edi = mjdrEdi.Obtener(ed);
    		ediciones.put(ed, edi);
    	}
    	return ediciones;
    }

	@Override
	public void ActualizarEstadoEdicion(String edicion, EstadoEdicion nuevoEstado) {
		try {
			ManejadorEdicion.getInstance().setEstadoEdicion(edicion, nuevoEstado);
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public Set<String> ObtenerEdicionesAceptadas(String nombreEvento) throws IllegalArgumentException {
		Set<String> ediciones = ManejadorEvento.getInstance().GetEdicionesDeEvento(nombreEvento);
		Set<String> resultado = new HashSet<String>();
	
		for (String edicion : ediciones)
			if (ManejadorEdicion.getInstance().EsAceptada(edicion))
				resultado.add(edicion);
		 
		return resultado;
	}

	@Override
	public List<String> GetCategorias() {
		return ManejadorCategoria.getInstance().GetNombres();
	}

	@Override
	public void AltaRegistroAEventoPatrocinado(String nicknameAsistente, String nombreEdicion, int idTipoRegistro,
			LocalDateTime fechaRegistro, int idPatrocinio)
			throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException {
        ManejadorTipoRegistro mjdrTipoRegistro = ManejadorTipoRegistro.getInstance();
        ManejadorRegistro mjdrRegistro = ManejadorRegistro.getInstance();

        DTTipoRegistro tipoRegistro = mjdrTipoRegistro.obtener(idTipoRegistro);

        int cantRegistrosOcupados = mjdrRegistro.getCantRegistrosPorNombreEdicionYIdTipoRegistro(nombreEdicion, idTipoRegistro);

        boolean cuposSaturados = tipoRegistro.getCupo() == cantRegistrosOcupados;
        if (cuposSaturados)
            throw new NoHayCuposTipoRegistroException("Los cupos del tipo de registro ya estan saturados.");

        boolean yaEstaRegistrado = mjdrRegistro.estaRegistradoAsistenteAEdicion(nicknameAsistente, nombreEdicion);
        if (yaEstaRegistrado)
            throw new AsistenteYaEstaRegistradoException("El asistente ya esta registrado a esa edicion.");
        
        mjdrRegistro.addRegistro(
            idPatrocinio, idTipoRegistro, 
            nicknameAsistente, nombreEdicion,
            new BigDecimal("0"), fechaRegistro
        );
		
	}

	@Override
	public List<DTEdicion> ObtenerEdiciones() {
		return ManejadorEdicion.getInstance().ObtenerEdiciones();
	}

	public Map<Integer, DTTipoRegistro> getTodosTipoRegistro() {
		ManejadorTipoRegistro mtr = ManejadorTipoRegistro.getInstance();
		return mtr.getTodos();
	}

	@Override
	public Map<String, DTEdicion> getTodosEdiciones() {
		ManejadorEdicion me = ManejadorEdicion.getInstance();
		return me.getTodos();
	}

	

	
	@Override
	public String obtenerNombreEventoDeEdicion(String nombreEdicion) {
	    if (nombreEdicion == null || nombreEdicion.isBlank()) return null;

	    ManejadorEvento me = ManejadorEvento.getInstance();

	    for (String nombreEvento : me.Get().keySet()) {

	        Set<String> ediciones = me.GetEdicionesDeEvento(nombreEvento);
	        if (ediciones != null && ediciones.contains(nombreEdicion)) {
	            return nombreEvento; 
	        }
	    }
	    return null; // no se encontró ningún evento que tenga esa edición
	}
	
	@Override
	public BigDecimal obtenerCostoTipoRegistro(int id) {
	    if (id <= 0) {
	        throw new IllegalArgumentException("ID de tipo de registro inválido: " + id);
	    }

	    ManejadorTipoRegistro mtr = ManejadorTipoRegistro.getInstance();
	    DTTipoRegistro tr = mtr.obtener(id);
	    if (tr == null) {
	        throw new IllegalArgumentException("No existe un tipo de registro con id " + id);
	    }

	    BigDecimal costo = tr.getCosto();
	    if (costo == null) {
	        throw new IllegalStateException("El costo del tipo de registro id " + id + " es nulo");
	    }

	    return costo;
	}
	
	@Override
	public DTEdicion obtenerDTEdicion(String nombreEdicion) {
	    if (nombreEdicion == null || nombreEdicion.isBlank()) {
	        throw new IllegalArgumentException("Nombre de edición vacío");
	    }
	    return ManejadorEdicion.getInstance().Obtener(nombreEdicion);
	}
}
