package datatypes;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DTOrganizador extends DTUsuario {
	private String descripcion;
	private String webSite;
	private List<String> nombreEdiciones;
	private Set<String> seguidos;    
    private Set<String> seguidores;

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

}
