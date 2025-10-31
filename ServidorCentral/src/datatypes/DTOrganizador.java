package datatypes;

import java.util.ArrayList;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTOrganizador extends DTUsuario {
	private String descripcion;
	private String webSite;
	private ArrayList<String> nombreEdiciones;
	private ArrayList<String> seguidos;    
    private ArrayList<String> seguidores;

    public DTOrganizador() {}

	public DTOrganizador(String nickname, String nombre, String mail, String password, String descripcion,
			String webSite, ArrayList<String> nombreEdiciones, String img, ArrayList<String> seguidos, ArrayList<String> seguidores) {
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

	public ArrayList<String> getEdiciones() {
		return nombreEdiciones;
	}
	
    public ArrayList<String> listarSeguidosNicknames() {
    	return new ArrayList<>(seguidos); 
    }
    
    public ArrayList<String> listarSeguidoresNicknames() {
    	return new ArrayList<>(seguidores); 
    }

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setWebSite(String webSite) {
		this.webSite = webSite;
	}

	public void setNombreEdiciones(ArrayList<String> nombreEdiciones) {
		this.nombreEdiciones = nombreEdiciones;
	}

	public void setSeguidos(ArrayList<String> seguidos) {
		this.seguidos = seguidos;
	}

	public void setSeguidores(ArrayList<String> seguidores) {
		this.seguidores = seguidores;
	}

}
