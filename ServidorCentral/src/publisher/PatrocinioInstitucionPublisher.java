package publisher;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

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

    @WebMethod
    public DTPatrocinio obtenerDetalles(int idInstitucion, String nombreEdicion) {
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerDetalles(idInstitucion, nombreEdicion);
    }

    @WebMethod
    public List<DTInstitucion> obtenerInstituciones() {
        return Factory.getInstance().getControladorPatrocinioInstitucion().obtenerInstituciones();
    }

    @WebMethod
    public List<DTTipoRegistro> obtenerTiposRegistro() {
        return Factory.getInstance().getControladorPatrocinioInstitucion().obtenerTiposRegistro();
    }

    @WebMethod
    public Map<String, List<String>> listarEventosYEdiciones() {
        return Factory.getInstance().getControladorPatrocinioInstitucion().listarEventosYEdiciones();
    }

    @WebMethod
    public List<DTTipoRegistro> obtenerTiposRegistroPorEdicion(String nombreEdicion) {
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerTiposRegistroPorEdicion(nombreEdicion);
    }

    @WebMethod
    public DTEdicion obtenerDTEdicion(String nombreEdicion) {
        return Factory.getInstance().getControladorPatrocinioInstitucion().obtenerDTEdicion(nombreEdicion);
    }

    @WebMethod
    public List<DTPatrocinio> obtenerPatrocinios() {
        return Factory.getInstance().getControladorPatrocinioInstitucion().obtenerPatrocinios();
    }

    @WebMethod
    public DTPatrocinio obtenerPatrocinioPorId(int idPatrocinio) throws IllegalArgumentException {
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerPatrocinioPorId(idPatrocinio);
    }

    @WebMethod
    public DTPatrocinio obtenerPatrocinioPorInstitucionEvento(int idInstitucion, String nombreEdicion)
            throws IllegalArgumentException {
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerPatrocinioPorInstitucionEvento(idInstitucion, nombreEdicion);
    }

    @WebMethod
    public int obtenerIdPatrocinioPorCodigoPromocional(String codigoPromocional) {
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerIdPatrocinioPorCodigoPromocional(codigoPromocional);
    }

    @WebMethod
    public List<DTPatrocinio> obtenerPatrociniosIdInstitucion(int idInstitucion) {
        return Factory.getInstance().getControladorPatrocinioInstitucion()
            .obtenerPatrociniosIdInstitucion(idInstitucion);
    }
}

