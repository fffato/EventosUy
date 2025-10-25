package logica;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;

import datatypes.DTEdicionExtendido;
import datatypes.DTInstitucion;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.DTUsuario;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;

public interface ControladorUsuario {

	Map<String, DTUsuario> listar();

	List<DTRegistro> getRegistrosAsistente(String nickname);

	DTEdicionExtendido obtenerDTExtendidoEdicion(String nomEdicion);

	DTRegistro getRegistrobyId(Integer idReg);

	List<String> listarIds();

	boolean existeInstitucion(String idInstitucion);

	void modificarAsistente(String nickname, String nombre, String password, String apellido, LocalDate fechaNacimiento,
			String img);

	void modificarOrganizador(String nickname, String nombre, String password, String descripcion, String webSite,
			String img);

	DTUsuario leer(String nickname);

	void altaDeAsistente(String nickname, String nombre, String mail, String password, String apellido,
			LocalDate fechaNacimiento, String nombreInstitucion, String img)
			throws MailExistenteExcepcion, UsuarioExistenteExcepcion;

	void altaDeOrganizador(String nickname, String nombre, String mail, String password, String descripcion,
			String webSite, String img) throws MailExistenteExcepcion, UsuarioExistenteExcepcion;

	DTTipoRegistro obtenerdtTipoRegistroId(Integer idTipoReg);

	public DTInstitucion getDTInstitucionById(int idInstitucion);

	public DTUsuario getUsuario(String nickname);
	public DTUsuario getUsuarioPorMail(String email);
	
	
	public void seguirUsuario(String followerNick, String targetNick);
	public void dejarDeSeguirUsuario(String followerNick, String targetNick);
	public Set<String> listarSeguidosNicknames(String nickname);
	public Set<String> listarSeguidoresNicknames(String nickname);
}
