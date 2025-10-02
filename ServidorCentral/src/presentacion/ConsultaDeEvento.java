package presentacion;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;


import datatypes.DTEdicionExtendido;
import datatypes.DTEvento;
import datatypes.DTPatrocinio;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import logica.ControladorEvento;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;

@SuppressWarnings("serial")
public class ConsultaDeEvento extends JInternalFrame {
	private ControladorEvento ctrlEvent;
	private JTextField txfnombre;
	private JTextField txfSigla;
	private JTextArea txAdescripcion;
	private JTextField txffechaAlta;
	private JComboBox<Object> ComboEventos;
	private JComboBox <String>ComboEdiciones;
	private JLabel lblseleccionE;
	private JLabel lblnombre;
	private JLabel lblfecha;
	private JLabel lbldescripcion;
	private JLabel lblsigla;
	private JLabel lblEdiciones;
	private JLabel lblinfoevento;
	private JLabel lblcategorias;
	private JScrollPane scrollcategorias;
	private JTextArea areacategorias;
	private JTextArea areaEdicion;
	private JButton BotonCancelar;
	
	public ConsultaDeEvento(ControladorEvento ctrlE) {
		ctrlEvent = ctrlE;
		setTitle("Consulta de evento");
		setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setClosable(true);
        setMaximizable(true);
        setResizable(true);
        setIconifiable(true);
		setSize(500, 500);
		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gridC = new GridBagConstraints();
		gridC.fill = GridBagConstraints.HORIZONTAL;
		gridC.anchor = GridBagConstraints.NORTH;
		gridC.insets = new Insets(5, 5, 5, 5);
		
		lblseleccionE = new JLabel("Selecionar evento: ");
		
		gridC.weightx = 0;
		gridC.gridx = 0;
		gridC.gridy = 0;
		panel.add(lblseleccionE,gridC);
		
		ComboEventos = new JComboBox<Object>();
		Map<String, DTEvento> eventos = ctrlEvent.ObtenerEventos(); 
		ComboEventos.removeAllItems();
        ComboEventos.addItem( "seleccionar evento");
		for (DTEvento evt : eventos.values()) {
		    ComboEventos.addItem(evt); 
		}
		
		ComboEventos.addActionListener(new ActionListener () {
			public void actionPerformed(ActionEvent e) {
				
				Object select = ComboEventos.getSelectedItem();
				if(select instanceof DTEvento seleccionado) {
				InicializarInfo(e, seleccionado);
				}
			}
		});
		
		gridC.gridwidth = 1;
		
		gridC.fill = GridBagConstraints.HORIZONTAL;
		gridC.gridx = 1;
		gridC.gridy = 0;
		gridC.weightx = 1.0;
		panel.add(ComboEventos,gridC);
		
		GridBagConstraints gridb = new GridBagConstraints();
		gridb.insets = new Insets(5,5,5,5);
		gridb.gridy = 1;
		gridb.gridwidth = 2;
		gridb.weightx = 1.0;
		gridb.anchor = GridBagConstraints.CENTER;
		gridb.fill = GridBagConstraints.NONE;
		lblinfoevento = new JLabel("Informacion del evento:");
		
        gridC.weightx = 1.0;
		panel.add(lblinfoevento,gridb);
		
		lblnombre = new JLabel("Nombre: ");
		gridC.weightx = 0;
		gridC.gridy=2;
		gridC.gridx=0;
		panel.add(lblnombre,gridC);
		
		txfnombre = new JTextField();
		txfnombre.setEditable(false);
		gridC.fill = GridBagConstraints.HORIZONTAL;
		gridC.weightx = 1.0;
		gridC.gridx = 1;
		gridC.gridy = 2;
		panel.add(txfnombre,gridC);
		
		lblsigla = new JLabel("Sigla: ");
		gridC.weightx = 0;
		gridC.gridy=3;
		gridC.gridx=0;
		panel.add(lblsigla,gridC);
		
		txfSigla = new JTextField();
		txfSigla.setEditable(false);
		gridC.fill = GridBagConstraints.HORIZONTAL;
		gridC.weightx = 1.0;
		gridC.gridx = 1;
		gridC.gridy = 3;
		panel.add(txfSigla,gridC);
		
		lblfecha = new JLabel("Fecha de alta: ");
		gridC.weightx = 0;
		gridC.gridy=4;
		gridC.gridx=0;
		panel.add(lblfecha,gridC);
		
		txffechaAlta = new JTextField();
		txffechaAlta.setEditable(false);
		gridC.fill = GridBagConstraints.HORIZONTAL;
		gridC.weightx = 1.0;
		gridC.gridx = 1;
		gridC.gridy = 4;
		panel.add(txffechaAlta,gridC);
		
		lbldescripcion = new JLabel("Descripcion: ");
		gridC.weighty = 1;
		gridC.weightx = 0;
		gridC.gridy=5;
		gridC.gridx=0;
		panel.add(lbldescripcion,gridC);
		
		txAdescripcion = new JTextArea(4,10);
		txAdescripcion.setEditable(false);
		gridC.fill = GridBagConstraints.HORIZONTAL;
		
		txAdescripcion.setLineWrap(true);       // que el texto haga wrap
		txAdescripcion.setWrapStyleWord(true);
		txAdescripcion.setEditable(false);

		
		JScrollPane scrolldesc = new JScrollPane(txAdescripcion);

		// 3. GridBagConstraints para que ocupe espacio
		GridBagConstraints gridd = new GridBagConstraints();
		gridd.insets = new Insets(5,5,5,5);
		gridd.gridy = 5;
		gridd.gridx = 1;
		gridd.gridwidth = 2;
		gridd.weightx = 1.0;
		gridd.weighty = 0.75;
		gridd.fill = GridBagConstraints.BOTH; // ocupa todo el espacio disponible

		
		panel.add(txAdescripcion, gridd);
	
		
		
		lblcategorias = new JLabel("Categorias: ");
		gridC.weightx = 0;
		gridC.gridy=6;
		gridC.gridx=0;
		panel.add(lblcategorias,gridC);
		
		areacategorias = new JTextArea();
		areacategorias.setEditable(false);
		
		scrollcategorias = new JScrollPane(areacategorias);
		gridC.weighty = 0.5;
		gridC.weightx = 1.0;
		gridC.fill = GridBagConstraints.HORIZONTAL;
		gridC.gridy=6;
		gridC.gridx=1;
		panel.add(scrollcategorias,gridC);
		
		lblEdiciones = new JLabel("Ediciones: ");
		
		gridC.gridy = 7;
		gridC.gridx = 0;
		gridC.weightx = 0;
		panel.add(lblEdiciones,gridC);
		
		ComboEdiciones = new JComboBox<String>();
		gridC.fill = GridBagConstraints.HORIZONTAL;
		
		gridC.weightx = 1.0;
		gridC.gridy = 7;
		gridC.gridx=1;
		panel.add(ComboEdiciones,gridC);
		
		/*areaEdicion = new JTextArea(4, 20); 
		areaEdicion.setLineWrap(true);      
		areaEdicion.setWrapStyleWord(true);
		areaEdicion.setEditable(false);

		
		JScrollPane scrollEdicion = new JScrollPane(areaEdicion);

		
		GridBagConstraints grida = new GridBagConstraints();
		grida.insets = new Insets(5,5,5,5);
		grida.gridy = 8;
		grida.gridx = 0;
		grida.gridwidth = 2;
		grida.weightx = 1.0;
		grida.weighty = 0.75;
		grida.fill = GridBagConstraints.BOTH; // ocupa todo el espacio disponible

		
		panel.add(scrollEdicion, grida);*/
		
		GridBagConstraints gridboton = new GridBagConstraints();
		gridboton.insets = new Insets(5,5,5,5);
		gridboton.gridy = 9;
		gridboton.gridwidth = 2;
		gridboton.weightx = 1.0;
		gridboton.anchor = GridBagConstraints.CENTER;
		gridboton.fill = GridBagConstraints.NONE;
		BotonCancelar = new JButton("Cerrar");
		
       
		panel.add(BotonCancelar,gridboton);
		
		
		
		BotonCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		
	
		add(panel);
		setVisible(true);
		
	}
	private void InicializarInfo(ActionEvent e, DTEvento seleccionado) {
		if(seleccionado !=null) {
			txfnombre.setText("");
	        txAdescripcion.setText("");
	        txfSigla.setText("");
	        txffechaAlta.setText("");
	        areacategorias.setText("");
	      //  areaEdicion.setText("");
			
			txfnombre.setText(seleccionado.getNombre());
			txAdescripcion.setText(seleccionado.getDescripcion());
			txfSigla.setText(seleccionado.getSigla());
			txffechaAlta.setText(seleccionado.getFechaAlta().toString());
			
			
			String categoriasTexto = String.join(" , ", seleccionado.getCategorias());
	        areacategorias.setText(categoriasTexto); 		
	        
	        for (ActionListener al : ComboEdiciones.getActionListeners()) {
	            ComboEdiciones.removeActionListener(al);
	        }
	        ComboEdiciones.removeAllItems();
	        
	        ComboEdiciones.addItem( "seleccionar edicion");
	        for (String edi : seleccionado.getEdiciones()) {
	            ComboEdiciones.addItem(edi);
	         }
	        
	        ComboEdiciones.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		
	        		
	        		String Eseleccionada = (String) ComboEdiciones.getSelectedItem();   
	        		
	        		if(Eseleccionada != null && !Eseleccionada.isEmpty() && !Eseleccionada.equals("seleccionar edicion")) {
	        			JDesktopPane desktop = getDesktopPane();
	        			
	        			ConsultaDeEdicionDeEvento nuevo = new ConsultaDeEdicionDeEvento(ctrlEvent);
	        			desktop.add(nuevo);
	        			nuevo.setVisible(true);
	        	        nuevo.toFront();
	        			//DTEdicionExtendido dte = ctrlEvent.ObtenerDTExtendidoEdicion(Eseleccionada);
	        			//MostrarInfo(dte);
	        			
	        		}else {areaEdicion.setText("");}
	        	}
	        });
			
		}
		
	}
	/*private void MostrarInfo(DTEdicionExtendido dt) {
		StringBuilder sb = new StringBuilder();
		if(dt == null) {
			sb.append(" Informacionde la edicion: ").append("\n");
			sb.append(" No hay informacion de la edicion seleccionada");
		}else {
			sb.append(" Informacion de la edicion: ").append("\n");
		    sb.append(" Nombre: ").append(dt.getNombre()).append("\n");
		    sb.append(" Sigla: ").append(dt.getSigla()).append("\n");
		    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		    sb.append(" Inicio: ").append(dt.getInicio().format(formatter)).append("\n");
		    sb.append(" Fin: ").append(dt.getFin().format(formatter)).append("\n");
		    sb.append(" Ciudad: ").append(dt.getCiudad()).append("\n");
		    sb.append(" País: ").append(dt.getPais()).append("\n");
		    sb.append(" Organizador: ").append(dt.getOrganizador()).append("\n");
		    
		    sb.append(" Asistentes registrados: ").append("\n");
		    if (dt.getRegistros() != null && !dt.getRegistros().isEmpty()) {
		        for (DTRegistro reg : dt.getRegistros()) {
		            sb.append(" - ").append(reg.getNicknameAsistente()).append("\n");
		        }
		    } else {
		        sb.append(" (Sin registros)\n");
		    }
		    sb.append("\n");
		    sb.append(" Tipos de registro de la edicion: ").append("\n");
		    if (dt.getTiposRegistro() != null && !dt.getTiposRegistro().isEmpty()) {
		        for (DTTipoRegistro tipo : dt.getTiposRegistro()) {
		        	sb.append("\n");
		            sb.append(" Nombre: ").append(tipo.getNombre()).append("\n");
		            sb.append(" Costo:").append(tipo.getCosto()).append("\n");
		            sb.append(" Cupos: ").append(tipo.getCupo()).append("\n");
		            
		        }
		    } else {
		        sb.append(" (Sin tipos de registro)\n");
		    }
		    sb.append("\n");
		    sb.append(" Patrocinios de la edicion: ").append("\n");
		    if (dt.getPatrocinios() != null && !dt.getPatrocinios().isEmpty()) {
		        for (DTPatrocinio tipo : dt.getPatrocinios()) {
		        	sb.append("\n");
		            sb.append("Institucion: ").append(tipo.getNombreInstitucion()).append("\n");
		            sb.append("Cant entradas patrocinadas : ").append(tipo.getMaxEntradasPatrocinadas()).append("\n");
		            sb.append("Aporte del patrocinio: ").append(tipo.getAporte()).append("\n");
		            sb.append("Nivel: ").append(tipo.getNivel()).append("\n");
		            
		        } 
		    } else {
		        sb.append(" La edicion no tiene patrocinadores");
		    }
		    
		    
		}
		areaEdicion.setText(sb.toString());
		
		
	}*/
	
}
