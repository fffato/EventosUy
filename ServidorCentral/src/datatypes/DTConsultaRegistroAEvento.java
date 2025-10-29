package datatypes;

import java.util.ArrayList;
import java.util.HashMap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTConsultaRegistroAEvento {
	private HashMap<String, DTAsistente> asistentes;
	private HashMap<String, ArrayList<DTRegistro>> registros;
	private HashMap<Integer, DTTipoRegistro> tiposDeRegistro;

    public DTConsultaRegistroAEvento() {}

	public DTConsultaRegistroAEvento(
			HashMap<String, DTAsistente> asistentes,
			HashMap<String, ArrayList<DTRegistro>> registros,
			HashMap<Integer, DTTipoRegistro> tiposDeRegistro) 
	{
		this.asistentes = asistentes;
		this.registros = registros;
		this.tiposDeRegistro = tiposDeRegistro;
	}

	public HashMap<String, DTAsistente> getUsuarios() {
		return asistentes;
	}

	public HashMap<String, ArrayList<DTRegistro>> getRegistros() {
		return registros;
	}

	public HashMap<Integer, DTTipoRegistro> getTiposDeRegistro() {
		return tiposDeRegistro;
	}

	public HashMap<String, DTAsistente> getAsistentes() {
		return asistentes;
	}

	public void setAsistentes(HashMap<String, DTAsistente> asistentes) {
		this.asistentes = asistentes;
	}

	public void setRegistros(HashMap<String, ArrayList<DTRegistro>> registros) {
		this.registros = registros;
	}

	public void setTiposDeRegistro(HashMap<Integer, DTTipoRegistro> tiposDeRegistro) {
		this.tiposDeRegistro = tiposDeRegistro;
	}

}
