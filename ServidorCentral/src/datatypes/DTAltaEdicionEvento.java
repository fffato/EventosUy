package datatypes;

import java.util.Map;

public class DTAltaEdicionEvento {
	Map<String, DTOrganizador> organizadores;
	Map<String, DTEvento> eventos;
	
	public DTAltaEdicionEvento(Map<String, DTOrganizador> organizadores, Map<String, DTEvento> eventos) {
		this.organizadores = organizadores;
		this.eventos = eventos;
	}
	
	public Map<String, DTOrganizador> getOrganizadores() {
		return this.organizadores;
	}
	
	public Map<String, DTEvento> getEventos() {
		return this.eventos;
	}
}
