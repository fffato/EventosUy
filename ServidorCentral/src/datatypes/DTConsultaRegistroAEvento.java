package datatypes;

import java.util.HashMap;

class DTConsultaRegistroAEvento {
    private Map<String, DTUsuario> usuarios;
    private Map<String, List<DTRegistro>> registros;

    public DTConsultaRegistroAEvento(Map<String, DTUsuario> usuarios, Map<String, List<DTRegistro>> registros) {
        this.usuarios = usuarios;
        this.registros = registros;
    }

    public Map<String, DTUsuario> getUsuarios() {
        return usuarios;
    }

    public Map<String, List<DTRegistro>> getRegistros() {
        return registros;
    }
}

