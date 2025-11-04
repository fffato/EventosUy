package publisher;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import config.Env;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTEvento;
import datatypes.DTParEdicion;
import datatypes.DTTipoRegistro;
import excepciones.AsistenteYaEstaRegistradoException;
import excepciones.NoHayCuposTipoRegistroException;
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
    private String name = "evento-pub";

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
    public void altaDeEvento(
    		String nombre,
    		String descripcion,
    		String sigla,
            String fechaAlta,
            String[] categorias,
            String img)
            throws NombreEventoExistenteException 
    { //eventosservlet
    	Set<String> categoriasSet = new HashSet<String>();
    	for (String categoria : categorias)
    		categoriasSet.add(categoria);
    	
        Factory.getInstance().getControladorEventoImpl()
            .altaDeEvento(
            		nombre, 
            		descripcion, 
            		sigla, 
            		DateUtils.toLocalDate(fechaAlta), 
            		categoriasSet, 
            		img
            	);
    } 
    
    /**
     * Devuelve todos los Eventos en el sistema.
     * @return Un Array de {@link DTEvento}.
     */
    @WebMethod
    public DTEvento[] obtenerEventos() {
       	return Factory.getInstance()
       			      .getControladorEventoImpl()
       			      .obtenerEventos()
       			      .values()
       			      .toArray(new DTEvento[0]);
    }
    
    @WebMethod
    public DTEdicionExtendido obtenerDTExtendidoEdicion(String nombreEdicion) {
        return Factory.getInstance().getControladorEventoImpl()
            .obtenerDTExtendidoEdicion(nombreEdicion);
    }

    @WebMethod
    public void altaDeTipoDeRegistro(
    		String nombre,
    		String descripcion,
            BigDecimal costo,
            int cupo,
            String nombreEdicion)
            throws NombreTipoDeRegistroParaEdicionExistenteException 
    {
        Factory.getInstance().getControladorEventoImpl()
            .altaDeTipoDeRegistro(nombre, descripcion, costo, cupo, nombreEdicion);
    }

    @WebMethod
    public void altaRegistroAEvento(
    		String nicknameAsistente,
    		String nombreEdicion,
            int idTipoRegistro,
            String fechaRegistro,
            BigDecimal costo)
            throws NoHayCuposTipoRegistroException,
            AsistenteYaEstaRegistradoException 
    {
        Factory.getInstance()
               .getControladorEventoImpl()
               .altaRegistroAEvento(
            		   nicknameAsistente, 
            		   nombreEdicion, 
            		   idTipoRegistro, 
            		   DateUtils.toLocalDateTime(fechaRegistro), 
            		   costo
                );
    }

    @WebMethod
    public void altaDeEdicion(
    		String nombreEvento,
    		String nicknameOrganizador,
            String nombreEdicion,
            String sigla,
            String ciudad,
            String pais,
            String inicio,
            String fin,
            String fechaCreacion,
            String img,
            String urlVideo)
            throws NombreEdicionYaExiste 
    {
        Factory.getInstance().getControladorEventoImpl()
            .altaDeEdicion(
            		nombreEvento, 
            		nicknameOrganizador, 
            		nombreEdicion, 
            		sigla,
                    ciudad, 
                    pais, 
                    DateUtils.toLocalDateTime(inicio), 
                    DateUtils.toLocalDateTime(fin), 
                    DateUtils.toLocalDateTime(fechaCreacion), 
                    img, 
                    urlVideo
                  );
    }

    /**
     * Devuelve todas las ediciones en el sistema.
     * @return Un array de {@link DTParEdicion}, representando un Map con clave
     *         el nombre de la Ediciones y valor {@link DTEdicion} respectivo.
     */
    @WebMethod
    public DTEdicion[] getEdiciones() { 
       	return Factory.getInstance()
       			      .getControladorEventoImpl()
       			      .getEdiciones()
       			      .values()
       			      .toArray(new DTEdicion[0]);
    }

    /**
     * Devuelve todas las categorias en el sistema.
     * @return Un Array de Strings, los nombres de las categorias.
     */
    @WebMethod
    public String[] getCategorias() {
        return Factory.getInstance()
        		      .getControladorEventoImpl()
        		      .getCategorias()
        		      .toArray(new String[0]);
    }

    @WebMethod
    public void altaRegistroAEventoPatrocinado(
    		String nicknameAsistente,
            String nombreEdicion,
            int idTipoRegistro,
            String fechaRegistro,
            int idPatrocinio)
            throws NoHayCuposTipoRegistroException, 
            AsistenteYaEstaRegistradoException 
    {
        Factory.getInstance()
               .getControladorEventoImpl()
               .altaRegistroAEventoPatrocinado(
            		   nicknameAsistente,
            		   nombreEdicion,
                       idTipoRegistro,
                       DateUtils.toLocalDateTime(fechaRegistro), 
                       idPatrocinio
               );
    }

    /**
     * Devuelve todas las ediciones en el sistema.
     * @return un Array de {@link DTEdicion}.
     */
    @WebMethod
    public DTEdicion[] obtenerEdiciones() {
        return Factory.getInstance()
        		      .getControladorEventoImpl()
        		      .obtenerEdiciones()
        		      .toArray(new DTEdicion[0]);
    }

    /**
     * Devuelve todos los Tipos de Registro en el sistema.
     * @return Un Array de {@link DTTipoRegistro}
     */
    @WebMethod
    public DTTipoRegistro[] getTodosTipoRegistro() {
	    return Factory.getInstance()
	    		      .getControladorEventoImpl()
	    		      .getTodosTipoRegistro()
	    		      .values()
	    		      .toArray(new DTTipoRegistro[0]); 
    }

    /**
     * Devuelve todas las Ediciones en el sistema.
     * @return Un array de {@link DTEdicion}
     */
    @WebMethod
    public DTEdicion[] getTodosEdiciones() {
    	return Factory.getInstance()
    	       .getControladorEventoImpl()
    	       .getTodosEdiciones()
    	       .values()
    	       .toArray(new DTEdicion[0]);
    }

    @WebMethod
    public String obtenerNombreEventoDeEdicion(String nombreEdicion) {
        return Factory.getInstance().getControladorEventoImpl()
            .obtenerNombreEventoDeEdicion(nombreEdicion);
    }

    @WebMethod
    public BigDecimal obtenerCostoTipoRegistro(int idTipoRegistro) {
        return Factory.getInstance().getControladorEventoImpl()
            .obtenerCostoTipoRegistro(idTipoRegistro);
    }

    @WebMethod
    public DTEdicion obtenerDTEdicion(String nombreEdicion) {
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
    public DTEdicion[] obtenerEdicionesArchivadasPorOrganizador(String organizador)
            throws IllegalArgumentException {
        return Factory.getInstance()
        		      .getControladorEventoImpl()
                      .obtenerEdicionesArchivadasPorOrganizador(organizador)
                      .toArray(new DTEdicion[0]);
    }

    @WebMethod
    public DTEdicion[] obtenerEdicionesArchivadasPorEvento(String evento)
            throws IllegalArgumentException {
        return Factory.getInstance()
        		      .getControladorEventoImpl()
                      .obtenerEdicionesArchivadasPorEvento(evento)
                      .toArray(new DTEdicion[0]);
    }

    @WebMethod
    public void agregarVisita(String evento) throws IllegalArgumentException {
        Factory.getInstance().getControladorEventoImpl().agregarVisita(evento);
    }

    @WebMethod
    public DTEvento[] obtenerEventosMasVisitados(int cantidad)
            throws IllegalArgumentException 
    {
        return Factory.getInstance()
        		      .getControladorEventoImpl()
                      .obtenerEventosMasVisitados(cantidad)
                      .toArray(new DTEvento[0]);
    }
    
}

