package datatypes;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public enum EstadoEdicion {
	INGRESADA, ACEPTADA, RECHAZADA
}
