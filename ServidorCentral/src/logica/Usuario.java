package logica;
import datatypes.DTUsuario;

public abstract class Usuario {
		protected String nickname;
		protected String nombre;
		protected String mail;
		protected String contrasena;

		public Usuario(String nickname, String nombre, String mail,String contrasena) {
			this.nickname= nickname;
			this.nombre= nombre;
			this.mail= mail;
			this.contrasena=contrasena;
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
		public String getContrasena() {
			return this.contrasena;
		}
		public void setContrasena(String contrasena) {
			this.contrasena=contrasena;
		}
		public String getMail() {
			return this.mail;
		}
		
		public void setMail(String mail) {
			this.mail=mail;
		}

		
		public DTUsuario getDT() {
			return new DTUsuario(nickname, nombre, mail,contrasena);
		}
	}


