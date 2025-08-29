package presentacion;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import logica.ControladorEvento;
import logica.ControladorUsuario;
import logica.ControladorEvento;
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
	private RegistroAEdiciónDeEvento regAEvento;

	private ConsultaDeEvento consultaevent;
	private ControladorEvento ctrlevent;

	private ControladorUsuario ICU;
	

	public static void main(String[]args) {
		Principal miventana = new Principal();
	}

		private AltaDeTipoDeRegistro altaTipoRegistro;
		private ConsultaDeTipoDeRegistro consultaTipoRegistro;


		public Principal() {/////ES EL MAIN

			Factory fabrica= Factory.getInstance();		    
			ctrlevent = Factory.getInstance().getControladorEventoImpl();
		    ICU= fabrica.getControladorUsuario();

			initialice();
			altaUsuario = new AltaDeUsuario(ICU);
			modificar = new ModificarDatosUsuario(ICU);

			altaEvento = new AltaDeEvento(ctrlevent);
			regAEvento = new RegistroAEdiciónDeEvento();

			consultaevent = new ConsultaDeEvento(ctrlevent);


			altaTipoRegistro = new AltaDeTipoDeRegistro(ctrlevent);
			consultaTipoRegistro = new ConsultaDeTipoDeRegistro(ctrlevent);

		}
		private void initialice() {
		
		    javax.swing.SwingUtilities.invokeLater(()->{
		    JFrame ventana= new JFrame("Eventos.uy");
		    
		    ventana.setSize(600,500);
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
					altaEvento = new AltaDeEvento(ctrlevent);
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
			

			
			JMenuItem itemConsultaEvent = new JMenuItem("Consulta de evento");
			itemConsultaEvent.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					consultaevent = new ConsultaDeEvento(ctrlevent);
					escritorio.add(consultaevent);
					consultaevent.setVisible(true);
				}
			});
			barEventos.add(itemConsultaEvent);
			

		    
		    JMenuItem itemAltaDeTipoDeRegistro = new JMenuItem("Alta de Tipo de Registro");
		    itemAltaDeTipoDeRegistro.addActionListener(new ActionListener() {
		    	public void actionPerformed(ActionEvent e) {
		    		altaTipoRegistro = new AltaDeTipoDeRegistro(ctrlevent);
		    		escritorio.add(altaTipoRegistro);
		    		altaTipoRegistro.setVisible(true);
		    	}

		    });
		    
		    barEventos.add(itemAltaDeTipoDeRegistro);
		    
		    JMenuItem itemConsultaDeTipoDeRegistro = new JMenuItem("Consulta de Tipo de Registro");
		    itemConsultaDeTipoDeRegistro.addActionListener(new ActionListener() {
		    	public void actionPerformed(ActionEvent e) {
		    		consultaTipoRegistro = new ConsultaDeTipoDeRegistro(ctrlevent);
		    		escritorio.add(consultaTipoRegistro);
		    		consultaTipoRegistro.setVisible(true);
		    	}
		    });
		    
		    barEventos.add(itemConsultaDeTipoDeRegistro);
		    });
		    
		    
		    
		}
	}


