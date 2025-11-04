
package publisher;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the publisher package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _CostoExcedidoException_QNAME = new QName("http://publisher/", "CostoExcedidoException");
    private final static QName _InstitucionYaExisteExcepcion_QNAME = new QName("http://publisher/", "InstitucionYaExisteExcepcion");
    private final static QName _PatrocinioYaExiste_QNAME = new QName("http://publisher/", "PatrocinioYaExiste");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: publisher
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CostoExcedidoException }
     * 
     * @return
     *     the new instance of {@link CostoExcedidoException }
     */
    public CostoExcedidoException createCostoExcedidoException() {
        return new CostoExcedidoException();
    }

    /**
     * Create an instance of {@link InstitucionYaExisteExcepcion }
     * 
     * @return
     *     the new instance of {@link InstitucionYaExisteExcepcion }
     */
    public InstitucionYaExisteExcepcion createInstitucionYaExisteExcepcion() {
        return new InstitucionYaExisteExcepcion();
    }

    /**
     * Create an instance of {@link PatrocinioYaExiste }
     * 
     * @return
     *     the new instance of {@link PatrocinioYaExiste }
     */
    public PatrocinioYaExiste createPatrocinioYaExiste() {
        return new PatrocinioYaExiste();
    }

    /**
     * Create an instance of {@link DtEdicion }
     * 
     * @return
     *     the new instance of {@link DtEdicion }
     */
    public DtEdicion createDtEdicion() {
        return new DtEdicion();
    }

    /**
     * Create an instance of {@link DtTipoRegistro }
     * 
     * @return
     *     the new instance of {@link DtTipoRegistro }
     */
    public DtTipoRegistro createDtTipoRegistro() {
        return new DtTipoRegistro();
    }

    /**
     * Create an instance of {@link DtPatrocinio }
     * 
     * @return
     *     the new instance of {@link DtPatrocinio }
     */
    public DtPatrocinio createDtPatrocinio() {
        return new DtPatrocinio();
    }

    /**
     * Create an instance of {@link LocalDate }
     * 
     * @return
     *     the new instance of {@link LocalDate }
     */
    public LocalDate createLocalDate() {
        return new LocalDate();
    }

    /**
     * Create an instance of {@link DtInstitucion }
     * 
     * @return
     *     the new instance of {@link DtInstitucion }
     */
    public DtInstitucion createDtInstitucion() {
        return new DtInstitucion();
    }

    /**
     * Create an instance of {@link DtTipoRegistroArray }
     * 
     * @return
     *     the new instance of {@link DtTipoRegistroArray }
     */
    public DtTipoRegistroArray createDtTipoRegistroArray() {
        return new DtTipoRegistroArray();
    }

    /**
     * Create an instance of {@link DtInstitucionArray }
     * 
     * @return
     *     the new instance of {@link DtInstitucionArray }
     */
    public DtInstitucionArray createDtInstitucionArray() {
        return new DtInstitucionArray();
    }

    /**
     * Create an instance of {@link DtPatrocinioArray }
     * 
     * @return
     *     the new instance of {@link DtPatrocinioArray }
     */
    public DtPatrocinioArray createDtPatrocinioArray() {
        return new DtPatrocinioArray();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CostoExcedidoException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CostoExcedidoException }{@code >}
     */
    @XmlElementDecl(namespace = "http://publisher/", name = "CostoExcedidoException")
    public JAXBElement<CostoExcedidoException> createCostoExcedidoException(CostoExcedidoException value) {
        return new JAXBElement<>(_CostoExcedidoException_QNAME, CostoExcedidoException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InstitucionYaExisteExcepcion }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InstitucionYaExisteExcepcion }{@code >}
     */
    @XmlElementDecl(namespace = "http://publisher/", name = "InstitucionYaExisteExcepcion")
    public JAXBElement<InstitucionYaExisteExcepcion> createInstitucionYaExisteExcepcion(InstitucionYaExisteExcepcion value) {
        return new JAXBElement<>(_InstitucionYaExisteExcepcion_QNAME, InstitucionYaExisteExcepcion.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PatrocinioYaExiste }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link PatrocinioYaExiste }{@code >}
     */
    @XmlElementDecl(namespace = "http://publisher/", name = "PatrocinioYaExiste")
    public JAXBElement<PatrocinioYaExiste> createPatrocinioYaExiste(PatrocinioYaExiste value) {
        return new JAXBElement<>(_PatrocinioYaExiste_QNAME, PatrocinioYaExiste.class, null, value);
    }

}
