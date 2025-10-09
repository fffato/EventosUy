package datatypes;

import java.time.LocalDate;
import java.util.List;


public class DTAsistente extends DTUsuario{
		private String apellido;
		private LocalDate fechaNac;
		private int idInstitucion;
		private List<Integer> idRegistros;
		
		public DTAsistente(String nickname, String nombre, String mail, String password, String apellido, LocalDate fechaNac, int idInstitucion, List<Integer> idRegistros, String img) {
			super(nickname, nombre, mail, password, img);
			this.apellido= apellido;
			this.fechaNac= fechaNac;
			this.idInstitucion= idInstitucion;
			this.idRegistros= idRegistros;//o es mejor hacerlo con un setter nomas, x si no trae ninguno???
			//this.idRegistros= new ArrayList<>();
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
		
		public List<Integer> getRegistros(){
			return idRegistros;
			}
}
