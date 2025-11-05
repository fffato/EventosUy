
package publisher;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for estadoEvento.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <pre>{@code
 * <simpleType name="estadoEvento">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="FINALIZADO"/>
 *     <enumeration value="ENCURSO"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "estadoEvento")
@XmlEnum
public enum EstadoEvento {

    FINALIZADO,
    ENCURSO;

    public String value() {
        return name();
    }

    public static EstadoEvento fromValue(String v) {
        return valueOf(v);
    }

}
