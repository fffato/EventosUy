
package publisher;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for dtRegistro complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="dtRegistro">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="idPatrocinio" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="idTipoRegistro" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="nicknameAsistente" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="nombreEdicion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="costo" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="fecha" type="{http://publisher/}localDateTime" minOccurs="0"/>
 *         <element name="asistencia" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtRegistro", propOrder = {
    "id",
    "idPatrocinio",
    "idTipoRegistro",
    "nicknameAsistente",
    "nombreEdicion",
    "costo",
    "fecha",
    "asistencia"
})
public class DtRegistro {

    protected int id;
    protected int idPatrocinio;
    protected int idTipoRegistro;
    protected String nicknameAsistente;
    protected String nombreEdicion;
    protected BigDecimal costo;
    protected LocalDateTime fecha;
    protected boolean asistencia;

    /**
     * Gets the value of the id property.
     * 
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the value of the id property.
     * 
     */
    public void setId(int value) {
        this.id = value;
    }

    /**
     * Gets the value of the idPatrocinio property.
     * 
     */
    public int getIdPatrocinio() {
        return idPatrocinio;
    }

    /**
     * Sets the value of the idPatrocinio property.
     * 
     */
    public void setIdPatrocinio(int value) {
        this.idPatrocinio = value;
    }

    /**
     * Gets the value of the idTipoRegistro property.
     * 
     */
    public int getIdTipoRegistro() {
        return idTipoRegistro;
    }

    /**
     * Sets the value of the idTipoRegistro property.
     * 
     */
    public void setIdTipoRegistro(int value) {
        this.idTipoRegistro = value;
    }

    /**
     * Gets the value of the nicknameAsistente property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNicknameAsistente() {
        return nicknameAsistente;
    }

    /**
     * Sets the value of the nicknameAsistente property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNicknameAsistente(String value) {
        this.nicknameAsistente = value;
    }

    /**
     * Gets the value of the nombreEdicion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombreEdicion() {
        return nombreEdicion;
    }

    /**
     * Sets the value of the nombreEdicion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombreEdicion(String value) {
        this.nombreEdicion = value;
    }

    /**
     * Gets the value of the costo property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCosto() {
        return costo;
    }

    /**
     * Sets the value of the costo property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCosto(BigDecimal value) {
        this.costo = value;
    }

    /**
     * Gets the value of the fecha property.
     * 
     * @return
     *     possible object is
     *     {@link LocalDateTime }
     *     
     */
    public LocalDateTime getFecha() {
        return fecha;
    }

    /**
     * Sets the value of the fecha property.
     * 
     * @param value
     *     allowed object is
     *     {@link LocalDateTime }
     *     
     */
    public void setFecha(LocalDateTime value) {
        this.fecha = value;
    }

    /**
     * Gets the value of the asistencia property.
     * 
     */
    public boolean isAsistencia() {
        return asistencia;
    }

    /**
     * Sets the value of the asistencia property.
     * 
     */
    public void setAsistencia(boolean value) {
        this.asistencia = value;
    }

}
