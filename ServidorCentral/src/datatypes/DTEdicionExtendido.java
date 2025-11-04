package datatypes;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTEdicionExtendido {
	private String nombre;
	private String sigla;
	
	@XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
	private LocalDateTime inicio;
	
	@XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
	private LocalDateTime fin;
	
	private String ciudad;
	private String pais;
	private String nomorganizador;
	private ArrayList<DTTipoRegistro> tiposRegistro;
	private ArrayList<DTRegistro> registros;
	private ArrayList<DTPatrocinio> patrocinios;
	private EstadoEdicion estado;
	private String img;

    public DTEdicionExtendido() {}

	public DTEdicionExtendido(DTEdicion edicionSimple, ArrayList<DTTipoRegistro> tiposreg, ArrayList<DTRegistro> regs,
			ArrayList<DTPatrocinio> patrocinios) {
		this.nombre = edicionSimple.getNombre();
		this.sigla = edicionSimple.getSigla();
		this.inicio = edicionSimple.getInicio();
		this.fin = edicionSimple.getFin();
		this.ciudad = edicionSimple.getCiudad();
		this.pais = edicionSimple.getPais();
		this.nomorganizador = edicionSimple.getNombreOrganizador();
		this.tiposRegistro = new ArrayList<>(tiposreg);
		this.registros = new ArrayList<>(regs);
		this.patrocinios = new ArrayList<>(patrocinios);
		this.estado = edicionSimple.getEstado();
		this.img = edicionSimple.getImg();
	}

	public EstadoEdicion getEstado() {
		return estado;
	}

	public String getNombre() {
		return nombre;
	}

	public String getSigla() {
		return sigla;
	}

	public LocalDateTime getInicio() {
		return inicio;
	}

	public LocalDateTime getFin() {
		return fin;
	}

	public String getCiudad() {
		return ciudad;
	}

	public String getPais() {
		return pais;
	}

	public String getOrganizador() {
		return nomorganizador;
	}

	public Set<DTTipoRegistro> getTiposRegistro() {
		return new HashSet<>(tiposRegistro);
	}

	public Set<DTRegistro> getRegistros() {
		return new HashSet<>(registros);
	}

	public Set<DTPatrocinio> getPatrocinios() {
		return new HashSet<>(patrocinios);
	}

	@Override
	public int hashCode() {
		return Objects.hash(ciudad, fin, inicio, nombre, nomorganizador, pais, patrocinios, registros, sigla,
				tiposRegistro);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DTEdicionExtendido other = (DTEdicionExtendido) obj;
		return Objects.equals(ciudad, other.ciudad) && Objects.equals(fin, other.fin)
				&& Objects.equals(inicio, other.inicio) && Objects.equals(nombre, other.nombre)
				&& Objects.equals(nomorganizador, other.nomorganizador) && Objects.equals(pais, other.pais)
				&& Objects.equals(patrocinios, other.patrocinios) && Objects.equals(registros, other.registros)
				&& Objects.equals(sigla, other.sigla) && Objects.equals(tiposRegistro, other.tiposRegistro);
	}

	public String getImg() {
		return img;
	}

	public String getNomorganizador() {
		return nomorganizador;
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

	public void setNomorganizador(String nomorganizador) {
		this.nomorganizador = nomorganizador;
	}

	public void setTiposRegistro(ArrayList<DTTipoRegistro> tiposRegistro) {
		this.tiposRegistro = tiposRegistro;
	}

	public void setRegistros(ArrayList<DTRegistro> registros) {
		this.registros = registros;
	}

	public void setPatrocinios(ArrayList<DTPatrocinio> patrocinios) {
		this.patrocinios = patrocinios;
	}

	public void setEstado(EstadoEdicion estado) {
		this.estado = estado;
	}

	public void setImg(String img) {
		this.img = img;
	}

}
