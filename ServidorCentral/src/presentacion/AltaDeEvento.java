package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.DefaultListModel;
import javax.swing.ListSelectionModel;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;

import datatypes.DTCategoria;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.awt.GridBagLayout;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.JCheckBox;


import excepciones.NombreCategoriaExistenteException;
import excepciones.NombreEventoExistenteException;
import logica.ControladorEvento;


@SuppressWarnings("serial")
public class AltaDeEvento extends JInternalFrame {
	
	private ControladorEvento ctrlevent;
	
    private JTextField tNombre;
    private JTextArea tDescripcion;
    private JSpinner sFechaAlta;
    private JTextField tSigla;
    private JList<DTCategoria> lCategorias;
    private DefaultListModel<DTCategoria> cat;
    private JCheckBox multiple;

    public AltaDeEvento(ControladorEvento ctrl) {
    	ctrlevent = ctrl;
        setTitle("Alta de Evento");
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setClosable(true);
        setMaximizable(true);
        setResizable(true);
        setIconifiable(true);
       
        setSize(550, 380);
        setLayout(new BorderLayout());
        setVisible(true);

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        JLabel nombre = new JLabel("Nombre:");
        tNombre = new JTextField(20);
        panel.add(nombre);
        panel.add(tNombre);

        JLabel descripcion = new JLabel("Descripción:");
        tDescripcion = new JTextArea(4, 20);
        tDescripcion.setLineWrap(true);
        tDescripcion.setWrapStyleWord(true);
        JScrollPane spDescripcion = new JScrollPane(tDescripcion,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        panel.add(descripcion);
        panel.add(spDescripcion);

        //(dd/mm/yyyy)
        JLabel fecha = new JLabel("Fecha de alta:");
        sFechaAlta = new JSpinner(new SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH));
        sFechaAlta.setEditor(new JSpinner.DateEditor(sFechaAlta, "dd/MM/yyyy"));
        panel.add(fecha);
        panel.add(sFechaAlta);

        JLabel sigla = new JLabel("Sigla:");
        tSigla = new JTextField(12);
        panel.add(sigla);
        panel.add(tSigla);

       
        panel.add(new JLabel("Categorías:"));
        cat = new DefaultListModel<>();
        try {
        	ctrlevent.AltaDeCategoria("prueba");
        	ctrlevent.AltaDeCategoria("prueba2");
        	ctrlevent.AltaDeCategoria("prueba3");
        }catch(NombreCategoriaExistenteException exe) {
        	
        }
        Map<String,DTCategoria> cats= ctrlevent.ObtenerCategorias();
        lCategorias = new JList<>(cat);
        for (DTCategoria categoria : cats.values()) {
        	cat.addElement(categoria);   // cat es el DefaultListModel
        }
        
        
       
       
       
        lCategorias.setVisibleRowCount(5);

        // Por defecto uno solo
        lCategorias.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane spCategorias = new JScrollPane(lCategorias);
        panel.add(spCategorias);

        panel.add(new JLabel("Selección de multiples categorias:"));
        JCheckBox multiple = new JCheckBox("Si");
        multiple.addActionListener(e -> {
            if (multiple.isSelected()) {
            	// Con ctrl se pueden seleccionar mas de 1, hay que ver si encontramos manera mas sencilla para el administrador, pero con JList se puede hacer esto al menos.
            	lCategorias.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            } else {
            	lCategorias.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            }
        });
        panel.add(multiple);
        

        
        JButton bAceptar = new JButton("Aceptar");
        bAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Alta(e);
            }
        });
        
        JButton bCancelar = new JButton("Cancelar");
        bCancelar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent ev) {
        		limpiarFormulario();
        		setVisible(false);
        	}
        });
        panel.add(bAceptar);
        panel.add(bCancelar);

        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.add(panel);
        add(panelCentral, BorderLayout.CENTER);
    }
    
    
	protected void Alta(ActionEvent e) {
		String nombre = tNombre.getText();
		String descripcion = tDescripcion.getText();
		String sigla = tSigla.getText();
		if(Cumple()) {
		
			LocalDate fechaAlta = ((Date) sFechaAlta.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		
			List<DTCategoria> seleccionados = lCategorias.getSelectedValuesList();
			
			Set<String> nombresCategorias = new HashSet<>();
	    
			for (DTCategoria categoria : seleccionados) {
				nombresCategorias.add(categoria.getNombre());
			}
	    
			try {
				ctrlevent.AltaDeEvento(nombre, descripcion, sigla, fechaAlta, nombresCategorias);
				JOptionPane.showMessageDialog(this, "El Evento se dio de alta correctamente","Alta de evento",JOptionPane.INFORMATION_MESSAGE);

			}catch(NombreEventoExistenteException ex) {
				JOptionPane.showMessageDialog(this, ex.getMessage(), "Alta de evento", JOptionPane.ERROR_MESSAGE);
			}
	    
		}
		limpiarFormulario();
	   
	}
	
	private Boolean Cumple() {
		Boolean cumple =true;
		
		String nombre = tNombre.getText();
		String descripcion = tDescripcion.getText();
		String sigla = tSigla.getText();
		if(nombre.isEmpty()|| descripcion.isEmpty()|| sigla.isEmpty()) {
			 JOptionPane.showMessageDialog(this, "No puede haber campos vacios","Alta de evento", JOptionPane.WARNING_MESSAGE);
		      cumple = false; // sale del método sin hacer nada más
		}
		
		List<DTCategoria> seleccionados = lCategorias.getSelectedValuesList();
		
	    if (seleccionados.isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Debe seleccionar al menos una categoría","Alta de evento", JOptionPane.WARNING_MESSAGE);
	        cumple =false; // sale del método sin hacer nada más
	    }
	    return cumple;
		
	}
	
	private void limpiarFormulario() {
        tNombre.setText("");
        tDescripcion.setText("");
        tSigla.setText("");
    }
	
	
}
