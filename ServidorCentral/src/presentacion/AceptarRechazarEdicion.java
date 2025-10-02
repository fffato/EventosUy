package presentacion;
import datatypes.EstadoEdicion;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JSpinner;


import datatypes.DTCategoria;
import datatypes.DTEdicion;
import datatypes.DTEvento;
import logica.ControladorEvento;

@SuppressWarnings("serial")
public class AceptarRechazarEdicion extends JInternalFrame { 
	private ControladorEvento ctrlEvent;
	private JLabel lblEventos;
	private JLabel lblEdiciones;
	private JComboBox<Object> ComboEventos;
	private JComboBox <Object>ComboEdiciones;
	private JButton BtnRechazar;
	private JButton BtnAceptar;
	
	
	public AceptarRechazarEdicion(ControladorEvento ctrlE) {
			ctrlEvent=ctrlE;
			setTitle("Aceptar/RechazarEdicion");
			setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
	        setClosable(true);
	        setMaximizable(true);
	        setResizable(true);
	        setIconifiable(true);
			setSize(400, 300);
			
			JPanel panel = new JPanel(new GridBagLayout());
			GridBagConstraints gridC = new GridBagConstraints();
			gridC.fill = GridBagConstraints.HORIZONTAL;
			gridC.anchor = GridBagConstraints.NORTH;
			gridC.insets = new Insets(5, 5, 5, 5);
			
			lblEventos = new JLabel("Selecionar evento: ");
			gridC.weightx = 0;
			gridC.gridx = 0;
			gridC.gridy = 0;
			panel.add(lblEventos,gridC);
			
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
					CargarEdiciones(e, seleccionado);
					}
				}
			});
			
			gridC.gridwidth = 1;
			
			gridC.fill = GridBagConstraints.HORIZONTAL;
			gridC.gridx = 0;
			gridC.gridy = 1;
			gridC.weightx = 1.0;
			panel.add(ComboEventos,gridC);
			
			lblEdiciones = new JLabel("Selecionar edición: ");
			gridC.weightx = 0;
			gridC.gridx = 0;
			gridC.gridy = 2;
			panel.add(lblEdiciones,gridC);
			
			
			ComboEdiciones = new JComboBox<Object>();
			gridC.fill = GridBagConstraints.HORIZONTAL;
			
			gridC.weightx = 2;
			gridC.gridy = 3;
			gridC.gridx=0;
			panel.add(ComboEdiciones,gridC);
			
			
			BtnAceptar = new JButton("Aceptar");
			gridC.weightx = 1.0;
			gridC.gridy = 4;
			gridC.gridx=0;
			panel.add(BtnAceptar,gridC);
			BtnAceptar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					
				}
			});
			
			BtnRechazar = new JButton("Rechazar");
			gridC.weightx = 1.0;
			gridC.gridy = 4;
			gridC.gridx=1;
			panel.add(BtnRechazar,gridC);
			BtnAceptar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					
				}
			});
			
			
			
			
			
		
			
			
			
			add(panel);
			setVisible(true);
			
			
	}
	private void CargarEdiciones(ActionEvent e, DTEvento seleccionado) {
		if(seleccionado !=null) {
			
			
			for (ActionListener al : ComboEdiciones.getActionListeners()) {
	            ComboEdiciones.removeActionListener(al);
	        }
	        ComboEdiciones.removeAllItems();
	        
	        Map<String, DTEdicion> ediciones = ctrlEvent.getEdiciones(seleccionado.getNombre());
			ComboEdiciones.removeAllItems();
	        ComboEdiciones.addItem( "seleccionar edición");
			for (DTEdicion ed : ediciones.values()) {
				
				if(ediciones.getEstado()==INGRESADA) {
			    ComboEventos.addItem(ed); 
			    }
				
			}
			
			 ComboEdiciones.addActionListener(new ActionListener() {
		        	public void actionPerformed(ActionEvent e) {
		        		
		        		
		        		String Eseleccionada = (String) ComboEdiciones.getSelectedItem();   
		        		
		        		if(Eseleccionada != null && !Eseleccionada.isEmpty() && !Eseleccionada.equals("seleccionar edicion")) {
		        			JDesktopPane desktop = getDesktopPane();
		        			
		        			
		        			
		        			
		        		}
		        	}
		        });
	        
	       
	        
	        
		}
		
	}
	
	
}
