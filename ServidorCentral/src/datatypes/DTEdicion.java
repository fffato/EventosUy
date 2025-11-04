package datatypes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Objects;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTEdicion {
	private String nombre;
	private String sigla;
	
	@XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
	private LocalDateTime inicio;
	
	@XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
	private LocalDateTime fin;
	
	@XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
	private LocalDateTime fechaCreacion;
	
	private String ciudad;
	private String pais;
	private String nombreOrganizador;
	private ArrayList<Integer> tiposRegistro;
	private EstadoEdicion estado;
	private String img;
	private String urlVideo;

    public DTEdicion() {}

	public DTEdicion(String nombre, String sigla, LocalDateTime inicio, LocalDateTime fin, String ciudad, String pais,
			String nombreOrganizador, LocalDateTime fechaCreacion, ArrayList<Integer> tiposRegistro, EstadoEdicion estado,
			String img, String urlVideo) {
		this.nombre = nombre;
		this.sigla = sigla;
		this.inicio = inicio;
		this.fin = fin;
		this.ciudad = ciudad;
		this.pais = pais;
		this.nombreOrganizador = nombreOrganizador;
		this.fechaCreacion = fechaCreacion;
		this.tiposRegistro = tiposRegistro;
		this.estado = estado;
		this.img = img;
		this.urlVideo = urlVideo;
	}

	public String getNombre() {
		return this.nombre;
	}

	public String getSigla() {
		return this.sigla;
	}

	public LocalDateTime getInicio() {
		return this.inicio;
	}

	public LocalDateTime getFin() {
		return this.fin;
	}

	public String getCiudad() {
		return this.ciudad;
	}

	public String getPais() {
		return this.pais;
	}
	
	public String getNombreOrganizador() {
		return this.nombreOrganizador;
	}

	public ArrayList<Integer> getTiposRegistro() {
		return new ArrayList<Integer>(tiposRegistro);
	}

	public LocalDateTime getFechaCreacion() {
		return this.fechaCreacion;
	}

	@Override
	public String toString() {
		return nombre;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof DTEdicion))
			return false;
		DTEdicion other = (DTEdicion) o;
		return Objects.equals(nombre, other.nombre) && Objects.equals(sigla, other.sigla)
				&& Objects.equals(inicio, other.inicio) && Objects.equals(fin, other.fin)
				&& Objects.equals(ciudad, other.ciudad) && Objects.equals(pais, other.pais)
				&& Objects.equals(tiposRegistro, other.tiposRegistro)
				&& Objects.equals(nombreOrganizador, other.nombreOrganizador);
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre, sigla, inicio, fin, ciudad, pais, nombreOrganizador, tiposRegistro);
	}

	public EstadoEdicion getEstado() {
		return estado;
	}

	public String getImg() {
		return img;
	}
	
	public String getUrlVideo() {
		return this.urlVideo;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setSigla(String sigla) {
		this.sigla = sigla;
	}

	public void setInicio(LocalDateTime inicio) {
		this.inicio = inicio;
	}

	public void setFin(LocalDateTime fin) {
		this.fin = fin;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public void setNombreOrganizador(String nombreOrganizador) {
		this.nombreOrganizador = nombreOrganizador;
	}

	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public void setTiposRegistro(ArrayList<Integer> tiposRegistro) {
		this.tiposRegistro = tiposRegistro;
	}

	public void setEstado(EstadoEdicion estado) {
		this.estado = estado;
	}

	public void setImg(String img) {
		this.img = img;
	}

	public void setUrlVideo(String urlVideo) {
		this.urlVideo = urlVideo;
	}
	
}
