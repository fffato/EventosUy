package datatypes;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAccessType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTAsistente extends DTUsuario {
	private String apellido;
	private LocalDate fechaNac;
	private int idInstitucion;
	private List<Integer> idRegistros;
	private Set<String> seguidos;    
    private Set<String> seguidores;

    public DTAsistente() {}

	public DTAsistente(String nickname, String nombre, String mail, String password, String apellido,
			LocalDate fechaNac, int idInstitucion, List<Integer> idRegistros, String img, Set<String> seguidos, Set<String> seguidores) {
		super(nickname, nombre, mail, password, img);
		this.apellido = apellido;
		this.fechaNac = fechaNac;
		this.idInstitucion = idInstitucion;
		this.idRegistros = idRegistros;  // o es mejor hacerlo con un setter nomas, x si no trae ninguno???
		// this.idRegistros= new ArrayList<>();
		this.seguidos = seguidos;
        this.seguidores = seguidores;
	}

	public LocalDate getFechaNac() {
		return fechaNac;
	}

	public String getApellido() {
		return this.apellido;
	}

	public Integer getIdInstitucion() {
		return this.idInstitucion;
	}

	public List<Integer> getRegistros() {
		return idRegistros;
	}
	
    public List<String> listarSeguidosNicknames() {
    	return List.copyOf(seguidos); 
    }
    
    public List<String> listarSeguidoresNicknames() {
    	return List.copyOf(seguidores); 
    }

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public void setFechaNac(LocalDate fechaNac) {
		this.fechaNac = fechaNac;
	}

	public void setIdInstitucion(int idInstitucion) {
		this.idInstitucion = idInstitucion;
	}

	public void setIdRegistros(List<Integer> idRegistros) {
		this.idRegistros = idRegistros;
	}

	public void setSeguidos(Set<String> seguidos) {
		this.seguidos = seguidos;
	}

	public void setSeguidores(Set<String> seguidores) {
		this.seguidores = seguidores;
	}

}
