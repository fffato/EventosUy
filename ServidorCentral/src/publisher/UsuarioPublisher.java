package publisher;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import config.Env;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTInstitucion;
import datatypes.DTParEdicion;
import datatypes.DTParUsuario;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.DTUsuario;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.ParameterStyle;
import jakarta.jws.soap.SOAPBinding.Style;
import jakarta.xml.ws.Endpoint;
import logica.Factory;

@WebService
@SOAPBinding(style = Style.RPC, parameterStyle = ParameterStyle.WRAPPED)
public class UsuarioPublisher {
	private Endpoint endpoint;
    private final String name = "user-pub";
    
    public UsuarioPublisher() {}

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
    public ArrayList<DTParUsuario> listar() {
    	Map<String, DTUsuario> base = Factory.getInstance().getControladorUsuario().listar();
    	ArrayList<DTParUsuario> res = new ArrayList<>();
    	
    	    if (base != null) {
    	        for (Map.Entry<String, DTUsuario> e : base.entrySet()) {
    	            res.add(new DTParUsuario(e.getKey(), e.getValue()));
    	        }
    	    }
    	    return res; 
    } //DTParUsuario para crear List<DTParUsuario>

    @WebMethod
    public ArrayList<DTRegistro> getRegistrosAsistente(String nickname) { //usuariosservlet
        return (ArrayList<DTRegistro>) Factory.getInstance().getControladorUsuario()
            .getRegistrosAsistente(nickname);
    }

    @WebMethod
    public DTEdicionExtendido obtenerDTExtendidoEdicion(String nomEdicion) { //usuario y edicion
        return Factory.getInstance().getControladorUsuario()
            .obtenerDTExtendidoEdicion(nomEdicion);
    }

/*
    @WebMethod
    public DTRegistro getRegistrobyId(Integer idReg) { //?
        return Factory.getInstance().getControladorUsuario()
            .getRegistrobyId(idReg);
    }
*/

/*
    @WebMethod
    public ArrayList<String> listarIds() {
        return (ArrayList<String>) Factory.getInstance().getControladorUsuario().listarIds();
    }
*/

/*
    @WebMethod
    public boolean existeInstitucion(String idInstitucion) {
        return Factory.getInstance().getControladorUsuario()
            .existeInstitucion(idInstitucion);
    }
*/

    @WebMethod
    public void modificarAsistente(String nickname, String nombre, String password,
            String apellido, LocalDate fechaNacimiento, String img) { //usuariosservlet
        Factory.getInstance().getControladorUsuario()
            .modificarAsistente(nickname, nombre, password, apellido, fechaNacimiento, img);
    }

    @WebMethod
    public void modificarOrganizador(String nickname, String nombre, String password,
            String descripcion, String webSite, String img) { //usuariosservlet
        Factory.getInstance().getControladorUsuario()
            .modificarOrganizador(nickname, nombre, password, descripcion, webSite, img);
    }

    @WebMethod
    public DTUsuario leer(String nickname) { //edicionesservlet
        return Factory.getInstance().getControladorUsuario().leer(nickname);
    }

    @WebMethod
    public void altaDeAsistente(String nickname, String nombre, String mail,
            String password, String apellido, LocalDate fechaNacimiento,
            String nombreInstitucion, String img)
            throws MailExistenteExcepcion, UsuarioExistenteExcepcion { //usuarioservlet
        Factory.getInstance().getControladorUsuario()
            .altaDeAsistente(nickname, nombre, mail, password, apellido,
                    fechaNacimiento, nombreInstitucion, img);
    }

    @WebMethod
    public void altaDeOrganizador(String nickname, String nombre, String mail,
            String password, String descripcion, String webSite, String img)
            throws MailExistenteExcepcion, UsuarioExistenteExcepcion { //usuariosserlvet
        Factory.getInstance().getControladorUsuario()
            .altaDeOrganizador(nickname, nombre, mail, password, descripcion, webSite, img);
    }

/*
    @WebMethod
    public DTTipoRegistro obtenerdtTipoRegistroId(Integer idTipoReg) {
        return Factory.getInstance().getControladorUsuario()
            .obtenerdtTipoRegistroId(idTipoReg);
    }
*/

/*
    @WebMethod
    public DTInstitucion getDTInstitucionById(int idInstitucion) {
        return Factory.getInstance().getControladorUsuario()
            .getDTInstitucionById(idInstitucion);
    }
*/

    @WebMethod
    public DTUsuario getUsuario(String nickname) { //ediciones
        return Factory.getInstance().getControladorUsuario()
            .getUsuario(nickname);
    }

    @WebMethod
    public DTUsuario getUsuarioPorMail(String email) { //usuarios
        return Factory.getInstance().getControladorUsuario()
            .getUsuarioPorMail(email);
    }

    @WebMethod
    public void seguirUsuario(String followerNick, String targetNick) { 
        Factory.getInstance().getControladorUsuario()
            .seguirUsuario(followerNick, targetNick);
    }

    @WebMethod
    public void dejarDeSeguirUsuario(String followerNick, String targetNick) {
        Factory.getInstance().getControladorUsuario()
            .dejarDeSeguirUsuario(followerNick, targetNick);
    }

    @WebMethod
    public ArrayList<String> listarSeguidosNicknames(String nickname) {
        return new ArrayList<>(Factory.getInstance().getControladorUsuario()
            .listarSeguidosNicknames(nickname));
    }

    @WebMethod
    public ArrayList<String> listarSeguidoresNicknames(String nickname) {
        return new ArrayList<>(Factory.getInstance().getControladorUsuario()
            .listarSeguidoresNicknames(nickname));
    }
}

