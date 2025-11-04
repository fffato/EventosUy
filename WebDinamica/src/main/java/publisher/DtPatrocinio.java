
package publisher;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para dtPatrocinio complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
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
     * Obtiene el valor de la propiedad id.
     * 
     */
    public int getId() {
        return id;
    }

    /**
     * Define el valor de la propiedad id.
     * 
     */
    public void setId(int value) {
        this.id = value;
    }

    /**
     * Obtiene el valor de la propiedad idInstitucion.
     * 
     */
    public int getIdInstitucion() {
        return idInstitucion;
    }

    /**
     * Define el valor de la propiedad idInstitucion.
     * 
     */
    public void setIdInstitucion(int value) {
        this.idInstitucion = value;
    }

    /**
     * Obtiene el valor de la propiedad nombreInstitucion.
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
     * Define el valor de la propiedad nombreInstitucion.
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
     * Obtiene el valor de la propiedad nombreEdicion.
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
     * Define el valor de la propiedad nombreEdicion.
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
     * Obtiene el valor de la propiedad aporte.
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
     * Define el valor de la propiedad aporte.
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
     * Obtiene el valor de la propiedad codigoPromocional.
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
     * Define el valor de la propiedad codigoPromocional.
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
     * Obtiene el valor de la propiedad fecha.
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
     * Define el valor de la propiedad fecha.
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
     * Obtiene el valor de la propiedad maxEntradasPatrocinadas.
     * 
     */
    public int getMaxEntradasPatrocinadas() {
        return maxEntradasPatrocinadas;
    }

    /**
     * Define el valor de la propiedad maxEntradasPatrocinadas.
     * 
     */
    public void setMaxEntradasPatrocinadas(int value) {
        this.maxEntradasPatrocinadas = value;
    }

    /**
     * Obtiene el valor de la propiedad nivel.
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
     * Define el valor de la propiedad nivel.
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
     * Obtiene el valor de la propiedad idTipoRegistro.
     * 
     */
    public int getIdTipoRegistro() {
        return idTipoRegistro;
    }

    /**
     * Define el valor de la propiedad idTipoRegistro.
     * 
     */
    public void setIdTipoRegistro(int value) {
        this.idTipoRegistro = value;
    }

}
