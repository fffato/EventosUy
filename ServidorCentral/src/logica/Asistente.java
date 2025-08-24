package logica;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Asistente extends Usuario{
	private String apellido;
	private LocalDate fechaNac;
	private int idInstitucion;
	//private List<Integer> idRegistros;
	
	public Asistente(String nickname, String nombre, String mail, String apellido, LocalDate fechaNac, int idInstitucion) {
		super(nickname,nombre,mail);
		this.apellido= apellido;
		this.fechaNac= fechaNac;
		this.idInstitucion= idInstitucion; //o es mejor hacerlo con un setter nomas, x si no trae ninguno???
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
	
	public List<Registro> getRegistros(ManejadorRegistro manejador){
		//return idRegistros;
		return manejador.getRegistrosDeAsistente(this.getNickname());
	}
	
	public void setRegistros(ManejadorRegistro manejador,Integer idRegistro) {
		//idRegistros.add(idRegistro);
		manejador.agregarRegistroAsistente(idRegistro);
	}
	
}
