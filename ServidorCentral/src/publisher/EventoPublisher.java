package publisher;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import config.Env;
import datatypes.DTAltaEdicionEvento;
import datatypes.DTCategoria;
import datatypes.DTConsultaRegistroAEvento;
import datatypes.DTDatosRegistroAEdicionDeEvento;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTEvento;
import datatypes.DTParEdicion;
import datatypes.DTParEvento;
import datatypes.DTParTipoRegistro;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;
import excepciones.AsistenteYaEstaRegistradoException;
import excepciones.NoHayCuposTipoRegistroException;
import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEdicionYaExiste;
import excepciones.NombreEventoExistenteException;
import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.ParameterStyle;
import jakarta.jws.soap.SOAPBinding.Style;
import jakarta.xml.ws.Endpoint;
import logica.Factory;

@WebService
@SOAPBinding(style = Style.RPC, parameterStyle = ParameterStyle.WRAPPED)
public class EventoPublisher {
	private Endpoint endpoint;
    private final String name = "evento-pub";
    
    public EventoPublisher() {}

    @WebMethod(exclude = true)
    public void publish() {
        String addr = Env.get("HTTP_PREFIX") + Env.get("HOSTNAME") 
            + ":" + Env.get("PORT") + "/" + name;
        endpoint = Endpoint.publish(addr, this);
    }

    @WebMethod(exclude = true)
	public Endpoint getEndpoint() {
		return endpoint;
	}

    @WebMethod
    public void altaDeEvento(String nombre, String descripcion, String sigla,
            LocalDate fechaAlta, ArrayList<String> categorias, String img)
            throws NombreEventoExistenteException { //eventosservlet
    	Set<String> categoriasSet = new HashSet<String>();
    	for (String categoria : categorias)
    		categoriasSet.add(categoria);
    	
        Factory.getInstance().getControladorEventoImpl()
            .altaDeEvento(nombre, descripcion, sigla, fechaAlta, categoriasSet, img);
    } 

/*
    @WebMethod
    public void altaDeCategoria(String nombre)
            throws NombreCategoriaExistenteException {
        Factory.getInstance().getControladorEventoImpl()
            .altaDeCategoria(nombre);
    }
*/
    @WebMethod
    public ArrayList<DTParEvento> obtenerEventos() { //en ediciones
    	
       	Map<String, DTEvento> base = Factory.getInstance().getControladorEventoImpl().obtenerEventos();
    	ArrayList<DTParEvento> res = new ArrayList<>();
    	
    	    if (base != null) {
    	        for (Map.Entry<String, DTEvento> e : base.entrySet()) {
    	            res.add(new DTParEvento(e.getKey(), e.getValue()));
    	        }
    	    }
    	    return res; 
    } //DTParEvento para crear ArrayList<DTParEventos>

/*
    @WebMethod
    public HashMap<String, DTCategoria> obtenerCategorias() {
        return (HashMap<String, DTCategoria>) Factory.getInstance().getControladorEventoImpl().obtenerCategorias();
    } //DtParCategoria
*/
    
/*
    @WebMethod
    public DTEvento consultaDeEvento(String nombre) {
        return Factory.getInstance().getControladorEventoImpl().consultaDeEvento(nombre);
    } 
*/
    
    @WebMethod
    public DTEdicionExtendido obtenerDTExtendidoEdicion(String nombreEdicion) { //en ediciones
        return Factory.getInstance().getControladorEventoImpl()
            .obtenerDTExtendidoEdicion(nombreEdicion);
    }

/*
    @WebMethod
    public ArrayList<String> listarEventos() {
        return new ArrayList<>(Factory.getInstance().getControladorEventoImpl().listarEventos());
    }
*/
    
/*
    @WebMethod
    public ArrayList<String> obtenerEdicionesPorEvento(String nombreEvento) {
        return new ArrayList<>(Factory.getInstance().getControladorEventoImpl().obtenerEdiciones(nombreEvento));
    }
*/

