    package presentacion;
	import javax.swing.JFrame;
	import javax.swing.JMenu;
	import javax.swing.JMenuBar;
	import javax.swing.JMenuItem;
	import java.awt.Color;
	import javax.swing.JDesktopPane;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class Principal {

		private AltadeUsuario alta;
		private JDesktopPane escritorio;
		private ModificarDatosUsuario modificar;
		private RegistroAEdiciónDeEvento regAEvento;
		public static void main(String[] args) {//// LLAMA AL MAIN
			// TODO Auto-generated method stub
			Principal nuevaventana= new Principal();
			}
		
		public Principal() {/////ES EL MAIN
		    //ICU= Fabrica.getIControladorUsuario();
			initialice();
			alta= new AltadeUsuario();
			modificar = new ModificarDatosUsuario();
			regAEvento = new RegistroAEdiciónDeEvento();
		}
			
		private void initialice() {
		
		    javax.swing.SwingUtilities.invokeLater(()->{
		    JFrame ventana= new JFrame("Eventos.uy");
		    
		    ventana.setSize(600,400);
		    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			ventana.setVisible(true);
			
			escritorio = new JDesktopPane();
			escritorio.setBackground(new Color(238, 238, 238));
			ventana.getContentPane().add(escritorio);
			
			JMenuBar menu= new JMenuBar();
			ventana.setJMenuBar(menu);
			
			JMenu enBar2= new JMenu("Sistema");
			menu.add(enBar2);
			
			JMenu enBar= new JMenu("Usuarios");
			menu.add(enBar);
			
			JMenuItem itemusuarios = new JMenuItem("Alta Usuario");
			itemusuarios.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					alta= new AltadeUsuario();
					escritorio.add(alta);
					alta.setVisible(true);
				}	
			});
			enBar.add(itemusuarios);
			
			
			JMenuItem itemusuarios2 = new JMenuItem("Ver informacion");
			//itemusuarios2.addActionListener(new ActionListener() {
				//public void actionPerformed(ActionEvent e) {
					//List<String> listaUsuarios = ICU.listarnicknames();
					//ConsultaUsuario consulta = new ConsultaUsuario(ICU, listaUsuarios);
					
				//}
			//}
			enBar.add(itemusuarios2);
			
			JMenuItem itemusuarios3= new JMenuItem("Listar Usuarios");
			enBar.add(itemusuarios3);
			
			JMenuItem itemusuarios4 = new JMenuItem("Modificar Datos Usuario");
			itemusuarios4.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					modificar = new ModificarDatosUsuario();
					escritorio.add(modificar);
					modificar.setVisible(true);
				}
			});
			enBar.add(itemusuarios4);
			
			
			
			JMenuItem itemRegAEvento = new JMenuItem("Registro a edición de evento");
			itemRegAEvento.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					regAEvento = new RegistroAEdiciónDeEvento();
					escritorio.add(regAEvento);
					regAEvento.setVisible(true);
				}
				
			});
			
			enBar.add(itemRegAEvento);
			
			
			
			
			
			
			
		    });
		    
		}
	}

