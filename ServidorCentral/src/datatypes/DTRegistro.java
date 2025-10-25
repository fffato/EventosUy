package datatypes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DTRegistro {
	private int id;
	private int idPatrocinio;
	private int idTipoRegistro;
	private String nicknameAsistente;
	private String nombreEdicion;
	private BigDecimal costo;
	private LocalDateTime fecha;
	private boolean asistencia;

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
}
