package datatypes;

import java.util.Map;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTAltaEdicionEvento {
	private Map<String, DTOrganizador> organizadores;
	private Map<String, DTEvento> eventos;

    public DTAltaEdicionEvento() {}

	public DTAltaEdicionEvento(Map<String, DTOrganizador> organizadores, Map<String, DTEvento> eventos) {
		this.organizadores = organizadores;
		this.eventos = eventos;
	}

	public void setOrganizadores(Map<String, DTOrganizador> organizadores) {
		this.organizadores = organizadores;
	}

	public void setEventos(Map<String, DTEvento> eventos) {
		this.eventos = eventos;
	}

	public Map<String, DTOrganizador> getOrganizadores() {
		return this.organizadores;
	}

	public Map<String, DTEvento> getEventos() {
		return this.eventos;
	}

}
