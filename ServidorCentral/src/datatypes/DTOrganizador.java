package datatypes;

import java.util.List;
import java.util.Set;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTOrganizador extends DTUsuario {
	private String descripcion;
	private String webSite;
	private List<String> nombreEdiciones;
	private Set<String> seguidos;    
    private Set<String> seguidores;

    public DTOrganizador() {}

	public DTOrganizador(String nickname, String nombre, String mail, String password, String descripcion,
			String webSite, List<String> nombreEdiciones, String img, Set<String> seguidos, Set<String> seguidores) {
		super(nickname, nombre, mail, password, img);
		this.descripcion = descripcion;
		this.webSite = webSite;
		this.nombreEdiciones = nombreEdiciones;
		this.seguidos = seguidos;
        this.seguidores = seguidores;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public String getWebSite() {
		return this.webSite;
	}

	public List<String> getEdiciones() {
		return nombreEdiciones;
	}
	
    public List<String> listarSeguidosNicknames() {
    	return List.copyOf(seguidos); 
    }
    
    public List<String> listarSeguidoresNicknames() {
    	return List.copyOf(seguidores); 
    }

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setWebSite(String webSite) {
		this.webSite = webSite;
	}

	public void setNombreEdiciones(List<String> nombreEdiciones) {
		this.nombreEdiciones = nombreEdiciones;
	}

	public void setSeguidos(Set<String> seguidos) {
		this.seguidos = seguidos;
	}

	public void setSeguidores(Set<String> seguidores) {
		this.seguidores = seguidores;
	}

}
