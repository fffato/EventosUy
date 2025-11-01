package datatypes;

import java.util.Objects;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTParEvento {
	private String key;
	private DTEvento evento;

	public DTParEvento() {}
	
	public DTParEvento(String key, DTEvento evento) {
		this.setKey(key);
		this.setEvento(evento);
	}
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public DTEvento getEvento() {
		return evento;
	}
	
	public void setEvento(DTEvento evento) {
		this.evento = evento;
	}
	
	@Override
	public String toString() {
		return key;
	}
	
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof DTParEvento))
			return false;
		DTParEvento other = (DTParEvento) o;
		return Objects.equals(key, other.key) && Objects.equals(evento, other.evento);
	}
	
	@Override
	public int hashCode() {
	    return Objects.hash(key, evento);
	}
}

