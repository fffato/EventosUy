package logica;
import java.time.LocalDate;
import java.util.List;

import datatypes.DTAsistente;
import datatypes.DTRegistro;

import java.util.stream.Collectors;

import java.util.ArrayList;

public class Asistente extends Usuario{
	private String apellido;
	private LocalDate fechaNac;
	private int idInstitucion;
	private String password;
	//private List<Integer> idRegistros;
	
	public Asistente(String nickname, String nombre, String mail, String password, String apellido, LocalDate fechaNac, int idInstitucion, String img) {
		super(nickname,nombre,mail, password, img);
		this.apellido= apellido;
		this.fechaNac= fechaNac;
		this.idInstitucion= idInstitucion; 
		//this.idRegistros= new ArrayList<>();
	}
	
	public LocalDate getFechaNac() {
		return fechaNac;
	}
	
	public void setFechaNac(LocalDate fechaNac) {
		this.fechaNac=fechaNac;
	}
	
	public String getApellido() {
		return this.apellido;
	}
	
	public void setApellido( String apellido ) {
		this.apellido= apellido;
	}
	
	public Integer getIdInstitucion() {
		return this.idInstitucion;
	}
	
	public void setIdInstitucion (Integer idInstitucion) {
		this.idInstitucion= idInstitucion;
	}

	public List<DTRegistro> getRegistros(){
		return ManejadorRegistro.getInstance().getRegistrosDeAsistente(this.getNickname());
	}
	
	public List<Integer> getIdsRegistros() {
	    List<DTRegistro> registros  = ManejadorRegistro.getInstance().getRegistrosDeAsistente(this.getNickname());
 
        return registros.stream().map(DTRegistro::getId).collect(Collectors.toList());
	}
	
	public DTAsistente getDT() {
		return new DTAsistente(this.nickname, this.nombre, this.mail, this.password, this.apellido, this.fechaNac, this.idInstitucion, this.getIdsRegistros(), img);
    }
	
}

