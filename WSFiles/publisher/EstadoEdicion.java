
package publisher;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for estadoEdicion.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <pre>{@code
 * <simpleType name="estadoEdicion">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="INGRESADA"/>
 *     <enumeration value="ACEPTADA"/>
 *     <enumeration value="RECHAZADA"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "estadoEdicion")
@XmlEnum
public enum EstadoEdicion {

    INGRESADA,
    ACEPTADA,
    RECHAZADA;

    public String value() {
        return name();
    }

    public static EstadoEdicion fromValue(String v) {
        return valueOf(v);
    }

}
