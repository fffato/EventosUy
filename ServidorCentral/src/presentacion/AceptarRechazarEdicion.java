package presentacion;
import datatypes.EstadoEdicion;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;

import javax.swing.JPanel;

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
	private DTEvento eventoSeleccionado;
	
	
	public AceptarRechazarEdicion(ControladorEvento ctrlE) {
			ctrlEvent=ctrlE;
			setTitle("Aceptar/RechazarEdicion");
			setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
	        setClosable(true);
	        setMaximizable(true);
	        setResizable(true);
	        setIconifiable(true);
			setSize(400, 200);
			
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
			
			for (ActionListener al : ComboEventos.getActionListeners()) {
			    ComboEventos.removeActionListener(al);
			}
			
			ComboEventos.addActionListener(new ActionListener () {
				public void actionPerformed(ActionEvent e) {
					
					Object select = ComboEventos.getSelectedItem();
					if(select instanceof DTEvento seleccionado) {
					eventoSeleccionado = seleccionado;
					CargarEdiciones( eventoSeleccionado);
					}
				}
			});
			
			gridC.gridwidth = 1;
			gridC.gridwidth = 2;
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
			gridC.gridwidth = 2;
			gridC.weightx = 2;
			gridC.gridy = 3;
			gridC.gridx=0;
			panel.add(ComboEdiciones,gridC);
			
			GridBagConstraints grid = new GridBagConstraints();
			BtnAceptar = new JButton("Aceptar");
			grid.weightx = 1.0;
			grid.gridy = 4;
			grid.gridx=0;
			panel.add(BtnAceptar,grid);
			BtnAceptar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					AceptarEdicion();
				}
			});
			
			BtnRechazar = new JButton("Rechazar");
			grid.weightx = 1.0;
			grid.gridy = 4;
			grid.gridx=1;
			panel.add(BtnRechazar,grid);
			BtnRechazar.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					RechazarEdicion();
				}
			});
			
			
		
			
			
			add(panel);
			setVisible(true);
			
			
	}
	private void CargarEdiciones( DTEvento seleccionado) {
		if(seleccionado !=null) {
			
		
	        
			ComboEdiciones.removeAllItems();
	        Map<String, DTEdicion> ediciones = ctrlEvent.getEdiciones(seleccionado.getNombre());
	        
	        ComboEdiciones.addItem( "seleccionar edición");
			for (DTEdicion ed : ediciones.values()) {
				
				
				if(ed.getEstado()== EstadoEdicion.INGRESADA) {
			    ComboEdiciones.addItem(ed); 
			    }
				
			}
		 
		}
		
	}
	
	private void AceptarEdicion() {
		Object seleccionado = ComboEdiciones.getSelectedItem();
		if (seleccionado instanceof DTEdicion edicion) {
            
            ctrlEvent.ActualizarEstadoEdicion( edicion.getNombre(), EstadoEdicion.ACEPTADA);
            if (eventoSeleccionado != null) {
                CargarEdiciones(eventoSeleccionado);
            }
            
        } 
	}
	
	private void RechazarEdicion() {
		Object seleccionado = ComboEdiciones.getSelectedItem();
		if (seleccionado instanceof DTEdicion edicion) {
            
            ctrlEvent.ActualizarEstadoEdicion( edicion.getNombre(), EstadoEdicion.RECHAZADA);
            if (eventoSeleccionado != null) {
                CargarEdiciones(eventoSeleccionado);
            }
            
        } 
	}
	
	
}
