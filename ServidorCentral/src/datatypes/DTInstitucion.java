package datatypes;

import java.util.ArrayList;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTInstitucion {
	private int id; // unico
	private String nombre;
	private String website;
	private String descripcion;
	private ArrayList<String> asistentes; // coleccion de identificadores de asistentes
	private String img64;

    public DTInstitucion() {}

	public DTInstitucion(int id, String nombre, String website, String descripcion, ArrayList<String> asistentes,
			  String img64) {
		this.nombre = nombre;
		this.website = website;
		this.descripcion = descripcion;
		this.asistentes = asistentes;
		this.id = id;
		this.img64 = img64;
	}

	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getWebsite() {
		return website;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public ArrayList<String> getAsistentes() {
		return asistentes;
	}

	

	public void setId(int id) {
		this.id = id;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setWebsite(String website) {
		this.website = website;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setAsistentes(ArrayList<String> asistentes) {
		this.asistentes = asistentes;
	}
	
	public String getimg64() {
		return img64;
	}
	
	public void setimg64(String img64) {
		this.img64 = img64;
	}


}
