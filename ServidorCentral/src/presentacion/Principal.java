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

		private AltaDeUsuario altaUsuario;
		private JDesktopPane escritorio;
		private ModificarDatosUsuario modificar;
		private AltaDeEvento altaEvento;
		private AltaPatrocinio altaPatrocinio;
		private RegistroAEdiciónDeEvento regAEvento;

		public static void main(String[] args) {//// LLAMA AL MAIN
			// TODO Auto-generated method stub
			Principal nuevaventana= new Principal();
			}
		
		public Principal() {/////ES EL MAIN
		    //ICU= Fabrica.getIControladorUsuario();
			initialice();
			altaUsuario = new AltaDeUsuario();
			modificar = new ModificarDatosUsuario();
			altaPatrocinio = new AltaPatrocinio();
			altaEvento = new AltaDeEvento();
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
			
			JMenu barSistema= new JMenu("Sistema");
			menu.add(barSistema);
			
			JMenu barUsuarios = new JMenu("Usuarios");
			menu.add(barUsuarios);
			
			JMenu barEventos = new JMenu("Eventos");
			menu.add(barEventos);
			JMenuItem itemAltaPatrocinio = new JMenuItem("Alta de Patrocinio");
				itemAltaPatrocinio.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent e) {
					altaPatrocinio = new AltaPatrocinio();
					escritorio.add(altaPatrocinio);
					altaPatrocinio.setVisible(true);
					
				}
				});
				barEventos.add(itemAltaPatrocinio);
			JMenuItem itemAltaDeUsuario = new JMenuItem("Alta de Usuario");
			itemAltaDeUsuario.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					altaUsuario = new AltaDeUsuario();
					escritorio.add(altaUsuario);
					altaUsuario.setVisible(true);
				}	
			});
			barUsuarios.add(itemAltaDeUsuario);
			
			JMenuItem itemModificarDatosUsuario = new JMenuItem("Modificar Datos Usuario");
			itemModificarDatosUsuario.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					modificar = new ModificarDatosUsuario();
					escritorio.add(modificar);
					modificar.setVisible(true);
				}
			});
			barUsuarios.add(itemModificarDatosUsuario);
			
			JMenuItem itemAltaDeEvento = new JMenuItem("Alta de Evento");
			itemAltaDeEvento.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					altaEvento = new AltaDeEvento();
					escritorio.add(altaEvento);
					altaEvento.setVisible(true);
				}
			});
			barEventos.add(itemAltaDeEvento);
			
			
			
			JMenuItem itemRegAEvento = new JMenuItem("Registro a edición de evento");
			itemRegAEvento.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					regAEvento = new RegistroAEdiciónDeEvento();
					escritorio.add(regAEvento);
					regAEvento.setVisible(true);
				}
				
			});
			barUsuarios.add(itemRegAEvento);
			
			
		    });
		    
		}
	}

