
package publisher;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for nivelPatrocinio.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <pre>{@code
 * <simpleType name="nivelPatrocinio">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="BRONCE"/>
 *     <enumeration value="PLATA"/>
 *     <enumeration value="ORO"/>
 *     <enumeration value="PLATINO"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "nivelPatrocinio")
@XmlEnum
public enum NivelPatrocinio {

    BRONCE,
    PLATA,
    ORO,
    PLATINO;

    public String value() {
        return name();
    }

    public static NivelPatrocinio fromValue(String v) {
        return valueOf(v);
    }

}
