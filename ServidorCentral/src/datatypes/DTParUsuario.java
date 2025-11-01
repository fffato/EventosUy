package datatypes;

import java.util.Objects;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTParUsuario {
	private String key;
	private DTUsuario usuario;

	public DTParUsuario() {}
	
	public DTParUsuario(String key, DTUsuario usuario) {
		this.setKey(key);
		this.setUsuario(usuario);
	}
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public DTUsuario getUsuario() {
		return usuario;
	}
	
	public void setUsuario(DTUsuario usuario) {
		this.usuario = usuario;
	}
	
	@Override
	public String toString() {
		return key;
	}
	
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof DTParUsuario))
			return false;
		DTParUsuario other = (DTParUsuario) o;
		return Objects.equals(key, other.key) && Objects.equals(usuario, other.usuario);
	}
	
	@Override
	public int hashCode() {
	    return Objects.hash(key, usuario);
	}
}

