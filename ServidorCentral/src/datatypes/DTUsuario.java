package datatypes;

public class DTUsuario {
		private String nickname; 
		private String nombre; 
		private String mail; 
		private String password;
		private String img;
		
		public String getImg() {
			return img;
		}
		
		public DTUsuario(String nickname, String nombre, String mail, String password, String img) { 
			this.nickname= nickname; 
			this.nombre= nombre; 
			this.mail= mail; 
			this.password= password;
			this.img = img;
			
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
		
		public String getPassword() {
			return password;
		}
		
		

	}
