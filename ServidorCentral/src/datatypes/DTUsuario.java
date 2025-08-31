package datatypes;

public class DTUsuario {
		private String nickname; 
		private String nombre; 
		private String mail; 
		public DTUsuario(String nickname, String nombre, String mail) { 
			this.nickname= nickname; 
			this.nombre= nombre; this.mail= mail; 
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
		
		public String toString() {
			return this.nickname;
		}
		
		

	}