    @WebMethod
    public void altaDeTipoDeRegistro(String nombre, String descripcion,
            BigDecimal costo, int cupo, String nombreEdicion)
            throws NombreTipoDeRegistroParaEdicionExistenteException { //en ediciones
        Factory.getInstance().getControladorEventoImpl()
            .altaDeTipoDeRegistro(nombre, descripcion, costo, cupo, nombreEdicion);
    }

    @WebMethod
    public void altaRegistroAEvento(String nicknameAsistente, String nombreEdicion,
            int idTipoRegistro, LocalDateTime fechaRegistro, BigDecimal costo)
            throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException { //en ediciones
        Factory.getInstance().getControladorEventoImpl()
            .altaRegistroAEvento(nicknameAsistente, nombreEdicion, idTipoRegistro, fechaRegistro, costo);
    }

/*
    @WebMethod
    public DTDatosRegistroAEdicionDeEvento getDatosRegistroAEdicionDeEvento() {
        return Factory.getInstance().getControladorEventoImpl().getDatosRegistroAEdicionDeEvento();
    }
*/

/*
    @WebMethod
    public DTConsultaRegistroAEvento consultaRegistroAEvento() {
        return Factory.getInstance().getControladorEventoImpl().consultaRegistroAEvento();
    }
*/

    @WebMethod
    public void altaDeEdicion(String nombreEvento, String nicknameOrganizador,
            String nombreEdicion, String sigla, String ciudad, String pais,
            LocalDateTime inicio, LocalDateTime fin, LocalDateTime fechaCreacion,
            String img, String urlVideo)
            throws NombreEdicionYaExiste { //eventosservlet
        Factory.getInstance().getControladorEventoImpl()
            .altaDeEdicion(nombreEvento, nicknameOrganizador, nombreEdicion, sigla,
                    ciudad, pais, inicio, fin, fechaCreacion, img, urlVideo);
    }

/*    
    @WebMethod
    public ArrayList<DTTipoRegistro> listarTiposRegistroDeEdicion(String nombreEdicion) {
        return (ArrayList<DTTipoRegistro>) Factory.getInstance().getControladorEventoImpl()
            .listarTiposRegistroDeEdicion(nombreEdicion);
    }
*/

/*
    @WebMethod
    public DTAltaEdicionEvento getDatosAltaEdicionEvento() {
        return Factory.getInstance().getControladorEventoImpl().getDatosAltaEdicionEvento();
    }
*/

/*
    @WebMethod
    public HashMap<String, DTEdicion> getEdicionesPorNombreEvento(String nombre) {
        return (HashMap<String, DTEdicion>) Factory.getInstance().getControladorEventoImpl().getEdiciones(nombre);
    }
*/
    
/*
    @WebMethod
    public ArrayList<String> obtenerEdicionesAceptadas(String nombreEvento)
            throws IllegalArgumentException {
        return new ArrayList<>(Factory.getInstance().getControladorEventoImpl()
            .obtenerEdicionesAceptadas(nombreEvento));
    }
*/

    @WebMethod
    public ArrayList<DTParEdicion> getEdiciones() { //usuariosservlet 
    	
       	Map<String, DTEdicion> base = Factory.getInstance().getControladorEventoImpl().getEdiciones();
    	ArrayList<DTParEdicion> res = new ArrayList<>();
    	
    	    if (base != null) {
    	        for (Map.Entry<String, DTEdicion> e : base.entrySet()) {
    	            res.add(new DTParEdicion(e.getKey(), e.getValue()));
    	        }
    	    }
    	    return res; 
    }

/*
    @WebMethod
    public void actualizarEstadoEdicion(String edicion, EstadoEdicion nuevoEstado) {
        Factory.getInstance().getControladorEventoImpl()
            .actualizarEstadoEdicion(edicion, nuevoEstado);
    }
*/

    @WebMethod
    public ArrayList<String> getCategorias() { //eventosservlet, patrociniosservlet, ...
        return (ArrayList<String>) Factory.getInstance().getControladorEventoImpl().getCategorias();
    }

    @WebMethod
    public void altaRegistroAEventoPatrocinado(String nicknameAsistente,
            String nombreEdicion, int idTipoRegistro, LocalDateTime fechaRegistro,
            int idPatrocinio)
            throws NoHayCuposTipoRegistroException, AsistenteYaEstaRegistradoException {
        Factory.getInstance().getControladorEventoImpl()
            .altaRegistroAEventoPatrocinado(nicknameAsistente, nombreEdicion,
                    idTipoRegistro, fechaRegistro, idPatrocinio);
    }

