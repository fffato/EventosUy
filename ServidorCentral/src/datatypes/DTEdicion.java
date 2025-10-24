package datatypes;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.Objects;

public class DTEdicion {
	private String nombre;
	private String sigla;
	private LocalDateTime inicio;
	private LocalDateTime fin;
	private String ciudad;
	private String pais;
	private String nombreOrganizador;
	private LocalDateTime fechaCreacion;
	private final Set<Integer> tiposRegistro;
	private EstadoEdicion estado;
	private String img;
	private String urlVideo;
	private boolean archivada;

	public DTEdicion(String nombre, String sigla, LocalDateTime inicio, LocalDateTime fin, String ciudad, String pais,
			String nombreOrganizador, LocalDateTime fechaCreacion, Set<Integer> tiposRegistro, EstadoEdicion estado,
			String img, String urlVideo, boolean archivada) {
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
		this.archivada = archivada;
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

	public Set<Integer> getTiposRegistro() {
		return Set.copyOf(tiposRegistro);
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
				&& Objects.equals(nombreOrganizador, other.nombreOrganizador)
				&& Objects.equals(archivada, other.archivada);	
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
	
	public boolean estaArchivada() {
		return this.archivada;
	}
	

}
