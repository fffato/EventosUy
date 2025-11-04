
package publisher;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para dtEdicionExtendido complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="dtEdicionExtendido">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="nombre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="sigla" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="inicio" type="{http://publisher/}localDateTime" minOccurs="0"/>
 *         <element name="fin" type="{http://publisher/}localDateTime" minOccurs="0"/>
 *         <element name="ciudad" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="pais" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="nomorganizador" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="tiposRegistro" type="{http://publisher/}dtTipoRegistro" maxOccurs="unbounded" minOccurs="0"/>
 *         <element name="registros" type="{http://publisher/}dtRegistro" maxOccurs="unbounded" minOccurs="0"/>
 *         <element name="patrocinios" type="{http://publisher/}dtPatrocinio" maxOccurs="unbounded" minOccurs="0"/>
 *         <element name="estado" type="{http://publisher/}estadoEdicion" minOccurs="0"/>
 *         <element name="img" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dtEdicionExtendido", propOrder = {
    "nombre",
    "sigla",
    "inicio",
    "fin",
    "ciudad",
    "pais",
    "nomorganizador",
    "tiposRegistro",
    "registros",
    "patrocinios",
    "estado",
    "img"
})
public class DtEdicionExtendido {

    protected String nombre;
    protected String sigla;
    protected LocalDateTime inicio;
    protected LocalDateTime fin;
    protected String ciudad;
    protected String pais;
    protected String nomorganizador;
    @XmlElement(nillable = true)
    protected List<DtTipoRegistro> tiposRegistro;
    @XmlElement(nillable = true)
    protected List<DtRegistro> registros;
    @XmlElement(nillable = true)
    protected List<DtPatrocinio> patrocinios;
    @XmlSchemaType(name = "string")
    protected EstadoEdicion estado;
    protected String img;

    /**
     * Obtiene el valor de la propiedad nombre.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Define el valor de la propiedad nombre.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombre(String value) {
        this.nombre = value;
    }

    /**
     * Obtiene el valor de la propiedad sigla.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSigla() {
        return sigla;
    }

    /**
     * Define el valor de la propiedad sigla.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSigla(String value) {
        this.sigla = value;
    }

    /**
     * Obtiene el valor de la propiedad inicio.
     * 
     * @return
     *     possible object is
     *     {@link LocalDateTime }
     *     
     */
    public LocalDateTime getInicio() {
        return inicio;
    }

    /**
     * Define el valor de la propiedad inicio.
     * 
     * @param value
     *     allowed object is
     *     {@link LocalDateTime }
     *     
     */
    public void setInicio(LocalDateTime value) {
        this.inicio = value;
    }

    /**
     * Obtiene el valor de la propiedad fin.
     * 
     * @return
     *     possible object is
     *     {@link LocalDateTime }
     *     
     */
    public LocalDateTime getFin() {
        return fin;
    }

    /**
     * Define el valor de la propiedad fin.
     * 
     * @param value
     *     allowed object is
     *     {@link LocalDateTime }
     *     
     */
    public void setFin(LocalDateTime value) {
        this.fin = value;
    }

    /**
     * Obtiene el valor de la propiedad ciudad.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCiudad() {
        return ciudad;
    }

    /**
     * Define el valor de la propiedad ciudad.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCiudad(String value) {
        this.ciudad = value;
    }

    /**
     * Obtiene el valor de la propiedad pais.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPais() {
        return pais;
    }

    /**
     * Define el valor de la propiedad pais.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPais(String value) {
        this.pais = value;
    }

    /**
     * Obtiene el valor de la propiedad nomorganizador.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNomorganizador() {
        return nomorganizador;
    }

    /**
     * Define el valor de la propiedad nomorganizador.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNomorganizador(String value) {
        this.nomorganizador = value;
    }

    /**
     * Gets the value of the tiposRegistro property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the tiposRegistro property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTiposRegistro().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DtTipoRegistro }
     * 
     * 
     * @return
     *     The value of the tiposRegistro property.
     */
    public List<DtTipoRegistro> getTiposRegistro() {
        if (tiposRegistro == null) {
            tiposRegistro = new ArrayList<>();
        }
        return this.tiposRegistro;
    }

    /**
     * Gets the value of the registros property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the registros property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRegistros().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DtRegistro }
     * 
     * 
     * @return
     *     The value of the registros property.
     */
    public List<DtRegistro> getRegistros() {
        if (registros == null) {
            registros = new ArrayList<>();
        }
        return this.registros;
    }

    /**
     * Gets the value of the patrocinios property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the patrocinios property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPatrocinios().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DtPatrocinio }
     * 
     * 
     * @return
     *     The value of the patrocinios property.
     */
    public List<DtPatrocinio> getPatrocinios() {
        if (patrocinios == null) {
            patrocinios = new ArrayList<>();
        }
        return this.patrocinios;
    }

    /**
     * Obtiene el valor de la propiedad estado.
     * 
     * @return
     *     possible object is
     *     {@link EstadoEdicion }
     *     
     */
    public EstadoEdicion getEstado() {
        return estado;
    }

    /**
     * Define el valor de la propiedad estado.
     * 
     * @param value
     *     allowed object is
     *     {@link EstadoEdicion }
     *     
     */
    public void setEstado(EstadoEdicion value) {
        this.estado = value;
    }

    /**
     * Obtiene el valor de la propiedad img.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getImg() {
        return img;
    }

    /**
     * Define el valor de la propiedad img.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setImg(String value) {
        this.img = value;
    }

}
