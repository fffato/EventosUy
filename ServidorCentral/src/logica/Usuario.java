package logica;
import datatypes.DTUsuario;

public abstract class Usuario {
		protected String nickname;
		protected String nombre;
		protected String mail;
		protected String password;

		public Usuario(String nickname, String nombre, String mail, String password) {
			this.nickname= nickname;
			this.nombre= nombre;
			this.mail= mail;
			this.password=password;
		}
		
		public String getNickname(){
			return this.nickname;
		}
		
		public void setNickname(String nickname) {
			this.nickname=nickname;
		} 
		
		public String getNombre() {
			return this.nombre;
		}
		
		public void setNombre(String nombre) {
			this.nombre=nombre;
		}
		
		
		public String getMail() {
			return this.mail;
		}
		
		public void setMail(String mail) {
			this.mail=mail;
		}
		public void setPassword( String password) {
			this.password= password;
		}
		
		public String getPassword() {
			return password;
		}
		
		public DTUsuario getDT() {
			return new DTUsuario(nickname, nombre, mail, password);
		}
	}