    @WebMethod
    public ArrayList<DTEdicion> obtenerEdiciones() { //en eventosservlet
        return (ArrayList<DTEdicion>) Factory.getInstance().getControladorEventoImpl().obtenerEdiciones();
    }

    @WebMethod
    public ArrayList<DTParTipoRegistro> getTodosTipoRegistro() { //ediciones
    	
    	Map<Integer, DTTipoRegistro> base = Factory.getInstance().getControladorEventoImpl().getTodosTipoRegistro();
    	ArrayList<DTParTipoRegistro> res = new ArrayList<>();
    	
    	    if (base != null) {
    	        for (Map.Entry<Integer, DTTipoRegistro> e : base.entrySet()) {
    	            res.add(new DTParTipoRegistro(e.getKey(), e.getValue()));
    	        }
    	    }
    	    return res; 
    }//DTParTipoRegistro para crear List<DTParTipoRegistro>

    @WebMethod
    public ArrayList<DTParEdicion> getTodosEdiciones() { //usuarios
    	Map<String, DTEdicion> base = Factory.getInstance().getControladorEventoImpl().getTodosEdiciones();
    	ArrayList<DTParEdicion> res = new ArrayList<>();
    	
    	    if (base != null) {
    	        for (Map.Entry<String, DTEdicion> e : base.entrySet()) {
    	            res.add(new DTParEdicion(e.getKey(), e.getValue()));
    	        }
    	    }
    	    return res; 
    }

    @WebMethod
    public String obtenerNombreEventoDeEdicion(String nombreEdicion) { //ediciones
        return Factory.getInstance().getControladorEventoImpl()
            .obtenerNombreEventoDeEdicion(nombreEdicion);
    }

    @WebMethod
    public BigDecimal obtenerCostoTipoRegistro(int idTipoRegistro) { //ediciones
        return Factory.getInstance().getControladorEventoImpl()
            .obtenerCostoTipoRegistro(idTipoRegistro);
    }

    @WebMethod
    public DTEdicion obtenerDTEdicion(String nombreEdicion) { //ediciones
        return Factory.getInstance().getControladorEventoImpl().obtenerDTEdicion(nombreEdicion);
    }

    @WebMethod
    public void marcarAsistencia(int idRegistro, boolean asistencia) {
        Factory.getInstance().getControladorEventoImpl().marcarAsistencia(idRegistro, asistencia);
    }

    @WebMethod
    public void finalizarEvento(String evento) throws IllegalArgumentException {
        Factory.getInstance().getControladorEventoImpl().finalizarEvento(evento);
    }

    @WebMethod
    public void archivarEdicion(String edicion) throws IllegalArgumentException {
        Factory.getInstance().getControladorEventoImpl().archivarEdicion(edicion);
    }

    @WebMethod
    public ArrayList<DTEdicion> obtenerEdicionesArchivadasPorOrganizador(String organizador)
            throws IllegalArgumentException {
        return (ArrayList<DTEdicion>) Factory.getInstance().getControladorEventoImpl()
            .obtenerEdicionesArchivadasPorOrganizador(organizador);
    }

    @WebMethod
    public ArrayList<DTEdicion> obtenerEdicionesArchivadasPorEvento(String evento)
            throws IllegalArgumentException {
        return (ArrayList<DTEdicion>) Factory.getInstance().getControladorEventoImpl()
            .obtenerEdicionesArchivadasPorEvento(evento);
    }

    @WebMethod
    public void agregarVisita(String evento) throws IllegalArgumentException {
        Factory.getInstance().getControladorEventoImpl().agregarVisita(evento);
    }

    @WebMethod
    public ArrayList<DTEvento> obtenerEventosMasVisitados(int cantidad)
            throws IllegalArgumentException {
        return (ArrayList<DTEvento>) Factory.getInstance().getControladorEventoImpl()
            .obtenerEventosMasVisitados(cantidad);
    }

}

