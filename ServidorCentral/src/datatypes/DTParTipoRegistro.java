package datatypes;

import java.util.Objects;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTParTipoRegistro {
	private Integer key;
	private DTTipoRegistro tipoRegistro;

	public DTParTipoRegistro() {}
	
	public DTParTipoRegistro(Integer key, DTTipoRegistro tipoRegistro) {
		this.setKey(key);
		this.setTipoRegistro(tipoRegistro);
	}
	
	public Integer getKey() {
		return key;
	}
	
	public void setKey(Integer key) {
		this.key = key;
	}
	
	public DTTipoRegistro getTipoRegistro() {
		return tipoRegistro;
	}
	
	public void setTipoRegistro(DTTipoRegistro tipoRegistro) {
		this.tipoRegistro = tipoRegistro;
	}
	
	@Override
    public String toString() {
        return Integer.toString(key);
    }
	
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof DTParTipoRegistro))
			return false;
		DTParTipoRegistro other = (DTParTipoRegistro) o;
		return Objects.equals(key, other.key) && Objects.equals(tipoRegistro, other.tipoRegistro);
	}
	
	@Override
	public int hashCode() {
	    return Objects.hash(key, tipoRegistro);
	}
}

