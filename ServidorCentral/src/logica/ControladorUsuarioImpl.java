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
	
	public Map<String, DTUsuario> Listar(){
		manejador= ManejadorUsuario.getInstance();		
		return manejador.getUsuarios();
	}
	
	public List<String> ListarIds(){
		manejador= ManejadorUsuario.getInstance();
		return manejador.getIdUsuarios();	
		}
	
	public void ModificarAsistente(String nickname, String nombre, String password, String apellido, LocalDate fechaNacimiento,String img) {
		manejador= ManejadorUsuario.getInstance();
		manejador.modificarDatosAsistente(nickname, nombre, password, apellido, fechaNacimiento,img);
	}
	
	public void ModificarOrganizador(String nickname, String nombre, String password, String descripcion, String webSite,String img) {
		manejador= ManejadorUsuario.getInstance();
		manejador.modificarDatosOrganizador(nickname, nombre, password, descripcion, webSite,img);
	}
	
	
	public DTUsuario Leer(String nickname) {
		manejador= ManejadorUsuario.getInstance();
		DTUsuario u= manejador.getUsuario(nickname);
		return u;
	
	}	
	
	public void AltaDeAsistente(String nickname, String nombre, String mail, String password, String apellido,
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

        // Crear asistente, pasando idInst = -1 si no se seleccionó institución
        manejador.crearAsistente(nickname, nombre, mail, password, apellido, fechaNacimiento, idInst, img);
    }
	
	public void AltaDeOrganizador(String nickname, String nombre, String mail, String password, String descripcion, String webSite, String img)throws MailExistenteExcepcion, UsuarioExistenteExcepcion{
		manejador= ManejadorUsuario.getInstance();
		if (manejador.existe(nickname)) {
			throw new UsuarioExistenteExcepcion("El nombre del usuario ya esta en uso.");
		}
		if (manejador.existeMail(mail)) {
			throw new MailExistenteExcepcion("El mail del usuario ya esta en uso.");
		}
		manejador.crearOrganizador(nickname, nombre, mail, password, descripcion, webSite, img);
	}
	
	public List<DTRegistro> getRegistrosAsistente(String nickname) {
		manejadorRegistro= ManejadorRegistro.getInstance();
		return manejadorRegistro.getRegistrosDeAsistente(nickname); 
	}
	
	public DTRegistro getRegistrobyId(Integer idReg) {
		manejadorRegistro= ManejadorRegistro.getInstance();
		return manejadorRegistro.getRegistroById(idReg);
	}
	
	public DTEdicionExtendido ObtenerDTExtendidoEdicion(String nomEdicion) {
DTEdicionExtendido dtresu= null; 
		
		ManejadorEdicion me = ManejadorEdicion.getInstance();
		DTEdicion dt = me.Obtener(nomEdicion);
		if(dt!=null) {
		ManejadorRegistro mr = ManejadorRegistro.getInstance();
		List<DTRegistro> regs = mr.getRegistrosDeEdicion(nomEdicion);
		
		ManejadorPatrocinio mp = ManejadorPatrocinio.getInstance();
		List<DTPatrocinio> patrocinios = mp.getPatrociniosPorNombreEdicion(nomEdicion);
		
		Set<Integer> idstpr = dt.getTiposRegistro();//obtengo los id's de tiporegistro
		List<DTTipoRegistro> tiposreg = new ArrayList<>();
		ManejadorTipoRegistro mtp = ManejadorTipoRegistro.getInstance(); //para cada id busca el DTTipoRegistro
		for(Integer id: idstpr) {
			DTTipoRegistro dtt = mtp.obtener(id);
			tiposreg.add(dtt);
			
		}
		dtresu = new DTEdicionExtendido(dt,tiposreg,regs,patrocinios);

		}
		return dtresu;
	}

	public boolean existeInstitucion(String idInstitucion) {
		 manejadorInstitucion= ManejadorInstitucion.getInstance();
		 return manejadorInstitucion.Existe(manejadorInstitucion.getId(idInstitucion));
	}
	
	public DTTipoRegistro ObtenerdtTipoRegistroId(Integer idTipoReg) {
		DTTipoRegistro dt =null;
		manejadorTipoReg = ManejadorTipoRegistro.getInstance();
		if(!(manejadorTipoReg.obtener(idTipoReg)==null)) {
			dt = manejadorTipoReg.obtener(idTipoReg);
		}
		return dt;
	}
	
	public DTInstitucion getDTInstitucionById(int idInstitucion) {
		return ManejadorInstitucion.getInstance().Get(idInstitucion);
	}

	@Override
	public DTUsuario getUsuario(String nickname) {
		// TODO Auto-generated method stub
		return ManejadorUsuario.getInstance().getUsuario(nickname);
	}
	
}

