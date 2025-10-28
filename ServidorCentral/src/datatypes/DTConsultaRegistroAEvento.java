package datatypes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTConsultaRegistroAEvento {
	private HashMap<String, DTAsistente> asistentes;
	private HashMap<String, ArrayList<DTRegistro>> registros;
	private HashMap<Integer, DTTipoRegistro> tiposDeRegistro;

    public DTConsultaRegistroAEvento() {}

	public DTConsultaRegistroAEvento(Map<String, DTAsistente> asistentes, Map<String, List<DTRegistro>> registros,
			Map<Integer, DTTipoRegistro> tiposDeRegistro) {
		this.asistentes = new HashMap<String, DTAsistente>(asistentes);
		
		this.registros = new HashMap<String, ArrayList<DTRegistro>>();
		for (String key : registros.keySet())
			this.registros.put(key, new ArrayList<DTRegistro>(registros.get(key)));
		
		this.tiposDeRegistro = new HashMap<Integer, DTTipoRegistro>(tiposDeRegistro);
	}

	public Map<String, DTAsistente> getUsuarios() {
		return asistentes;
	}

	public Map<String, ArrayList<DTRegistro>> getRegistros() {
		return registros;
	}

	public Map<Integer, DTTipoRegistro> getTiposDeRegistro() {
		return tiposDeRegistro;
	}

	public Map<String, DTAsistente> getAsistentes() {
		return asistentes;
	}

	public void setAsistentes(Map<String, DTAsistente> asistentes) {
		this.asistentes = asistentes;
	}

	public void setRegistros(Map<String, ArrayList<DTRegistro>> registros) {
		this.registros = registros;
	}

	public void setTiposDeRegistro(Map<Integer, DTTipoRegistro> tiposDeRegistro) {
		this.tiposDeRegistro = tiposDeRegistro;
	}

}
