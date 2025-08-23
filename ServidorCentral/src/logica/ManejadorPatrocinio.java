package logica;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ManejadorPatrocinio {
    private final HashMap<Integer, Patrocinio> patrocinioMap;
    private static ManejadorPatrocinio instance;

    private ManejadorPatrocinio() {
        this.patrocinioMap = new HashMap<>();
    }

    // Preguntarle al profe si el programa es de varios hilos
    public static ManejadorPatrocinio getInstance() {
        if (instance == null) 
            instance = new ManejadorPatrocinio();
        return instance;
    }

    public void addPatrocinio(Patrocinio p) {
        if (p == null) throw new IllegalArgumentException("Patrocinio no puede ser null");
        patrocinioMap.put(p.getId(), p);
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
        if (nombreEdicion == null) return result;
        for (Patrocinio p : patrocinioMap.values()) {
            if (nombreEdicion.equalsIgnoreCase(p.getNombreEdicion())) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}

