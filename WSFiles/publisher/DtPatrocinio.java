
package publisher;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for dtPatrocinio complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>{@code
 * <complexType name="dtPatrocinio">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="id" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="idInstitucion" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="nombreInstitucion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="nombreEdicion" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="aporte" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="codigoPromocional" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="fecha" type="{http://publisher/}localDate" minOccurs="0"/>
 *         <element name="maxEntradasPatrocinadas" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="nivel" type="{http://publisher/}nivelPatrocinio" minOccurs="0"/>
 *         <element name="idTipoRegistro" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtPatrocinio", propOrder = {
    "id",
    "idInstitucion",
    "nombreInstitucion",
    "nombreEdicion",
    "aporte",
    "codigoPromocional",
    "fecha",
    "maxEntradasPatrocinadas",
    "nivel",
    "idTipoRegistro"
})
public class DtPatrocinio {

    protected int id;
    protected int idInstitucion;
    protected String nombreInstitucion;
    protected String nombreEdicion;
    protected BigDecimal aporte;
    protected String codigoPromocional;
    protected LocalDate fecha;
    protected int maxEntradasPatrocinadas;
    @XmlSchemaType(name = "string")
    protected NivelPatrocinio nivel;
    protected int idTipoRegistro;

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
     * Gets the value of the idInstitucion property.
     * 
     */
    public int getIdInstitucion() {
        return idInstitucion;
    }

    /**
     * Sets the value of the idInstitucion property.
     * 
     */
    public void setIdInstitucion(int value) {
        this.idInstitucion = value;
    }

    /**
     * Gets the value of the nombreInstitucion property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombreInstitucion() {
        return nombreInstitucion;
    }

    /**
     * Sets the value of the nombreInstitucion property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombreInstitucion(String value) {
        this.nombreInstitucion = value;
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
     * Gets the value of the aporte property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAporte() {
        return aporte;
    }

    /**
     * Sets the value of the aporte property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAporte(BigDecimal value) {
        this.aporte = value;
    }

    /**
     * Gets the value of the codigoPromocional property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodigoPromocional() {
        return codigoPromocional;
    }

    /**
     * Sets the value of the codigoPromocional property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodigoPromocional(String value) {
        this.codigoPromocional = value;
    }

    /**
     * Gets the value of the fecha property.
     * 
     * @return
     *     possible object is
     *     {@link LocalDate }
     *     
     */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Sets the value of the fecha property.
     * 
     * @param value
     *     allowed object is
     *     {@link LocalDate }
     *     
     */
    public void setFecha(LocalDate value) {
        this.fecha = value;
    }

    /**
     * Gets the value of the maxEntradasPatrocinadas property.
     * 
     */
    public int getMaxEntradasPatrocinadas() {
        return maxEntradasPatrocinadas;
    }

    /**
     * Sets the value of the maxEntradasPatrocinadas property.
     * 
     */
    public void setMaxEntradasPatrocinadas(int value) {
        this.maxEntradasPatrocinadas = value;
    }

    /**
     * Gets the value of the nivel property.
     * 
     * @return
     *     possible object is
     *     {@link NivelPatrocinio }
     *     
     */
    public NivelPatrocinio getNivel() {
        return nivel;
    }

    /**
     * Sets the value of the nivel property.
     * 
     * @param value
     *     allowed object is
     *     {@link NivelPatrocinio }
     *     
     */
    public void setNivel(NivelPatrocinio value) {
        this.nivel = value;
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

}
