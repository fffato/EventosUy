package datatypes;

import java.util.HashMap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTAltaEdicionEvento {
	private HashMap<String, DTOrganizador> organizadores;
	private HashMap<String, DTEvento> eventos;

    public DTAltaEdicionEvento() {}

	public DTAltaEdicionEvento(HashMap<String, DTOrganizador> organizadores, HashMap<String, DTEvento> eventos) {
		this.organizadores = organizadores;
		this.eventos = eventos;
	}

	public void setOrganizadores(HashMap<String, DTOrganizador> organizadores) {
		this.organizadores = organizadores;
	}

	public void setEventos(HashMap<String, DTEvento> eventos) {
		this.eventos = eventos;
	}

	public HashMap<String, DTOrganizador> getOrganizadores() {
		return this.organizadores;
	}

	public HashMap<String, DTEvento> getEventos() {
		return this.eventos;
	}

}
