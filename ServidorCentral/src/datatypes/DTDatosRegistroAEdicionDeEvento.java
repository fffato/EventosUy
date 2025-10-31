package datatypes;

import java.util.HashMap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTDatosRegistroAEdicionDeEvento {
	private HashMap<String, DTEvento> eventos;
	private HashMap<String, DTEdicion> ediciones;
	private HashMap<Integer, DTTipoRegistro> tiposDeRegistro;
	private HashMap<String, DTAsistente> asistentes;

    public DTDatosRegistroAEdicionDeEvento() {}

	public DTDatosRegistroAEdicionDeEvento(HashMap<String, DTEvento> eventos, HashMap<String, DTEdicion> ediciones,
			HashMap<Integer, DTTipoRegistro> tiposDeRegistro, HashMap<String, DTAsistente> asistentes) {
		this.eventos = eventos;
		this.ediciones = ediciones;
		this.tiposDeRegistro = tiposDeRegistro;
		this.asistentes = asistentes;
	}

	public HashMap<String, DTEvento> getEventos() {
		return eventos;
	}

	public HashMap<String, DTEdicion> getEdiciones() {
		return ediciones;
	}

	public HashMap<Integer, DTTipoRegistro> getTiposDeRegistro() {
		return tiposDeRegistro;
	}

	public HashMap<String, DTAsistente> getAsistentes() {
		return asistentes;
	}

	public void setEventos(HashMap<String, DTEvento> eventos) {
		this.eventos = eventos;
	}

	public void setEdiciones(HashMap<String, DTEdicion> ediciones) {
		this.ediciones = ediciones;
	}

	public void setTiposDeRegistro(HashMap<Integer, DTTipoRegistro> tiposDeRegistro) {
		this.tiposDeRegistro = tiposDeRegistro;
	}

	public void setAsistentes(HashMap<String, DTAsistente> asistentes) {
		this.asistentes = asistentes;
	}

}
