package logica;

import java.math.BigDecimal;

import datatypes.DTTipoRegistro;

public class TipoRegistro {
	private int id; //lo asigna manejador
	private String nombre;
	private String descripcion;
	private BigDecimal costo;
	private int cupo;
	private String nombreEdicion; // guarda nombre de la edicion perteneciente
	
	public TipoRegistro(String nombre, String descripcion, BigDecimal costo, int cupo, String nombreEdicion) {
		this.id = 0; //inicializacion
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.costo = costo;
		this.cupo = cupo;
		this.nombreEdicion = nombreEdicion;
	}
	
	public void setId(int id) {
		this.id = id; 
	}  
	
	public int getId() { 
		return id; 
	}
	
	public String getNombre() { 
		return nombre; 
	}
	
    public void setNombre(String nombre) { 
    	this.nombre = nombre; 
    }

    public String getDescripcion() {
    	return descripcion; 
    }
  
    public void setDescripcion(String descripcion) { 
    	this.descripcion = descripcion; 
    }

    public BigDecimal getCosto() { 
    	return costo; 
    }
    
    public void setCosto(BigDecimal costo) { 
    	this.costo = costo; 
    }

    public int getCupo() { 
    	return cupo; 
    }
    
    public void setCupo(int cupo) { 
    	this.cupo = cupo; 
    }

    public String getNombreEdicion() {
    	return nombreEdicion; 
    }
    
    public void setNombreEdicion(String nombreEdicion) { 
    	this.nombreEdicion = nombreEdicion; 
    }

    public String toString() {
        return "TipoRegistro: " + nombre + ", id:" + id + ", edicion:" + nombreEdicion;
    }
    
	public DTTipoRegistro getDt() {
		return new DTTipoRegistro(id, nombre, descripcion, costo, cupo, nombreEdicion);
	}
}

