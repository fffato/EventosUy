package logica;

import datatypes.NivelPatrocinio;
import datatypes.DTPatrocinio;

import java.time.LocalDate;
import java.math.BigDecimal;

public class Patrocinio {
    private int id;
    private int idInstitucion;
    private String nombreEdicion;
    private BigDecimal aporte;
    private String codigoPromocional;
    private LocalDate fecha;
    private int maxEntradasPatrocinadas;
    private NivelPatrocinio nivel;

    public Patrocinio() {
    }

    public Patrocinio(int id, int idInstitucion, String nombreEdicion, BigDecimal aporte,
                      String codigoPromocional, LocalDate fecha, int maxEntradasPatrocinadas, 
                      NivelPatrocinio nivel) {
        this.id = id;
        this.idInstitucion = idInstitucion;
        this.nombreEdicion = nombreEdicion;
        this.aporte = aporte;
        this.codigoPromocional = codigoPromocional;
        this.fecha = fecha;
        this.maxEntradasPatrocinadas = maxEntradasPatrocinadas;
        this.nivel = nivel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdInstitucion() {
        return idInstitucion;
    }

    public void setIdInstitucion(int idInstitucion) {
        this.idInstitucion = idInstitucion;
    }

    public String getNombreEdicion() {
        return nombreEdicion;
    }

    public void setNombreEdicion(String nombreEdicion) {
        this.nombreEdicion = nombreEdicion;
    }

    public BigDecimal getAporte() {
        return aporte;
    }

    public void setAporte(BigDecimal aporte) {
        this.aporte = aporte;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    public void setCodigoPromocional(String codigoPromocional) {
        this.codigoPromocional = codigoPromocional;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getMaxEntradasPatrocinadas() {
        return maxEntradasPatrocinadas;
    }

    public void setMaxEntradasPatrocinadas(int maxEntradasPatrocinadas) {
        this.maxEntradasPatrocinadas = maxEntradasPatrocinadas;
    }

    public NivelPatrocinio getNivel() {
        return nivel;
    }

    public void setNivel(NivelPatrocinio nivel) {
        this.nivel = nivel;
    }

    public DTPatrocinio getDt() {
        return new DTPatrocinio(
            id, idInstitucion,
            nombreEdicion, aporte,
            codigoPromocional, fecha,
            maxEntradasPatrocinadas, nivel
        );
    }
}

