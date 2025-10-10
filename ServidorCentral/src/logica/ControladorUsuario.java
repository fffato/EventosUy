package logica;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import datatypes.DTEdicionExtendido;
import datatypes.DTInstitucion;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.DTUsuario;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;

public interface ControladorUsuario {
	
		 Map<String, DTUsuario> Listar();
		 List<DTRegistro> getRegistrosAsistente(String nickname) ;
	     DTEdicionExtendido ObtenerDTExtendidoEdicion(String nomEdicion);
	 	 DTRegistro getRegistrobyId(Integer idReg) ;
		 List<String> ListarIds();
		 boolean existeInstitucion(String idInstitucion);
		 void ModificarAsistente(String nickname, String nombre, String password, String apellido, LocalDate fechaNacimiento, String img);
		 void ModificarOrganizador(String nickname, String nombre, String password, String descripcion, String webSite, String img);
		 DTUsuario Leer(String nickname) ;
		 void AltaDeAsistente(String nickname, String nombre, String mail, String password, String apellido, LocalDate fechaNacimiento, String nombreInstitucion, String img) throws MailExistenteExcepcion, UsuarioExistenteExcepcion ;
		 void AltaDeOrganizador(String nickname, String nombre, String mail, String password, String descripcion, String webSite, String img)throws MailExistenteExcepcion, UsuarioExistenteExcepcion;	
		 DTTipoRegistro ObtenerdtTipoRegistroId(Integer idTipoReg);
		 public DTInstitucion getDTInstitucionById(int idInstitucion);
		 public DTUsuario getUsuario(String nickname);
	}

