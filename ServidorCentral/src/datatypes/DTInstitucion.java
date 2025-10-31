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
	private String img;

    public DTInstitucion() {}

	public DTInstitucion(int id, String nombre, String website, String descripcion, ArrayList<String> asistentes,
			String img) {
		this.nombre = nombre;
		this.website = website;
		this.descripcion = descripcion;
		this.asistentes = asistentes;
		this.id = id;
		this.img = img;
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

	public String getImg() {
		return img;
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

	public void setImg(String img) {
		this.img = img;
	}

}
