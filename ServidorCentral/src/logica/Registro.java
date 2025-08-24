package logica;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import datatypes.DTRegistro;

public class Registro {
    private int id;
    private int idPatrocinio;
    private int idTipoRegistro;
    private String nicknameAsistente;
    private String nombreEdicion;
    private BigDecimal costo;
    private LocalDateTime fecha;

    public Registro() {
    }

    public Registro(int id, int idPatrocinio, int idTipoRegistro,
                    String nicknameAsistente, String nombreEdicion,
                    BigDecimal costo, LocalDateTime fecha) {
        this.id = id;
        this.idPatrocinio = idPatrocinio;
        this.idTipoRegistro = idTipoRegistro;
        this.nicknameAsistente = nicknameAsistente;
        this.nombreEdicion = nombreEdicion;
        this.costo = costo;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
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
    	return new DTRegistro(this.id, this.idPatrocinio, this.idTipoRegistro,
                this.nicknameAsistente, this.nombreEdicion,
                this.costo, this.fecha);
    }
}
