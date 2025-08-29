package datatypes;

import java.util.Map;

public class DTDatosRegistroAEdicionDeEvento {
    private Map<String, DTEvento> eventos;
    private Map<String, DTEdicion> ediciones;
    private Map<Integer, DTTipoRegistro> tiposDeRegistro;
    private Map<String, DTAsistente> asistentes;

    public DTDatosRegistroAEdicionDeEvento(
        Map<String, DTEvento> eventos,
        Map<String, DTEdicion> ediciones,
        Map<Integer, DTTipoRegistro> tiposDeRegistro,
        Map<String, DTAsistente> asistentes
    ) {
        this.eventos = eventos;
        this.ediciones = ediciones;
        this.tiposDeRegistro = tiposDeRegistro;
        this.asistentes = asistentes;
    }

    public Map<String, DTEvento> getEventos() {
        return eventos;
    }

    public Map<String, DTEdicion> getEdiciones() {
        return ediciones;
    }

    public Map<Integer, DTTipoRegistro> getTiposDeRegistro() {
        return tiposDeRegistro;
    }

    public Map<String, DTAsistente> getAsistentes() {
        return asistentes;
    }
    
}

