package logica;
import java.util.Map;

import datatypes.DTUsuario;
import datatypes.DTAsistente;
import datatypes.DTOrganizador;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.time.LocalDate;
import java.lang.IllegalArgumentException;


public class ManejadorUsuario {
    private static ManejadorUsuario instance= null;
    private Map<String, Usuario> usuarios;
 
    private ManejadorUsuario(){
        usuarios= new HashMap<>();
    }

    public static ManejadorUsuario getInstance() {
        if (instance== null) {
            instance= new ManejadorUsuario();
        }
        return instance;
    }

    public void agregarUsuario(Usuario Usuario) {
        usuarios.put(Usuario.getNickname(),Usuario);
    }

    public void crearOrganizador(String nickname, String nombre, String mail, String password, String descripcion, String webSite, String img) {
        Organizador organizador= new Organizador(nickname, nombre, mail, password, descripcion, webSite, img);
        agregarUsuario(organizador);
    }

    public void crearAsistente(String nickname, String nombre, String mail, String password, String apellido, LocalDate fechaNac, int idInstitucion, String img) {
        Asistente asistente= new Asistente(nickname, nombre, mail, password, apellido, fechaNac, idInstitucion, img);
        agregarUsuario(asistente);
    }

    public void borrarUsuario(String nickname) {
        usuarios.remove(nickname);
    }

    public DTUsuario getUsuario(String nickname) {
        Usuario u= usuarios.get(nickname);
        if (u == null) return null;
        return u.getDT();
    }

    public Map<String, DTUsuario> getUsuarios() {
        Map<String, DTUsuario> dt= new HashMap<>();
        for (Map.Entry<String,Usuario> entry: usuarios.entrySet()) {
            String key = entry.getKey();
            Usuario u = entry.getValue();
            dt.put(key, u.getDT());	
        }
        return dt;

    }

    public void setUsuarios(Map<String, Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public void setUsuario(Usuario usuario) {
        this.usuarios.put(usuario.getNickname(), usuario);
    }


    public boolean existe(String nickname) {
        return usuarios.containsKey(nickname);
    }

    public boolean existeMail(String mail) {
        for (Usuario u: usuarios.values()) {
            if (u.getMail().equalsIgnoreCase(mail)) {
                return true;
            }
        }
        return false;
    }

    public void reset() {
        usuarios.clear(); 
    }

    public void modificarDatosAsistente(String nickname, String nombre, String password, String apellido, LocalDate fechaNacimiento,String img) {
        Usuario u= usuarios.get(nickname);
        if (u!= null && u instanceof Asistente) {
            Asistente o= (Asistente) u;
            o.setNickname(nickname);
            o.setNombre(nombre);
            o.setApellido(apellido);
            o.setFechaNac(fechaNacimiento);
            o.setPassword(password);
            o.setImg(img);
        }
    }

    public void modificarDatosOrganizador(String nickname, String nombre, String password, String descripcion, String webSite,String img) {
        Usuario u= usuarios.get(nickname);
        if (u!= null && u instanceof Organizador) {
            Organizador o= (Organizador) u;
            o.setNickname(nickname);
            o.setNombre(nombre);
            o.setDescripcion(descripcion);
            o.setWebSite(webSite);
            o.setPassword(password);
            o.setImg(img);
        }
    }

    public List<String> getIdUsuarios() {
        List<String> lista= new ArrayList<>();
        for (Usuario us: usuarios.values()) 
            lista.add(us.getNickname());				
        return lista;
    }

    public void agregarEdicionAOrganizador(String nickname, String edicion) throws IllegalArgumentException {
        Organizador organizador = (Organizador) usuarios.get(nickname);

        if (organizador == null)
            throw new IllegalArgumentException("El usuario con nickname " + nickname + " no es un organizador o no existe.");

        organizador.agregarEdicion(edicion);
    }
    
    public Organizador getOrganizador(String nickname) throws IllegalArgumentException {
    	Organizador organizador = (Organizador) usuarios.get(nickname);
    	if (organizador == null)
    		throw new IllegalArgumentException("El organizador " + nickname + " no existe");
    	return organizador;
    }

    public Map<String, DTAsistente> getAsistentes() {
        Map<String, DTAsistente> asistentes = new HashMap<>();
        Asistente asistente;

        for (Usuario u : usuarios.values())
            if (u instanceof Asistente) {
                asistente = (Asistente) u;
                asistentes.put(asistente.getNickname(), asistente.getDT());
            }

        return asistentes;
    }
    
    public Map<String, DTOrganizador> getOrganizadores() {
    	Map<String, DTOrganizador> organizadores = new HashMap<>();
    	Organizador organizador;
    	for (Usuario u : usuarios.values())
    		if (u instanceof Organizador) {
    			organizador = (Organizador) u;
    			organizadores.put(organizador.getNickname(), organizador.getDT());
    		}
    	return organizadores;
    }
}

