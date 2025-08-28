package logica;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import datatypes.DTRegistro;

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

    public int addRegistro(int idPatrocinio, int idTipoRegistro,
            String nicknameAsistente, String nombreEdicion,
            BigDecimal costo, LocalDateTime fecha) {
    	Registro r = new Registro(this.firstAvailableId, idPatrocinio, 
    			idTipoRegistro, nicknameAsistente, 
    			nombreEdicion, costo, fecha);
    	this.registros.put(r.getId(), r);
    	this.firstAvailableId++;
    	return r.getId();
    }

    public DTRegistro getRegistroById(int id) {
        Registro registro = this.registros.get(id);
        
        if (registro == null)
        	return null;

        return new DTRegistro(
            registro.getId(), registro.getIdPatrocinio(),
            registro.getIdTipoRegistro(), registro.getNicknameAsistente(),
            registro.getNombreEdicion(), registro.getCosto(),
            registro.getFecha()
        );
    }

    public List<DTRegistro> getRegistrosDeAsistente(String nicknameAsistente) {
        return registros.values().stream()
                .filter(r -> r.getNicknameAsistente().equalsIgnoreCase(nicknameAsistente))
                .map(Registro::getDTRegistro)
                .collect(Collectors.toList());
    }

    public List<DTRegistro> getRegistrosDeEdicion(String nombreEdicion) {
        return registros.values().stream()
                .filter(r -> r.getNombreEdicion().equalsIgnoreCase(nombreEdicion))
                .map(Registro::getDTRegistro)
                .collect(Collectors.toList());
    }

    public void clear() {
        this.registros.clear();
    }

    public List<DTRegistro> getRegistros() {
        return this.registros.values().stream().map(Registro::getDTRegistro).collect(Collectors.toList());
    }

	public void reset() {
		    this.registros.clear();      
		    this.firstAvailableId = 1;    
		}
		
	}
