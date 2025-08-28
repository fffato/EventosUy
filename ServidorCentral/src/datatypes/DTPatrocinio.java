package datatypes;

import datatypes.NivelPatrocinio;
import java.time.LocalDate;
import java.math.BigDecimal;

public class DTPatrocinio {
    private int id;
    private int idInstitucion;
    private String nombreEdicion;
    private BigDecimal aporte;
    private String codigoPromocional;
    private LocalDate fecha;
    private int maxEntradasPatrocinadas;
    private NivelPatrocinio nivel;

    public DTPatrocinio(int id, int idInstitucion, String nombreEdicion, BigDecimal aporte,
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

    public int getIdInstitucion() {
        return idInstitucion;
    }

    public String getNombreEdicion() {
        return nombreEdicion;
    }

    public BigDecimal getAporte() {
        return aporte;
    }

    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public int getMaxEntradasPatrocinadas() {
        return maxEntradasPatrocinadas;
    }

    public NivelPatrocinio getNivel() {
        return nivel;
    }
}

