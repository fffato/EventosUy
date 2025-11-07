package datatypes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTAsistente extends DTUsuario {
	private String apellido;
	
	@XmlJavaTypeAdapter(LocalDateAdapter.class)
	private LocalDate fechaNac;
	
	private int idInstitucion;
	private ArrayList<Integer> idRegistros;
	private ArrayList<String> seguidos;    
    private ArrayList<String> seguidores;

    public DTAsistente() {}

	public DTAsistente(String nickname, String nombre, String mail, String password, String apellido,
			LocalDate fechaNac, int idInstitucion, ArrayList<Integer> idRegistros, String img, ArrayList<String> seguidos, ArrayList<String> seguidores) {
		super(nickname, nombre, mail, password, img);
		this.apellido = apellido;
		this.fechaNac = fechaNac;
		this.idInstitucion = idInstitucion;
		this.idRegistros = idRegistros;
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

	public void setIdRegistros(ArrayList<Integer> idRegistros) {
		this.idRegistros = idRegistros;
	}

	public void setSeguidos(ArrayList<String> seguidos) {
		this.seguidos = seguidos;
	}

	public void setSeguidores(ArrayList<String> seguidores) {
		this.seguidores = seguidores;
	}

}
