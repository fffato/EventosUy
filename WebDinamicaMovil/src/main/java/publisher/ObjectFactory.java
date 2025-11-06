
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

    private final static QName _AsistenteYaEstaRegistradoException_QNAME = new QName("http://publisher/", "AsistenteYaEstaRegistradoException");
    private final static QName _NoHayCuposTipoRegistroException_QNAME = new QName("http://publisher/", "NoHayCuposTipoRegistroException");
    private final static QName _NombreEdicionYaExiste_QNAME = new QName("http://publisher/", "NombreEdicionYaExiste");
    private final static QName _NombreEventoExistenteException_QNAME = new QName("http://publisher/", "NombreEventoExistenteException");
    private final static QName _NombreTipoDeRegistroParaEdicionExistenteException_QNAME = new QName("http://publisher/", "NombreTipoDeRegistroParaEdicionExistenteException");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: publisher
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AsistenteYaEstaRegistradoException }
     * 
     * @return
     *     the new instance of {@link AsistenteYaEstaRegistradoException }
     */
    public AsistenteYaEstaRegistradoException createAsistenteYaEstaRegistradoException() {
        return new AsistenteYaEstaRegistradoException();
    }

    /**
     * Create an instance of {@link NoHayCuposTipoRegistroException }
     * 
     * @return
     *     the new instance of {@link NoHayCuposTipoRegistroException }
     */
    public NoHayCuposTipoRegistroException createNoHayCuposTipoRegistroException() {
        return new NoHayCuposTipoRegistroException();
    }

    /**
     * Create an instance of {@link NombreEdicionYaExiste }
     * 
     * @return
     *     the new instance of {@link NombreEdicionYaExiste }
     */
    public NombreEdicionYaExiste createNombreEdicionYaExiste() {
        return new NombreEdicionYaExiste();
    }

    /**
     * Create an instance of {@link NombreEventoExistenteException }
     * 
     * @return
     *     the new instance of {@link NombreEventoExistenteException }
     */
    public NombreEventoExistenteException createNombreEventoExistenteException() {
        return new NombreEventoExistenteException();
    }

    /**
     * Create an instance of {@link NombreTipoDeRegistroParaEdicionExistenteException }
     * 
     * @return
     *     the new instance of {@link NombreTipoDeRegistroParaEdicionExistenteException }
     */
    public NombreTipoDeRegistroParaEdicionExistenteException createNombreTipoDeRegistroParaEdicionExistenteException() {
        return new NombreTipoDeRegistroParaEdicionExistenteException();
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
     * Create an instance of {@link DtEvento }
     * 
     * @return
     *     the new instance of {@link DtEvento }
     */
    public DtEvento createDtEvento() {
        return new DtEvento();
    }

    /**
     * Create an instance of {@link DtEdicionArray }
     * 
     * @return
     *     the new instance of {@link DtEdicionArray }
     */
    public DtEdicionArray createDtEdicionArray() {
        return new DtEdicionArray();
    }

    /**
     * Create an instance of {@link DtEventoArray }
     * 
     * @return
     *     the new instance of {@link DtEventoArray }
     */
    public DtEventoArray createDtEventoArray() {
        return new DtEventoArray();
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
     * Create an instance of {@link JAXBElement }{@code <}{@link AsistenteYaEstaRegistradoException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link AsistenteYaEstaRegistradoException }{@code >}
     */
    @XmlElementDecl(namespace = "http://publisher/", name = "AsistenteYaEstaRegistradoException")
    public JAXBElement<AsistenteYaEstaRegistradoException> createAsistenteYaEstaRegistradoException(AsistenteYaEstaRegistradoException value) {
        return new JAXBElement<>(_AsistenteYaEstaRegistradoException_QNAME, AsistenteYaEstaRegistradoException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link NoHayCuposTipoRegistroException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link NoHayCuposTipoRegistroException }{@code >}
     */
    @XmlElementDecl(namespace = "http://publisher/", name = "NoHayCuposTipoRegistroException")
    public JAXBElement<NoHayCuposTipoRegistroException> createNoHayCuposTipoRegistroException(NoHayCuposTipoRegistroException value) {
        return new JAXBElement<>(_NoHayCuposTipoRegistroException_QNAME, NoHayCuposTipoRegistroException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link NombreEdicionYaExiste }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link NombreEdicionYaExiste }{@code >}
     */
    @XmlElementDecl(namespace = "http://publisher/", name = "NombreEdicionYaExiste")
    public JAXBElement<NombreEdicionYaExiste> createNombreEdicionYaExiste(NombreEdicionYaExiste value) {
        return new JAXBElement<>(_NombreEdicionYaExiste_QNAME, NombreEdicionYaExiste.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link NombreEventoExistenteException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link NombreEventoExistenteException }{@code >}
     */
    @XmlElementDecl(namespace = "http://publisher/", name = "NombreEventoExistenteException")
    public JAXBElement<NombreEventoExistenteException> createNombreEventoExistenteException(NombreEventoExistenteException value) {
        return new JAXBElement<>(_NombreEventoExistenteException_QNAME, NombreEventoExistenteException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link NombreTipoDeRegistroParaEdicionExistenteException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link NombreTipoDeRegistroParaEdicionExistenteException }{@code >}
     */
    @XmlElementDecl(namespace = "http://publisher/", name = "NombreTipoDeRegistroParaEdicionExistenteException")
    public JAXBElement<NombreTipoDeRegistroParaEdicionExistenteException> createNombreTipoDeRegistroParaEdicionExistenteException(NombreTipoDeRegistroParaEdicionExistenteException value) {
        return new JAXBElement<>(_NombreTipoDeRegistroParaEdicionExistenteException_QNAME, NombreTipoDeRegistroParaEdicionExistenteException.class, null, value);
    }

}
