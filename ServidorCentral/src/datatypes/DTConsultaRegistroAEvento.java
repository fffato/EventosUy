package datatypes;

import java.util.List;
import java.util.Map;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTConsultaRegistroAEvento {
	private Map<String, DTAsistente> asistentes;
	private Map<String, List<DTRegistro>> registros;
	private Map<Integer, DTTipoRegistro> tiposDeRegistro;

    public DTConsultaRegistroAEvento() {}

	public DTConsultaRegistroAEvento(Map<String, DTAsistente> asistentes, Map<String, List<DTRegistro>> registros,
			Map<Integer, DTTipoRegistro> tiposDeRegistro) {
		this.asistentes = asistentes;
		this.registros = registros;
		this.tiposDeRegistro = tiposDeRegistro;
	}

	public Map<String, DTAsistente> getUsuarios() {
		return asistentes;
	}

	public Map<String, List<DTRegistro>> getRegistros() {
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

	public void setRegistros(Map<String, List<DTRegistro>> registros) {
		this.registros = registros;
	}

	public void setTiposDeRegistro(Map<Integer, DTTipoRegistro> tiposDeRegistro) {
		this.tiposDeRegistro = tiposDeRegistro;
	}

}
