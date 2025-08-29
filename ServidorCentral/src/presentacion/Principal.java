    package presentacion;
	import javax.swing.JFrame;
	import javax.swing.JMenu;
	import javax.swing.JMenuBar;
	import javax.swing.JMenuItem;

import logica.ControladorEvento;
import logica.ControladorUsuario;
import logica.ControladorPatrocinioInstitucion;
import logica.Factory;

import java.awt.Color;
	import javax.swing.JDesktopPane;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class Principal {

		private AltaDeUsuario altaUsuario;
		private JDesktopPane escritorio;
		private ModificarDatosUsuario modificar;
		private AltaDeEvento altaEvento;
		private AltaDeInstitucion altaInstitucion;
		private AltaPatrocinio altaPatrocinio;
		private RegistroAEdiciónDeEvento regAEvento;
		private ConsultaPatrocinio consultaPatrocinio;

		private ControladorUsuario ICU;
		private ControladorEvento ICE;
		private ControladorPatrocinioInstitucion ICPI;
		private AltaDeTipoDeRegistro altaTipoRegistro;


		public static void main(String[] args) {//// LLAMA AL MAIN
			// TODO Auto-generated method stub
			Principal nuevaventana= new Principal();
			}
		
		public Principal() {/////ES EL MAIN
		    Factory fabrica= Factory.getInstance();		    
		    ICU= fabrica.getControladorUsuario();
		    ICE= fabrica.getControladorEventoImpl();
		    ICPI = fabrica.getControladorPatrocinioInstitucion();
			initialice();		
			altaUsuario = new AltaDeUsuario(ICU);
			modificar = new ModificarDatosUsuario(ICU);
			altaInstitucion = new AltaDeInstitucion(ICPI);
			altaPatrocinio = new AltaPatrocinio(ICPI,ICE);
			altaEvento = new AltaDeEvento();			
			regAEvento = new RegistroAEdiciónDeEvento();
			altaTipoRegistro = new AltaDeTipoDeRegistro();
			consultaPatrocinio = new ConsultaPatrocinio(ICPI,ICE);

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
			
			JMenu barOtros = new JMenu("Otros");
			menu.add(barOtros);
			JMenuItem itemAltaInstitucion = new JMenuItem("Alta de institucion");
			itemAltaInstitucion.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {	
					altaInstitucion = new AltaDeInstitucion(ICPI);
					escritorio.add(altaInstitucion);
					altaInstitucion.setVisible(true);
				}
			});
			barOtros.add(itemAltaInstitucion);
			JMenuItem itemAltaPatrocinio = new JMenuItem("Alta de Patrocinio");
				itemAltaPatrocinio.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent e) {
					altaPatrocinio = new AltaPatrocinio(ICPI,ICE);
					escritorio.add(altaPatrocinio);
					altaPatrocinio.setVisible(true);
					
				}
				});
				barEventos.add(itemAltaPatrocinio);
				JMenuItem itemConsultaPatrocinio = new JMenuItem("Consulta de Patrocinio");
				itemConsultaPatrocinio.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent e) {
					consultaPatrocinio = new ConsultaPatrocinio(ICPI,ICE);
					escritorio.add(consultaPatrocinio);
					consultaPatrocinio.setVisible(true);
					
				}
				});
				barEventos.add(itemConsultaPatrocinio);
			JMenuItem itemAltaDeUsuario = new JMenuItem("Alta de Usuario");
			itemAltaDeUsuario.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					altaUsuario = new AltaDeUsuario(ICU);
					escritorio.add(altaUsuario);
					altaUsuario.setVisible(true);
				}	
			});
			barUsuarios.add(itemAltaDeUsuario);	
			
			JMenuItem itemModificarDatosUsuario = new JMenuItem("Modificar Datos Usuario");
			itemModificarDatosUsuario.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					modificar = new ModificarDatosUsuario(ICU);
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
			
		    
		    JMenuItem itemAltaDeTipoDeRegistro = new JMenuItem("Alta de Tipo de Registro");
		    itemAltaDeTipoDeRegistro.addActionListener(new ActionListener() {
		    	public void actionPerformed(ActionEvent e) {
		    		altaTipoRegistro = new AltaDeTipoDeRegistro();
		    		escritorio.add(altaTipoRegistro);
		    		altaTipoRegistro.setVisible(true);
		    	}
		    });
		    
		    barEventos.add(itemAltaDeTipoDeRegistro);
		    });
		    
		    
		}
	}

