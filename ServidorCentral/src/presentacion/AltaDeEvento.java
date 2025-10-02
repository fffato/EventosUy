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
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import java.awt.Insets;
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

        setSize(550, 400);
        setLayout(new BorderLayout());
        setVisible(true);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 10, 5, 10);
        c.fill = GridBagConstraints.BOTH;

        
        JLabel nombre = new JLabel("Nombre:");
        tNombre = new JTextField(20);
        c.anchor = GridBagConstraints.EAST;
        
        c.gridx = 0; c.gridy = 0;
        c.weightx = 0; c.weighty = 0;
        panel.add(nombre, c);
        
        c.gridx = 1; c.gridy = 0;
        c.weightx = 1;c.weighty = 0.10;
        c.anchor = GridBagConstraints.WEST; 
        panel.add(tNombre, c);

       
        JLabel descripcion = new JLabel("Descripción:");
        tDescripcion = new JTextArea(5, 40);
        tDescripcion.setLineWrap(true);
        tDescripcion.setWrapStyleWord(true);
        JScrollPane spDescripcion = new JScrollPane(tDescripcion,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        c.gridx = 0; c.gridy = 1;
        c.weightx = 0; c.weighty = 0.5;
        c.anchor = GridBagConstraints.EAST;
        panel.add(descripcion, c);

        c.gridx = 1; c.gridy = 1;
        c.weightx = 1; c.weighty = 0.30; // que se expanda verticalmente
        c.anchor = GridBagConstraints.WEST; 
        panel.add(spDescripcion, c);

        
        JLabel fecha = new JLabel("Fecha de alta:");
        sFechaAlta = new JSpinner(new SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH));
        sFechaAlta.setEditor(new JSpinner.DateEditor(sFechaAlta, "dd/MM/yyyy"));

        c.gridx = 0; c.gridy = 2;
        c.weightx = 0; c.weighty = 0;
        c.anchor = GridBagConstraints.EAST;
        panel.add(fecha, c);

        c.gridx = 1; c.gridy = 2;
        c.weightx = 1;c.weighty = 0.05;
        c.anchor = GridBagConstraints.WEST; 
        panel.add(sFechaAlta, c);

       
        JLabel sigla = new JLabel("Sigla:");
        tSigla = new JTextField(12);
        
        c.gridx = 0; c.gridy = 3;
        c.anchor = GridBagConstraints.EAST;
        panel.add(sigla, c);

        c.gridx = 1; c.gridy = 3;
        c.anchor = GridBagConstraints.WEST; 
        panel.add(tSigla, c);

    
        JLabel lblCategorias = new JLabel("Categorías:");
        cat = new DefaultListModel<>();
        Map<String, DTCategoria> cats = ctrlevent.ObtenerCategorias();
        lCategorias = new JList<>(cat);
        for (DTCategoria categoria : cats.values()) {
            cat.addElement(categoria);
        }
        lCategorias.setVisibleRowCount(5);
        lCategorias.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane spCategorias = new JScrollPane(lCategorias);

        c.gridx = 0; c.gridy = 4;
        c.weighty = 0;
        c.anchor = GridBagConstraints.EAST;
        panel.add(lblCategorias, c);

        c.gridx = 1; c.gridy = 4;
        c.weightx = 1; c.weighty = 0.5; // ocupa más espacio
        c.anchor = GridBagConstraints.WEST; 
        panel.add(spCategorias, c);
        
        
        GridBagConstraints gridboton = new GridBagConstraints();
		gridboton.insets = new Insets(5,5,5,5);
		gridboton.gridy = 6;
		gridboton.gridx = 0;
		gridboton.weightx = 1.0;
		gridboton.anchor = GridBagConstraints.CENTER; 
		gridboton.fill = GridBagConstraints.NONE;
        
        
        JButton bAceptar = new JButton("Aceptar");
        bAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Alta(e);
            }
        });
        
        panel.add(bAceptar, gridboton);
        
        gridboton.gridx = 1; c.gridy = 6;
        c.weightx = 1.0;
        gridboton.anchor = GridBagConstraints.CENTER; 
        gridboton.fill = GridBagConstraints.NONE;

        JButton bCancelar = new JButton("Cancelar");
        bCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                limpiarFormulario();
                setVisible(false);
            }
        });
        panel.add(bCancelar, gridboton);
        
        
        
        


        add(panel, BorderLayout.CENTER);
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
		if(nombre.isEmpty()) {
			 JOptionPane.showMessageDialog(this, "Por favor, ingrese un nombre de evento","Alta de evento", JOptionPane.WARNING_MESSAGE);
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
