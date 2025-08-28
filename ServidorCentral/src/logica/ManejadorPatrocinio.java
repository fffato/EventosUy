package logica;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import datatypes.NivelPatrocinio;

import java.math.BigDecimal;
import java.time.LocalDate;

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
                      NivelPatrocinio nivel) {
        Patrocinio p = new Patrocinio(this.firstAvailableId, idInstitucion, nombreEdicion, aporte,
                      codigoPromocional, fecha, maxEntradasPatrocinadas, 
                      nivel);
        patrocinioMap.put(p.getId(), p);
        this.firstAvailableId++;
        return p.getId();
    }

    public boolean removePatrocinio(int id) {
        return patrocinioMap.remove(id) != null;
    }	

    public Patrocinio getPatrocinio(int idInstitucion, String nombreEdicion) {
        if (nombreEdicion == null) return null;
        for (Patrocinio p : patrocinioMap.values()) {
            if (p.getIdInstitucion() == idInstitucion &&
                nombreEdicion.equalsIgnoreCase(p.getNombreEdicion())) {
                return p;
            }
        }
        return null;
    }

    public List<Patrocinio> getPatrocinios(int idInstitucion) {
        List<Patrocinio> resultado = new ArrayList<>();
        for (Patrocinio p : patrocinioMap.values()) {
            if (p.getIdInstitucion() == idInstitucion) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Patrocinio> getPatrocinios(String nombreEdicion) {
        List<Patrocinio> resultado = new ArrayList<>();
        if (nombreEdicion == null) return resultado;
        for (Patrocinio p : patrocinioMap.values()) {
            if (nombreEdicion.equalsIgnoreCase(p.getNombreEdicion())) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}

