package datatypes;

import java.util.Set;

public class DTInstitucion {
	private int id; // unico
	private String nombre;
	private String website;
	private String descripcion;
	private Set<String> asistentes; // coleccion de identificadores de asistentes
	private String img;

	public DTInstitucion(int id, String nombre, String website, String descripcion, Set<String> asistentes,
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

	public Set<String> getAsistentes() {
		return asistentes;
	}

	public String getImg() {
		return img;
	}

}
