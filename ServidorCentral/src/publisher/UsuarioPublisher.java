package publisher;

import java.util.ArrayList;

import config.Env;
import datatypes.DTAsistente;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTOrganizador;
import datatypes.DTPatrocinio;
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
    public DTUsuario[] listar() {
    	return Factory.getInstance()
    			      .getControladorUsuario()
    			      .listar()
    			      .values()
    			      .toArray(new DTUsuario[0]);
    }

    @WebMethod
    public DTRegistro[] getRegistrosAsistente(String nickname) {
        return Factory.getInstance()
        		      .getControladorUsuario()
        		      .getRegistrosAsistente(nickname)
        		      .toArray(new DTRegistro[0]);
    }

    @WebMethod
    public DTEdicionExtendido obtenerDTExtendidoEdicion(String nomEdicion) {
    	DTEdicionExtendido dted = Factory.getInstance().getControladorUsuario()
            .obtenerDTExtendidoEdicion(nomEdicion);
    	if (dted==null)
    		dted = new DTEdicionExtendido(null, new ArrayList<>() , new ArrayList<>() , new ArrayList<>()); 
        return dted ;
    }

    @WebMethod
    public void modificarAsistente(
    		String nickname,
    		String nombre,
    		String password,
            String apellido,
            String fechaNacimientoPlana,
            String img) 
    {
        Factory.getInstance()
               .getControladorUsuario()
               .modificarAsistente(
            		   nickname, 
            		   nombre, 
            		   password, 
            		   apellido, 
            		   DateUtils.toLocalDate(fechaNacimientoPlana), 
            		   img
               );
    }

    @WebMethod
    public void modificarOrganizador(
    		String nickname,
    		String nombre,
    		String password,
            String descripcion,
            String webSite,
            String img) 
    {
        Factory.getInstance()
               .getControladorUsuario()
               .modificarOrganizador(
            		   nickname,
            		   nombre,
            		   password, 
            		   descripcion,
            		   webSite, 
            		   img
               );
    }

    @WebMethod
    public DTUsuario leer(String nickname) {
    	DTUsuario user = Factory.getInstance().getControladorUsuario()
                .leer(nickname);
    	if (user == null)
    		user = new DTUsuario("", "", "", "",  "") ;
        return user;
    }

    @WebMethod
    public void altaDeAsistente(
    		String nickname,
    		String nombre,
    		String mail,
            String password,
            String apellido,
            String fechaNacimientoPlana,
            String nombreInstitucion,
            String img)
            throws MailExistenteExcepcion, 
            UsuarioExistenteExcepcion 
    {
        Factory.getInstance()
               .getControladorUsuario()
               .altaDeAsistente(
            		   nickname,
            		   nombre,
            		   mail,
            		   password,
            		   apellido, 
            		   DateUtils.toLocalDate(fechaNacimientoPlana), 
            		   nombreInstitucion, 
            		   img
               );
    }

    @WebMethod
    public void altaDeOrganizador(
    		String nickname, 
    		String nombre, 
    		String mail,
            String password,
            String descripcion,
            String webSite, 
            String img)
            throws MailExistenteExcepcion, 
            UsuarioExistenteExcepcion 
    {
        Factory.getInstance()
               .getControladorUsuario()
               .altaDeOrganizador(
            		   nickname, 
            		   nombre, 
            		   mail, 
            		   password, 
            		   descripcion, 
            		   webSite, 
            		   img
               );
    }

    @WebMethod
    public DTUsuario getUsuario(String nickname) {
    	DTUsuario user = Factory.getInstance().getControladorUsuario()
                .getUsuario(nickname);
    	if (user == null)
    		user = new DTUsuario("", "", "", "",  "") ;
        return user;
    }

    @WebMethod
    public DTUsuario getUsuarioPorMail(String email) {
    	DTUsuario user = Factory.getInstance().getControladorUsuario()
                .getUsuarioPorMail(email);
    	if (user == null)
    		user = new DTUsuario("", "", "", "", "") ;
        return user;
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
    public String[] listarSeguidosNicknames(String nickname) {
        return Factory.getInstance()
        		      .getControladorUsuario()
        		      .listarSeguidosNicknames(nickname)
        		      .toArray(new String[0]);
    }

    @WebMethod
    public String[] listarSeguidoresNicknames(String nickname) {
        return Factory.getInstance()
        		      .getControladorUsuario()
        		      .listarSeguidoresNicknames(nickname)
        		      .toArray(new String[0]);
    }
    
    @WebMethod
    public DTAsistente getAsistente(String nickname) {
    	DTUsuario usuario = Factory.getInstance()
    			                   .getControladorUsuario()
    			                   .getUsuario(nickname);
    	DTAsistente asistente = (DTAsistente) usuario;
    	
    	if (asistente == null) 
    		throw new IllegalArgumentException(
    				      "No existe un asistente con nickname " + nickname
    				  );
    	
    	return asistente;
    }
    
    @WebMethod
    public DTOrganizador getOrganizador(String nickname) {
    	DTUsuario usuario = Factory.getInstance()
    			                   .getControladorUsuario()
    			                   .getUsuario(nickname);
    	DTOrganizador organizador = (DTOrganizador) usuario;
    	
    	if (organizador == null) 
    		throw new IllegalArgumentException(
    				      "No existe un organizador con nickname " + nickname
    				  );
    	
    	return organizador;
    }
}

