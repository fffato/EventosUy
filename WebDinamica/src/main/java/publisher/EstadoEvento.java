
package publisher;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para estadoEvento.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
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
