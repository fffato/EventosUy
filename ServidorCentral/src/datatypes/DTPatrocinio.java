package datatypes;

import java.time.LocalDate;
import java.math.BigDecimal;

public class DTPatrocinio {
    private int id;
    private int idInstitucion;
    private String nombreInstitucion;
    private String nombreEdicion;
    private BigDecimal aporte;
    private String codigoPromocional;
    private LocalDate fecha;
    private int maxEntradasPatrocinadas;
    private NivelPatrocinio nivel;
    private int idTipoRegistro;

    public DTPatrocinio(int id, int idInstitucion, String nombreEdicion, BigDecimal aporte,
                      String codigoPromocional, LocalDate fecha, int maxEntradasPatrocinadas, 
                      NivelPatrocinio nivel,String nombreInstitucion, int idTipoRegistro) {
        this.id = id;
        this.idInstitucion = idInstitucion;
        this.nombreEdicion = nombreEdicion;
        this.aporte = aporte;
        this.codigoPromocional = codigoPromocional;
        this.fecha = fecha;
        this.maxEntradasPatrocinadas = maxEntradasPatrocinadas;
        this.nivel = nivel;
        this.nombreInstitucion=nombreInstitucion;
        this.idTipoRegistro = idTipoRegistro;
    }

    public int getId() {
        return id;
    }

    public int getIdInstitucion() {
        return idInstitucion;
    }
    public String getNombreInstitucion() {
    	return this.nombreInstitucion;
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
    
    public String toString() {
        return new StringBuilder()
            .append("Patrocinio #").append(id).append("\n")
            .append(" Edición: ").append(nombreEdicion).append("\n")
            .append(" Institución ID: ").append(idInstitucion).append("\n")
            .append(" Aporte: ").append(aporte != null ? aporte.toPlainString() : "N/A").append("\n")
            .append(" Código promocional: ").append(codigoPromocional != null ? codigoPromocional : "N/A").append("\n")
            .append(" Fecha: ").append(fecha != null ? fecha : "N/A").append("\n")
            .append(" Entradas patrocinadas: ").append(maxEntradasPatrocinadas).append("\n")
            .append(" Nivel: ").append(nivel != null ? nivel : "N/A")
            .toString();
    }

	public int getIdTipoRegistro() {
		return idTipoRegistro;
	}
    
}

