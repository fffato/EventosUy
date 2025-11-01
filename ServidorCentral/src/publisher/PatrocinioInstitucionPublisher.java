package publisher;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import config.Env;
import datatypes.DTEdicion;
import datatypes.DTInstitucion;
import datatypes.DTPatrocinio;
import datatypes.DTTipoRegistro;
import datatypes.NivelPatrocinio;
import excepciones.CostoExcedidoException;
import excepciones.InstitucionYaExisteExcepcion;
import excepciones.PatrocinioYaExiste;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.ParameterStyle;
import jakarta.jws.soap.SOAPBinding.Style;
import jakarta.xml.ws.Endpoint;
import logica.Factory;

@WebService
@SOAPBinding(style = Style.RPC, parameterStyle = ParameterStyle.WRAPPED)
public class PatrocinioInstitucionPublisher {
	private Endpoint endpoint;
    private final String name = "pat-inst-pub";
    
    public PatrocinioInstitucionPublisher() {}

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
    public void altaInstitucion(String nombre, String website, String descripcion, String img)
            throws InstitucionYaExisteExcepcion {
        Factory.getInstance().getControladorPatrocinioInstitucion()
            .altaInstitucion(nombre, website, descripcion, img);
    }

    @WebMethod
    public void altaPatrocinio(String nombreEdicion, int idInstitucion, NivelPatrocinio nivel,
            BigDecimal aporte, int idTipoRegistro, LocalDate fecha, int cantidadEntradasPatrocinadas,
            String codigoPatrocinio, String nombreInstitucion)
            throws CostoExcedidoException, PatrocinioYaExiste {
        Factory.getInstance().getControladorPatrocinioInstitucion()
            .altaPatrocinio(nombreEdicion, idInstitucion, nivel, aporte, idTipoRegistro,
                    fecha, cantidadEntradasPatrocinadas, codigoPatrocinio, nombreInstitucion);
    }

    /*
    @WebMethod
    public DTPatrocinio obtenerDetalles(int idInstitucion, String nombreEdicion) {
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerDetalles(idInstitucion, nombreEdicion);
    }
    */

    @WebMethod
    public ArrayList<DTInstitucion> obtenerInstituciones() {
        return (ArrayList<DTInstitucion>) Factory.getInstance().getControladorPatrocinioInstitucion().obtenerInstituciones();
    }

    @WebMethod
    public ArrayList<DTTipoRegistro> obtenerTiposRegistro() {
        return (ArrayList<DTTipoRegistro>) Factory.getInstance().getControladorPatrocinioInstitucion().obtenerTiposRegistro();
    }

/*
    @WebMethod
    public HashMap<String, ArrayList<String>> listarEventosYEdiciones() {
    	HashMap<String, ArrayList<String>> eventosYEdiciones = new HashMap<String, ArrayList<String>>();
    	Map<String, List<String>> eventosYEdicionesSinCast = 
    			Factory
    			.getInstance()
    			.getControladorPatrocinioInstitucion()
    			.listarEventosYEdiciones();
    	
    	for (String nombreEvento : eventosYEdicionesSinCast.keySet())
    		eventosYEdiciones.put(
    				nombreEvento, 
    				new ArrayList<String>(eventosYEdicionesSinCast.get(nombreEvento))
    			);
    	
        return eventosYEdiciones;
    }
*/

    @WebMethod
    public ArrayList<DTTipoRegistro> obtenerTiposRegistroPorEdicion(String nombreEdicion) { //edicionesservlet
        return (ArrayList<DTTipoRegistro>) Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerTiposRegistroPorEdicion(nombreEdicion);
    }

    @WebMethod
    public DTEdicion obtenerDTEdicion(String nombreEdicion) { 
        return Factory.getInstance().getControladorPatrocinioInstitucion().obtenerDTEdicion(nombreEdicion);
    }

    /*
    @WebMethod
    public ArrayList<DTPatrocinio> obtenerPatrocinios() {
        return (ArrayList<DTPatrocinio>) Factory.getInstance().getControladorPatrocinioInstitucion().obtenerPatrocinios();
    }
    */

    @WebMethod
    public DTPatrocinio obtenerPatrocinioPorId(int idPatrocinio) throws IllegalArgumentException { //edicionesservlet
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerPatrocinioPorId(idPatrocinio);
    }

    /*
    @WebMethod
    public DTPatrocinio obtenerPatrocinioPorInstitucionEvento(int idInstitucion, String nombreEdicion)
            throws IllegalArgumentException {
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerPatrocinioPorInstitucionEvento(idInstitucion, nombreEdicion);
    }
    */

    @WebMethod
    public int obtenerIdPatrocinioPorCodigoPromocional(String codigoPromocional) { //edicionesservlet
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerIdPatrocinioPorCodigoPromocional(codigoPromocional);
    }

    @WebMethod
    public ArrayList<DTPatrocinio> obtenerPatrociniosIdInstitucion(int idInstitucion) { //patrociniosservlet
        return (ArrayList<DTPatrocinio>) Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerPatrociniosIdInstitucion(idInstitucion);
    }
}

