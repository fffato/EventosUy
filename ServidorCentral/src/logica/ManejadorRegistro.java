package logica;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ManejadorRegistro {
    private static ManejadorRegistro instance;
    private int firstAvailableId;

    private Map<Integer, Registro> registros;

    private ManejadorRegistro() {
        this.registros = new HashMap<>();
        this.firstAvailableId = 1;
    }

    public static ManejadorRegistro getInstance() {
        if (instance == null) {
            instance = new ManejadorRegistro();
        }
        return instance;
    }

    public void addRegistro(Registro registro) {
        this.registros.put(registro.getId(), registro);
    }

    public Registro getRegistroById(int id) {
        return this.registros.get(id);
    }

    public List<Registro> getRegistrosDeAsistente(String nicknameAsistente) {
        return registros.values().stream()
                .filter(r -> r.getNicknameAsistente().equalsIgnoreCase(nicknameAsistente))
                .collect(Collectors.toList());
    }

    public List<Registro> getRegistrosDeEdicion(String nombreEdicion) {
        return registros.values().stream()
                .filter(r -> r.getNombreEdicion().equalsIgnoreCase(nombreEdicion))
                .collect(Collectors.toList());
    }

    public void clear() {
        this.registros.clear();
    }

    public List<Registro> getRegistros() {
        return new ArrayList<>(this.registros.values());
    }
    
    public void crear(int id, int idPatrocinio, int idTipoRegistro,
            String nicknameAsistente, String nombreEdicion,
            BigDecimal costo, LocalDateTime fecha) {
    	Registro r = new Registro(id, idPatrocinio, idTipoRegistro, nicknameAsistente, nombreEdicion, costo, fecha);
    	this.registros.put(r.getId(), r);
    }
}
