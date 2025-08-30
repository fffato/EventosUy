package logica;
import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTPatrocinio;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.DTUsuario;
import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ControladorUsuarioImpl implements ControladorUsuario {
	
	private ManejadorUsuario manejador;
	private ManejadorRegistro manejadorRegistro;
	private ManejadorInstitucion manejadorInstitucion;
	public ControladorUsuarioImpl() {
		
	}
	
	public Map<String, DTUsuario> Listar(){
		manejador= manejador.getInstance();		
		return manejador.getUsuarios();
	}
	
	public List<String> ListarIds(){
		manejador= manejador.getInstance();
		return manejador.getIdUsuarios();	
		}
	
	public void ModificarAsistente(String nickname, String nombre, String apellido, LocalDate fechaNacimiento) {
		manejador= manejador.getInstance();
		manejador.modificarDatosAsistente(nickname, nombre, apellido, fechaNacimiento);
	}
	
	public void ModificarOrganizador(String nickname, String nombre, String descripcion, String webSite) {
		manejador= manejador.getInstance();
		manejador.modificarDatosOrganizador(nickname, nombre, descripcion, webSite);
	}
	
	
	public DTUsuario Leer(String nickname) {
		manejador= manejador.getInstance();
		DTUsuario u= manejador.getUsuario(nickname);
		return u;
	
	}	
	
	public void AltaDeAsistente(String nickname, String nombre, String mail, String apellido, LocalDate fechaNacimiento, Integer idInstitucion) throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		manejador= manejador.getInstance();
		if (manejador.existe(nickname)) {
			throw new UsuarioExistenteExcepcion("El nombre del usuario ya esta en uso.");
		}
		if (manejador.existeMail(mail)) {
			throw new MailExistenteExcepcion("El mail del usuario ya esta en uso");
		}
		manejador.crearAsistente(nickname, nombre, mail, apellido, fechaNacimiento, idInstitucion);
	}
	
	public void AltaDeOrganizador(String nickname, String nombre, String mail, String descripcion, String webSite)throws MailExistenteExcepcion, UsuarioExistenteExcepcion{
		manejador= manejador.getInstance();
		if (manejador.existe(nickname)) {
			throw new UsuarioExistenteExcepcion("El nombre del usuario ya esta en uso.");
		}
		if (manejador.existeMail(mail)) {
			throw new MailExistenteExcepcion("El mail del usuario ya esta en uso.");
		}
		manejador.crearOrganizador(nickname, nombre, mail, descripcion, webSite);
	}
	
	public List<DTRegistro> getRegistrosAsistente(String nickname) {
		manejadorRegistro= manejadorRegistro.getInstance();
		return manejadorRegistro.getRegistrosDeAsistente(nickname);
	}
	
	public DTRegistro getRegistrobyId(Integer idReg) {
		manejadorRegistro= manejadorRegistro.getInstance();
		return manejadorRegistro.getRegistroById(idReg);
	}
	
	public DTEdicionExtendido ObtenerDTExtendidoEdicion(String nomEdicion) {
			ManejadorEdicion me = ManejadorEdicion.getInstance();
			DTEdicion dt = me.Obtener(nomEdicion);
			
			ManejadorRegistro manejadorRegistro = ManejadorRegistro.getInstance();
			List<DTRegistro> regs = manejadorRegistro.getRegistrosDeEdicion(nomEdicion);
			
			ManejadorPatrocinio mp = ManejadorPatrocinio.getInstance();
			List<DTPatrocinio> patrocinios = mp.getPatrociniosPorNombreEdicion(nomEdicion);
			
			Set<Integer> idstpr = dt.getTiposRegistro();//obtengo los id's de tiporegistro
			List<DTTipoRegistro> tiposreg = new ArrayList<>();
			ManejadorTipoRegistro mtp = ManejadorTipoRegistro.getInstance(); //para cada id busca el DTTipoRegistro
			for(Integer id: idstpr) {
				DTTipoRegistro dtt = mtp.obtener(id);
				tiposreg.add(dtt);
				
			}
			
			return new DTEdicionExtendido(dt,tiposreg,regs,patrocinios);
		}
	public boolean existeInstitucion(int idInstitucion) {
		 manejadorInstitucion= ManejadorInstitucion.getInstance();
		 return manejadorInstitucion.Existe(idInstitucion);
	}
	}
	

