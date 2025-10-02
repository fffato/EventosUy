package datatypes;

public class DTUsuario {
		private String nickname; 
		private String nombre; 
		private String mail;
		private String contrasena;
		public DTUsuario(String nickname, String nombre, String mail,String contrasena) { 
			this.nickname= nickname; 
			this.nombre= nombre; this.mail= mail; 
			this.contrasena=contrasena;
			} 
		public String getNickname(){
			return this.nickname; 
			} 
		public String getNombre() { 
			return this.nombre; 
			} 
		public String getMail() {
			return this.mail; 
			}
		public String getContrasena(){
			return this.contrasena;
		}
		
		public String toString() {
			return this.nickname;
		}
		
		

	}
