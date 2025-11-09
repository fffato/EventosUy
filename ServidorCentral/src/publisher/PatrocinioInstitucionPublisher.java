package publisher;

import java.math.BigDecimal;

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
    public void altaPatrocinio(
    		String nombreEdicion,
    		int idInstitucion,
    		NivelPatrocinio nivel,
            BigDecimal aporte,
            int idTipoRegistro,
            String fechaPlana,
            int cantidadEntradasPatrocinadas,
            String codigoPatrocinio,
            String nombreInstitucion)
            throws CostoExcedidoException, 
            PatrocinioYaExiste 
    {
        Factory.getInstance()
               .getControladorPatrocinioInstitucion()
	           .altaPatrocinio(
            		nombreEdicion, 
            		idInstitucion, 
            		nivel, 
            		aporte, 
            		idTipoRegistro,
                    DateUtils.toLocalDate(fechaPlana), 
                    cantidadEntradasPatrocinadas, 
                    codigoPatrocinio, 
                    nombreInstitucion
               );
    }

    @WebMethod
    public DTInstitucion[] obtenerInstituciones() {
        return Factory.getInstance()
        		      .getControladorPatrocinioInstitucion()
        		      .obtenerInstituciones()
        		      .toArray(new DTInstitucion[0]);
    }

    @WebMethod
    public DTTipoRegistro[] obtenerTiposRegistro() {
        return Factory.getInstance()
        		      .getControladorPatrocinioInstitucion()
        		      .obtenerTiposRegistro()
        		      .toArray(new DTTipoRegistro[0]);
    }

    @WebMethod
    public DTTipoRegistro[] obtenerTiposRegistroPorEdicion(String nombreEdicion) {
        return Factory.getInstance()
        		      .getControladorPatrocinioInstitucion()
                      .obtenerTiposRegistroPorEdicion(nombreEdicion)
                      .toArray(new DTTipoRegistro[0]);
    }

    @WebMethod
    public DTEdicion obtenerDTEdicion(String nombreEdicion) { 
        return Factory.getInstance().getControladorPatrocinioInstitucion().obtenerDTEdicion(nombreEdicion);
    }

    @WebMethod
    public DTPatrocinio obtenerPatrocinioPorId(int idPatrocinio) throws IllegalArgumentException {
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerPatrocinioPorId(idPatrocinio);
    }

    @WebMethod
    public int obtenerIdPatrocinioPorCodigoPromocional(String codigoPromocional) {
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerIdPatrocinioPorCodigoPromocional(codigoPromocional);
    }

    @WebMethod
    public DTPatrocinio[] obtenerPatrociniosIdInstitucion(int idInstitucion) {
        return Factory.getInstance()
        		      .getControladorPatrocinioInstitucion()
                      .obtenerPatrociniosIdInstitucion(idInstitucion)
                      .toArray(new DTPatrocinio[0]);
    }
   
}

