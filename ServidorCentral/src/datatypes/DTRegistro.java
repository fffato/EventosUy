package datatypes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTRegistro {
	private int id;
	private int idPatrocinio;
	private int idTipoRegistro;
	private String nicknameAsistente;
	private String nombreEdicion;
	private BigDecimal costo;
	
	@XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
	private LocalDateTime fecha;
	
	private boolean asistencia;

    public DTRegistro() {}

	public DTRegistro(int id, int idPatrocinio, int idTipoRegistro, String nicknameAsistente, String nombreEdicion,
			BigDecimal costo, LocalDateTime fecha, boolean asistencia) {
		this.id = id;
		this.idPatrocinio = idPatrocinio;
		this.idTipoRegistro = idTipoRegistro;
		this.nicknameAsistente = nicknameAsistente;
		this.nombreEdicion = nombreEdicion;
		this.costo = costo;
		this.fecha = fecha;
		this.asistencia = asistencia;
	}

	public int getId() {
		return id;
	}

	public int getIdPatrocinio() {
		return idPatrocinio;
	}

	public int getIdTipoRegistro() {
		return idTipoRegistro;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public BigDecimal getCosto() {
		return costo;
	}

	public String getNombreEdicion() {
		return nombreEdicion;
	}

	public String getNicknameAsistente() {
		return nicknameAsistente;
	}

	public String toString() {
		return this.nombreEdicion;
	}
	
	public boolean getAsistencia() {
		return this.asistencia;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setIdPatrocinio(int idPatrocinio) {
		this.idPatrocinio = idPatrocinio;
	}

	public void setIdTipoRegistro(int idTipoRegistro) {
		this.idTipoRegistro = idTipoRegistro;
	}

	public void setNicknameAsistente(String nicknameAsistente) {
		this.nicknameAsistente = nicknameAsistente;
	}

	public void setNombreEdicion(String nombreEdicion) {
		this.nombreEdicion = nombreEdicion;
	}

	public void setCosto(BigDecimal costo) {
		this.costo = costo;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public void setAsistencia(boolean asistencia) {
		this.asistencia = asistencia;
	}

}
