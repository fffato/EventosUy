package logica;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import datatypes.DTRegistro;

public class Registro {
	private int idRegistro;
	private int idPatrocinio;
	private int idTipoRegistro;
	private String nicknameAsistente;
	private String nombreEdicion;
	private BigDecimal costo;
	private LocalDateTime fecha;
	private boolean asistencia;

	public Registro() {
	}

	public Registro(int idRegistro, int idPatrocinio, int idTipoRegistro, String nicknameAsistente, String nombreEdicion,
			BigDecimal costo, LocalDateTime fecha, boolean asistencia) {
		this.idRegistro = idRegistro;
		this.idPatrocinio = idPatrocinio;
		this.idTipoRegistro = idTipoRegistro;
		this.nicknameAsistente = nicknameAsistente;
		this.nombreEdicion = nombreEdicion;
		this.costo = costo;
		this.fecha = fecha;
		//con parametro de asistencia, chequear si queremos que este en el constructor o setteamos siempre falso cuando se construye
		this.asistencia = asistencia;
	}

	public int getId() {
		return idRegistro;
	}

	public int getIdPatrocinio() {
		return idPatrocinio;
	}

	public void setIdPatrocinio(int idPatrocinio) {
		this.idPatrocinio = idPatrocinio;
	}

	public int getIdTipoRegistro() {
		return idTipoRegistro;
	}

	public void setIdTipoRegistro(int idTipoRegistro) {
		this.idTipoRegistro = idTipoRegistro;
	}

	public String getNicknameAsistente() {
		return nicknameAsistente;
	}

	public void setNicknameAsistente(String nicknameAsistente) {
		this.nicknameAsistente = nicknameAsistente;
	}

	public String getNombreEdicion() {
		return nombreEdicion;
	}

	public void setNombreEdicion(String nombreEdicion) {
		this.nombreEdicion = nombreEdicion;
	}

	public BigDecimal getCosto() {
		return costo;
	}

	public void setCosto(BigDecimal costo) {
		this.costo = costo;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public DTRegistro getDTRegistro() {
		return new DTRegistro(this.idRegistro, this.idPatrocinio, this.idTipoRegistro, this.nicknameAsistente,
				this.nombreEdicion, this.costo, this.fecha, this.asistencia);
	}

	public boolean getAsistencia() {
		return asistencia;
	}

	public void setAsistencia(boolean asistencia) {
		this.asistencia = asistencia;
	}
}
