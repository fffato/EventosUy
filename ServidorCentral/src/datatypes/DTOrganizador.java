package datatypes;

import java.util.List;


public class DTOrganizador extends DTUsuario{
		private String descripcion;
		private String webSite;
		private List<String> nombreEdiciones;


		public DTOrganizador(String nickname, String nombre, String mail, String password, String descripcion, String webSite,List<String> nombreEdiciones, String img) {
			super(nickname, nombre, mail, password, img);
			this.descripcion= descripcion;
			this.webSite= webSite;
			this.nombreEdiciones= nombreEdiciones;
		}
		
		public String getDescripcion() {
			return this.descripcion;
		}
		
		public String getWebSite() {
			return this.webSite;
		}
		
		public List<String> getEdiciones(){
			return nombreEdiciones;
		}
		
}
