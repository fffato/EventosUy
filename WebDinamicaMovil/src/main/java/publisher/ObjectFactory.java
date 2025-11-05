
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

    private final static QName _MailExistenteExcepcion_QNAME = new QName("http://publisher/", "MailExistenteExcepcion");
    private final static QName _UsuarioExistenteExcepcion_QNAME = new QName("http://publisher/", "UsuarioExistenteExcepcion");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: publisher
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link MailExistenteExcepcion }
     * 
     * @return
     *     the new instance of {@link MailExistenteExcepcion }
     */
    public MailExistenteExcepcion createMailExistenteExcepcion() {
        return new MailExistenteExcepcion();
    }

    /**
     * Create an instance of {@link UsuarioExistenteExcepcion }
     * 
     * @return
     *     the new instance of {@link UsuarioExistenteExcepcion }
     */
    public UsuarioExistenteExcepcion createUsuarioExistenteExcepcion() {
        return new UsuarioExistenteExcepcion();
    }

    /**
     * Create an instance of {@link DtUsuario }
     * 
     * @return
     *     the new instance of {@link DtUsuario }
     */
    public DtUsuario createDtUsuario() {
        return new DtUsuario();
    }

    /**
     * Create an instance of {@link DtRegistro }
     * 
     * @return
     *     the new instance of {@link DtRegistro }
     */
    public DtRegistro createDtRegistro() {
        return new DtRegistro();
    }

    /**
     * Create an instance of {@link LocalDateTime }
     * 
     * @return
     *     the new instance of {@link LocalDateTime }
     */
    public LocalDateTime createLocalDateTime() {
        return new LocalDateTime();
    }

    /**
     * Create an instance of {@link DtOrganizador }
     * 
     * @return
     *     the new instance of {@link DtOrganizador }
     */
    public DtOrganizador createDtOrganizador() {
        return new DtOrganizador();
    }

    /**
     * Create an instance of {@link DtEdicionExtendido }
     * 
     * @return
     *     the new instance of {@link DtEdicionExtendido }
     */
    public DtEdicionExtendido createDtEdicionExtendido() {
        return new DtEdicionExtendido();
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
     * Create an instance of {@link DtAsistente }
     * 
     * @return
     *     the new instance of {@link DtAsistente }
     */
    public DtAsistente createDtAsistente() {
        return new DtAsistente();
    }

    /**
     * Create an instance of {@link DtRegistroArray }
     * 
     * @return
     *     the new instance of {@link DtRegistroArray }
     */
    public DtRegistroArray createDtRegistroArray() {
        return new DtRegistroArray();
    }

    /**
     * Create an instance of {@link DtUsuarioArray }
     * 
     * @return
     *     the new instance of {@link DtUsuarioArray }
     */
    public DtUsuarioArray createDtUsuarioArray() {
        return new DtUsuarioArray();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link MailExistenteExcepcion }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link MailExistenteExcepcion }{@code >}
     */
    @XmlElementDecl(namespace = "http://publisher/", name = "MailExistenteExcepcion")
    public JAXBElement<MailExistenteExcepcion> createMailExistenteExcepcion(MailExistenteExcepcion value) {
        return new JAXBElement<>(_MailExistenteExcepcion_QNAME, MailExistenteExcepcion.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UsuarioExistenteExcepcion }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link UsuarioExistenteExcepcion }{@code >}
     */
    @XmlElementDecl(namespace = "http://publisher/", name = "UsuarioExistenteExcepcion")
    public JAXBElement<UsuarioExistenteExcepcion> createUsuarioExistenteExcepcion(UsuarioExistenteExcepcion value) {
        return new JAXBElement<>(_UsuarioExistenteExcepcion_QNAME, UsuarioExistenteExcepcion.class, null, value);
    }

}
