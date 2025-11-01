package datatypes;

import java.util.Objects;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTParEdicion {
	private String key;
	private DTEdicion edicion;

	public DTParEdicion() {}
	
	public DTParEdicion(String key, DTEdicion edicion) {
		this.setKey(key);
		this.setEdicion(edicion);
	}
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public DTEdicion getEdicion() {
		return edicion;
	}
	
	public void setEdicion(DTEdicion edicion) {
		this.edicion = edicion;
	}
	
	@Override
	public String toString() {
		return key;
	}
	
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof DTParEdicion))
			return false;
		DTParEdicion other = (DTParEdicion) o;
		return Objects.equals(key, other.key) && Objects.equals(edicion, other.edicion);
	}
	
	@Override
	public int hashCode() {
	    return Objects.hash(key, edicion);
	}
}

