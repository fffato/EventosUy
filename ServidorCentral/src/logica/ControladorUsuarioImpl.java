package logica;

import datatypes.DTEdicion;
import datatypes.DTEdicionExtendido;
import datatypes.DTInstitucion;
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

	private ManejadorTipoRegistro manejadorTipoReg;

	public ControladorUsuarioImpl() {
		this.manejador = ManejadorUsuario.getInstance();
		this.manejadorRegistro = ManejadorRegistro.getInstance();
	}

	@Override
	public Map<String, DTUsuario> listar() {
		manejador = ManejadorUsuario.getInstance();
		return manejador.getUsuarios();
	}

	@Override
	public List<String> listarIds() {
		manejador = ManejadorUsuario.getInstance();
		return manejador.getIdUsuarios();
	}
	
	@Override
	public void modificarAsistente(String nickname, String nombre, String password, String apellido,
			LocalDate fechaNacimiento, String img) {
		manejador = ManejadorUsuario.getInstance();
		manejador.modificarDatosAsistente(nickname, nombre, password, apellido, fechaNacimiento, img);
	}

	@Override
	public void modificarOrganizador(String nickname, String nombre, String password, String descripcion,
			String webSite, String img) {
		manejador = ManejadorUsuario.getInstance();
		manejador.modificarDatosOrganizador(nickname, nombre, password, descripcion, webSite, img);
	}

	@Override
	public DTUsuario leer(String nickname) {
		manejador = ManejadorUsuario.getInstance();
		DTUsuario usuario = manejador.getUsuario(nickname);
		return usuario;

	}

	@Override
	public void altaDeAsistente(String nickname, String nombre, String mail, String password, String apellido,
			LocalDate fechaNacimiento, String idInstitucion, String img)
			throws MailExistenteExcepcion, UsuarioExistenteExcepcion {

		manejador = ManejadorUsuario.getInstance();
		manejadorInstitucion = ManejadorInstitucion.getInstance();

		if (manejador.existe(nickname)) {
			throw new UsuarioExistenteExcepcion("El nombre del usuario ya esta en uso.");
		}
		if (manejador.existeMail(mail)) {
			throw new MailExistenteExcepcion("El mail del usuario ya esta en uso");
		}

		int idInst = -1;

		if (idInstitucion != null && !idInstitucion.isEmpty()) {
			// Solo se valida si realmente se ingresó un nombre de institución
			idInst = manejadorInstitucion.getId(idInstitucion);
			if (idInst == -1) {
				throw new IllegalArgumentException("No existe la institución: " + idInstitucion);
			}
		}
		if (img == null || img.isBlank()) {
	        img ="";
	    }
		// Crear asistente, pasando idInst = -1 si no se seleccionó institución
		manejador.crearAsistente(nickname, nombre, mail, password, apellido, fechaNacimiento, idInst, img);
	}

	@Override
	public void altaDeOrganizador(String nickname, String nombre, String mail, String password, String descripcion,
			String webSite, String img) throws MailExistenteExcepcion, UsuarioExistenteExcepcion {
		manejador = ManejadorUsuario.getInstance();
		if (manejador.existe(nickname)) {
			throw new UsuarioExistenteExcepcion("El nombre del usuario ya esta en uso.");
		}
		if (manejador.existeMail(mail)) {
			throw new MailExistenteExcepcion("El mail del usuario ya esta en uso.");
		}
		if (img == null || img.isBlank()) {
	        img ="";
	    }
		manejador.crearOrganizador(nickname, nombre, mail, password, descripcion, webSite, img);
	}

	public List<DTRegistro> getRegistrosAsistente(String nickname) {
		manejadorRegistro = ManejadorRegistro.getInstance();
		return manejadorRegistro.getRegistrosDeAsistente(nickname);
	}

	public DTRegistro getRegistrobyId(Integer idReg) {
		manejadorRegistro = ManejadorRegistro.getInstance();
		return manejadorRegistro.getRegistroById(idReg);
	}

	@Override
	public DTEdicionExtendido obtenerDTExtendidoEdicion(String nomEdicion) {
		DTEdicionExtendido dtresu = null;

		ManejadorEdicion mjdrEdicion = ManejadorEdicion.getInstance();
		DTEdicion edicion = mjdrEdicion.obtener(nomEdicion);
		if (edicion != null) {
			ManejadorRegistro mjdrRegistro = ManejadorRegistro.getInstance();
			ArrayList<DTRegistro> regs = (ArrayList<DTRegistro>) mjdrRegistro.getRegistrosDeEdicion(nomEdicion);

			ManejadorPatrocinio mjdrPatrocinio = ManejadorPatrocinio.getInstance();
			ArrayList<DTPatrocinio> patrocinios = (ArrayList<DTPatrocinio>) mjdrPatrocinio.getPatrociniosPorNombreEdicion(nomEdicion);

			ArrayList<Integer> idstpr = edicion.getTiposRegistro(); // obtengo los id's de tiporegistro
			ArrayList<DTTipoRegistro> tiposreg = new ArrayList<>();
			ManejadorTipoRegistro mtp = ManejadorTipoRegistro.getInstance(); // para cada id busca el DTTipoRegistro
			for (Integer id : idstpr) {
				DTTipoRegistro dtt = mtp.obtener(id);
				tiposreg.add(dtt);

			}
			dtresu = new DTEdicionExtendido(edicion, tiposreg, regs, patrocinios);

		}
		return dtresu;
	}

	public boolean existeInstitucion(String idInstitucion) {
		manejadorInstitucion = ManejadorInstitucion.getInstance();
		return manejadorInstitucion.existe(manejadorInstitucion.getId(idInstitucion));
	}

	@Override
	public DTTipoRegistro obtenerdtTipoRegistroId(Integer idTipoReg) {
		DTTipoRegistro tipoRegistro = null;
		manejadorTipoReg = ManejadorTipoRegistro.getInstance();
		if (!(manejadorTipoReg.obtener(idTipoReg) == null)) {
			tipoRegistro = manejadorTipoReg.obtener(idTipoReg);
		}
		return tipoRegistro;
	}

	public DTInstitucion getDTInstitucionById(int idInstitucion) {
		return ManejadorInstitucion.getInstance().get(idInstitucion);
	}

	@Override
	public DTUsuario getUsuario(String nickname) {
		return ManejadorUsuario.getInstance().getUsuario(nickname);
	}

	@Override
	public DTUsuario getUsuarioPorMail(String email) {
		ManejadorUsuario manejadorUsuarios = ManejadorUsuario.getInstance();
		Map<String, DTUsuario> usuarios = manejadorUsuarios.getUsuarios() ;
		DTUsuario user = null;
		for (DTUsuario usuario : usuarios.values()) 
			if ((usuario.getMail()).equals(email))
				user = usuario;
		
		return user;
	}

	@Override
	public void seguirUsuario(String followerNick, String targetNick) {
	    manejador = ManejadorUsuario.getInstance();
	    manejador.seguir(followerNick, targetNick);
	}

	@Override
	public void dejarDeSeguirUsuario(String followerNick, String targetNick) {
	    manejador = ManejadorUsuario.getInstance();
	    manejador.dejarDeSeguir(followerNick, targetNick);
	}

	@Override
	public Set<String> listarSeguidosNicknames(String nickname) {
	    manejador = ManejadorUsuario.getInstance();
	    return manejador.getSeguidosNicknames(nickname);
	}

	@Override
	public Set<String> listarSeguidoresNicknames(String nickname) {
	    manejador = ManejadorUsuario.getInstance();
	    return manejador.getSeguidoresNicknames(nickname);
	}

}
