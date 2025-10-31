package logica;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import datatypes.DTEdicion;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;

public class Edicion {
	private String nombre;
	private String sigla;
	private LocalDateTime inicio;
	private LocalDateTime fin;
	private String ciudad;
	private String pais;
	private String nombreOrganizador;
	private LocalDateTime fechaCreacion;
	private final Set<Integer> tiposRegistro = new HashSet<>();
	private EstadoEdicion estado;
	private String img;
	private String urlVideo;
	private String nombreEvento;

	public Edicion(String nombre, String sigla, LocalDateTime inicio, LocalDateTime fin, String ciudad, String pais,
			String nombreOrganizador, LocalDateTime fechaCreacion, EstadoEdicion estado, String img, String urlvideo, String nombreEvento) {
		this.nombre = nombre;
		this.sigla = sigla;
		this.inicio = inicio;
		this.fin = fin;
		this.ciudad = ciudad;
		this.pais = pais;
		this.nombreOrganizador = nombreOrganizador;
		this.fechaCreacion = fechaCreacion;
		this.estado = estado;
		this.img = img;
		this.urlVideo = urlvideo;
		this.nombreEvento = nombreEvento;
	}

	public boolean agregarTipoRegistroId(int idTipo) {
		return tiposRegistro.add(idTipo); // true cuando lo agrega, false si ya estaba
	}

	public boolean quitarTipoRegistroId(int idTipo) {
		return tiposRegistro.remove(idTipo);
	}

	public Set<Integer> getTiposRegistroIds() { // devuelve ids
		return Set.copyOf(tiposRegistro);
	}

	public List<DTTipoRegistro> getTiposRegistro() { // devuelve los dttiporegistro
		var manejador = ManejadorTipoRegistro.getInstance();
		var out = new ArrayList<DTTipoRegistro>(tiposRegistro.size());

		for (Integer id : tiposRegistro) {
			DTTipoRegistro tipoRegistro = manejador.obtener(id);
			if (tipoRegistro != null)
				out.add(tipoRegistro);
		}
		return List.copyOf(out);
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getSigla() {
		return sigla;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public LocalDateTime getInicio() {
		return inicio;
	}

	public void setInicio(LocalDateTime inicio) {
		this.inicio = inicio;
	}

	public LocalDateTime getFin() {
		return fin;
	}

	public void setFin(LocalDateTime fin) {
		this.fin = fin;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getPais() {
		return pais;
	}
	
	public void setPais(String pais) {
		this.pais = pais;
	}

	public String getNombreOrganizador() {
		return nombreOrganizador;
	}

	public void setNombreOrganizador(String nombreOrganizador) {
		this.nombreOrganizador = nombreOrganizador;
	}

	public String toString() {
		return "Edicion:" + nombre + ", tipos:" + tiposRegistro.size();
	}

	public DTEdicion getDt() {
		return new DTEdicion(
				nombre, 
				sigla, 
				inicio, 
				fin, 
				ciudad, 
				pais, 
				nombreOrganizador, 
				fechaCreacion, 
				new ArrayList<>(tiposRegistro),
				this.estado, 
				img, 
				urlVideo
			);
	} 

	public LocalDateTime getFechaCreacion() {
		return this.fechaCreacion;
	}

	public EstadoEdicion getEstado() {
		return estado;
	}

	public void setEstado(EstadoEdicion estado) {
		this.estado = estado;
	}

	public String getImg() {
		return img;
	}

	public void setImg(String img) {
		this.img = img;
	}
	
	public String getUrlVideo() {
		return this.urlVideo;
	}
	
	public void setUrlVideo(String urlVideo) {
		this.urlVideo = urlVideo;
	}

	public String getNombreEvento() {
		return nombreEvento;
	}

}
