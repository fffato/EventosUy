
package publisher;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para dtRegistro complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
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
     * Obtiene el valor de la propiedad idPatrocinio.
     * 
     */
    public int getIdPatrocinio() {
        return idPatrocinio;
    }

    /**
     * Define el valor de la propiedad idPatrocinio.
     * 
     */
    public void setIdPatrocinio(int value) {
        this.idPatrocinio = value;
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

    /**
     * Obtiene el valor de la propiedad nicknameAsistente.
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
     * Define el valor de la propiedad nicknameAsistente.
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
     * Obtiene el valor de la propiedad costo.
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
     * Define el valor de la propiedad costo.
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
     * Obtiene el valor de la propiedad fecha.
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
     * Define el valor de la propiedad fecha.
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
     * Obtiene el valor de la propiedad asistencia.
     * 
     */
    public boolean isAsistencia() {
        return asistencia;
    }

    /**
     * Define el valor de la propiedad asistencia.
     * 
     */
    public void setAsistencia(boolean value) {
        this.asistencia = value;
    }

}
