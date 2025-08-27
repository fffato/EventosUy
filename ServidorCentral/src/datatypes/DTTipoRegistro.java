package datatypes;

import java.math.BigDecimal;

public class DTTipoRegistro {
	private int id; //lo asigna manejador
	private String nombre;
	private String descripcion;
	private BigDecimal costo;
	private int cupo;
	private String nombreEdicion; // guarda nombre de la edicion perteneciente
	
	public DTTipoRegistro(String nombre, String descripcion, BigDecimal costo, int cupo, String nombreEdicion) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.costo = costo;
		this.cupo = cupo;
		this.nombreEdicion = nombreEdicion;
	}
	
	public int getId() { 
		return id; 
	}
	
	public String getNombre() { 
		return nombre; 
	}

    public String getDescripcion() {
    	return descripcion; 
    }
  
    public BigDecimal getCosto() { 
    	return costo; 
    }
    
    public int getCupo() { 
    	return cupo; 
    }
    
    public String getNombreEdicion() {
    	return nombreEdicion; 
    }

}

