package logica;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;

import datatypes.DTPatrocinio;
import datatypes.NivelPatrocinio;

public class ManejadorPatrocinio {
    private final HashMap<Integer, Patrocinio> patrocinioMap;
    private static ManejadorPatrocinio instance;
    private int firstAvailableId;

    private ManejadorPatrocinio() {
        this.patrocinioMap = new HashMap<>();
        this.firstAvailableId = 1;
    }

    public static ManejadorPatrocinio getInstance() {
        if (instance == null) 
            instance = new ManejadorPatrocinio();
        return instance;
    }

    public int addPatrocinio(int idInstitucion, String nombreEdicion, BigDecimal aporte,
                      String codigoPromocional, LocalDate fecha, int maxEntradasPatrocinadas, 
                      NivelPatrocinio nivel,String nombreInstitucion, int idTipoRegistro) {
        Patrocinio p = new Patrocinio(
            this.firstAvailableId, idInstitucion,
            nombreEdicion, aporte,
            codigoPromocional, fecha,
            maxEntradasPatrocinadas, nivel,nombreInstitucion, idTipoRegistro);

        this.firstAvailableId++;
        patrocinioMap.put(p.getId(), p);
        return p.getId();
    }

    public boolean removePatrocinio(int id) {
        return patrocinioMap.remove(id) != null;
    }	

    public DTPatrocinio getPatrocinio(int idInstitucion, String nombreEdicion) {
        if (nombreEdicion == null)
            return null;

        for (Patrocinio p : patrocinioMap.values()) {
            if (p.getIdInstitucion() == idInstitucion &&
                nombreEdicion.equalsIgnoreCase(p.getNombreEdicion())) {
                return p.getDt();
            }
        }

        return null;
    }

    public List<DTPatrocinio> getPatrociniosPorIdInstitucion(int idInstitucion) {
        List<DTPatrocinio> resultado = new ArrayList<>();
        for (Patrocinio p : patrocinioMap.values()) {
            if (p.getIdInstitucion() == idInstitucion) {
                resultado.add(p.getDt());
            }
        }
        return resultado;
    }		

    public List<DTPatrocinio> getPatrociniosPorNombreEdicion(String nombreEdicion) {
        List<DTPatrocinio> resultado = new ArrayList<>();
        if (nombreEdicion == null) 
        	return resultado;	
        
        for (Patrocinio p : patrocinioMap.values()) {
            if (nombreEdicion.equalsIgnoreCase(p.getNombreEdicion())) {
                resultado.add(p.getDt());
            }
        }
        return resultado;
    }
    
    public void clear() {
    	this.patrocinioMap.clear();
    }
    
    public List<DTPatrocinio> getPatrocinios() {
    	return this.patrocinioMap.values().stream().map(p -> p.getDt()).toList();
    }
    
    public DTPatrocinio getPatrocinioPorId(int idPatrocinio) throws IllegalArgumentException {
    	if (!this.patrocinioMap.containsKey(idPatrocinio)) 
    		throw new IllegalArgumentException("No existe un patrocinio con id " + idPatrocinio);
    	
    	return this.patrocinioMap.get(idPatrocinio).getDt();
    }
}
