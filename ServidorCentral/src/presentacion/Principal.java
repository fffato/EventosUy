    package presentacion;
	import javax.swing.JFrame;
	import javax.swing.JMenu;
	import javax.swing.JMenuBar;
	import javax.swing.JMenuItem;

import logica.ControladorUsuario;
import logica.Factory;
import persistencia.CargadorDatosPrueba;

import java.awt.Color;
	import javax.swing.JDesktopPane;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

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
    private RegistroAEdicionDeEvento regAEvento;
    private ControladorUsuario ICU;

    private AltaDeInstitucion altaInstitucion;
	private AltaPatrocinio altaPatrocinio;
	private ConsultaPatrocinio consultaPatrocinio;
	private AltaDeTipoDeRegistro altaTipoRegistro;
	private ConsultaDeEvento consultaevent;
	private ConsultaDeUsuario consultaDeUsuario;
	private ConsultaDeTipoDeRegistro consultaTipoRegistro;
	private ConsultaDeRegistro ConsultaRegistro;
	private ConsultaDeEdicionDeEvento consultaEdicionEvento;
	private AltaEdicionDeEvento altaEdicionDeEvento;
	private AceptarRechazarEdicion aceptarRechazar;
		
	private ControladorPatrocinioInstitucion ICPI;
	
	private ControladorEvento ICE;

	//private ControladorEvento ctrlevent;

	
	public static void main(String[]args) {
		Principal miventana = new Principal();
		CargadorDatosPrueba datosPrueba = new CargadorDatosPrueba();
		datosPrueba.cargarTareaUnoEntregaTres();
	}
		public Principal() {/////ES EL MAIN
			Factory fabrica= Factory.getInstance();		    
			ICE = Factory.getInstance().getControladorEventoImpl();
			ICU= fabrica.getControladorUsuario();
			ICPI = fabrica.getControladorPatrocinioInstitucion();    
			
			initialice();
			altaUsuario = new AltaDeUsuario(ICU);
			modificar = new ModificarDatosUsuario(ICU);
			altaInstitucion = new AltaDeInstitucion(ICPI);
			altaPatrocinio = new AltaPatrocinio(ICPI);		
			altaEvento = new AltaDeEvento(ICE);
			consultaDeUsuario = new ConsultaDeUsuario(ICU);
			regAEvento = new RegistroAEdicionDeEvento();
			consultaPatrocinio = new ConsultaPatrocinio(ICPI);
			altaTipoRegistro = new AltaDeTipoDeRegistro(ICE);
			consultaTipoRegistro = new ConsultaDeTipoDeRegistro(ICE);
			ConsultaRegistro = new ConsultaDeRegistro(ICU);
			consultaEdicionEvento = new ConsultaDeEdicionDeEvento(ICE);
			altaEdicionDeEvento = new AltaEdicionDeEvento();
			aceptarRechazar = new AceptarRechazarEdicion(ICE);
		}
		private void initialice() {
		
		    javax.swing.SwingUtilities.invokeLater(()->{
		    JFrame ventana= new JFrame("Eventos.uy");
		    
		    ventana.setSize(850,700);
		    ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			ventana.setVisible(true);
			
			escritorio = new JDesktopPane();
			escritorio.setBackground(new Color(238, 238, 238));
			ventana.getContentPane().add(escritorio);
			
			JMenuBar menu= new JMenuBar();
			ventana.setJMenuBar(menu);	
			
			JMenu barSistema= new JMenu("Sistema");
			menu.add(barSistema);
			
			JMenuItem menuSalir = new JMenuItem("Salir");
	        menuSalir.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent arg0) {
	                // Salgo de la aplicación
	                ventana.setVisible(false);
	                ventana.dispose();
	            }
	        });
	        barSistema.add(menuSalir);
			
			
			JMenu barUsuarios = new JMenu("Usuarios");
			menu.add(barUsuarios);
			
			JMenu barEventos = new JMenu("Eventos");
			menu.add(barEventos);
			
			JMenu barOtros = new JMenu("Patrocinios/Instituciones");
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
					altaPatrocinio = new AltaPatrocinio(ICPI);
					escritorio.add(altaPatrocinio);
					altaPatrocinio.setVisible(true);
					
				}
				});
				barOtros.add(itemAltaPatrocinio);
				JMenuItem itemConsultaPatrocinio = new JMenuItem("Consulta de Patrocinio");
				itemConsultaPatrocinio.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent e) {
					consultaPatrocinio = new ConsultaPatrocinio(ICPI);
					escritorio.add(consultaPatrocinio);
					consultaPatrocinio.setVisible(true);
					
				}
				});
				barOtros.add(itemConsultaPatrocinio);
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
					altaEvento = new AltaDeEvento(ICE);
					escritorio.add(altaEvento);
					altaEvento.setVisible(true);
				}
			});
			barEventos.add(itemAltaDeEvento);
			
			JMenuItem itemAltaEdicionEvento = new JMenuItem("Alta de Edición de Evento");
			itemAltaEdicionEvento.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					altaEdicionDeEvento = new AltaEdicionDeEvento();
					escritorio.add(altaEdicionDeEvento);
					altaEdicionDeEvento.setVisible(true);
				}
				
			});
			barEventos.add(itemAltaEdicionEvento);
			

			JMenuItem consultarUsuario = new JMenuItem("Consulta De Usuario");
			consultarUsuario.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					consultaDeUsuario = new ConsultaDeUsuario(ICU);
					escritorio.add(consultaDeUsuario);
					consultaDeUsuario.setVisible(true);
				}	
			});
			barUsuarios.add(consultarUsuario);
			


		    
		    JMenuItem itemAltaDeTipoDeRegistro = new JMenuItem("Alta de Tipo de Registro");
		    itemAltaDeTipoDeRegistro.addActionListener(new ActionListener() {
		    	public void actionPerformed(ActionEvent e) {
		    		altaTipoRegistro = new AltaDeTipoDeRegistro(ICE);
		    		escritorio.add(altaTipoRegistro);
		    		altaTipoRegistro.setVisible(true);
		    	}

		    });
		    
		    barEventos.add(itemAltaDeTipoDeRegistro);
		    
		    JMenuItem itemConsultaEvent = new JMenuItem("Consulta de Evento");
		    itemConsultaEvent.addActionListener(new ActionListener() {
		    	public void actionPerformed(ActionEvent e) {
		    		consultaevent = new ConsultaDeEvento(ICE);
		    		escritorio.add(consultaevent);
		    		consultaevent.setVisible(true);
		    	}
		    });
		    barEventos.add(itemConsultaEvent);
		    
		    JMenuItem itemConsultaEdicionEvent = new JMenuItem("Consulta de Edición de Evento");
		    itemConsultaEdicionEvent.addActionListener(new ActionListener() {
		    	public void actionPerformed(ActionEvent e) {
		    		consultaEdicionEvento = new ConsultaDeEdicionDeEvento(ICE);
		    		escritorio.add(consultaEdicionEvento);
		    		consultaEdicionEvento.setVisible(true);
		    	}
		    });
		    
		    barEventos.add(itemConsultaEdicionEvent);
		    
		    JMenuItem itemConsultaDeTipoDeRegistro = new JMenuItem("Consulta de Tipo de Registro");
		    itemConsultaDeTipoDeRegistro.addActionListener(new ActionListener() {
		    	public void actionPerformed(ActionEvent e) {
		    		consultaTipoRegistro = new ConsultaDeTipoDeRegistro(ICE);
		    		escritorio.add(consultaTipoRegistro);
		    		consultaTipoRegistro.setVisible(true);
		    	}
		    });
		    
		    barEventos.add(itemConsultaDeTipoDeRegistro);

		    
		    JMenuItem consultaDeRegistro = new JMenuItem("Consulta De Registro");
			consultaDeRegistro.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					ConsultaRegistro = new ConsultaDeRegistro(ICU);
					escritorio.add(ConsultaRegistro);
					ConsultaRegistro.setVisible(true);
				}	
			});
			barUsuarios.add(consultaDeRegistro);
		    
			JMenuItem itemRegAEvento = new JMenuItem("Registro a Edición de Evento");
			itemRegAEvento.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					regAEvento = new RegistroAEdicionDeEvento();
					escritorio.add(regAEvento);
					regAEvento.setVisible(true);
				}
				
			});
			barUsuarios.add(itemRegAEvento);
			
			JMenuItem itemAceptarRechazar = new JMenuItem("Aceptar/Rechazar Edicion");
		    itemAceptarRechazar.addActionListener(new ActionListener() {
		    	public void actionPerformed(ActionEvent e) {
		    		aceptarRechazar = new AceptarRechazarEdicion(ICE);
		    		escritorio.add(aceptarRechazar);
		    		aceptarRechazar.setVisible(true);
		    	}
		    });
		    
		    barEventos.add(itemAceptarRechazar);
			
			
	
		    });
		    

		    
		    
        
		} 
	}
