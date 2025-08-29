package datatypes;

import java.util.List;
import java.util.Map;

public class DTConsultaRegistroAEvento {
    private Map<String, DTAsistente> asistentes;
    private Map<String, List<DTRegistro>> registros;
    private Map<Integer, DTTipoRegistro> tiposDeRegistro;

    public DTConsultaRegistroAEvento(Map<String, DTAsistente> asistentes, Map<String, List<DTRegistro>> registros, Map<Integer, DTTipoRegistro> tiposDeRegistro) {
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
}

