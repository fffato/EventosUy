package presentacion;

import java.awt.Component;

import javax.swing.JInternalFrame;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.text.MaskFormatter;

import datatypes.DTAltaEdicionEvento;
import datatypes.DTEvento;
import datatypes.DTOrganizador;
import excepciones.NombreEdicionYaExiste;
import logica.ControladorEvento;
import logica.Factory;

import javax.swing.JFormattedTextField;
import javax.swing.JButton;

public class AltaEdicionDeEvento extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JTextField nombreEdicionTextField;
	private JTextField siglaTextField;
	private JTextField ciudadTextField;
	private JTextField paisTextField;
	
	JComboBox<DTEvento> comboBoxEventos;
	JComboBox<DTOrganizador> comboBoxOrganizadores;
	
	private ControladorEvento controladorEvento;
	
	private DTAltaEdicionEvento datos;
	private JButton btnAceptar;
	private JButton btnCancelar;
	private JFormattedTextField inicioFormattedTextField;
	private JFormattedTextField finFormattedTextField;
	private DateTimeFormatter formatter;

	public AltaEdicionDeEvento() {
        super("Alta edicion de evento", true, true, true, true);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setSize(450, 300);
        
		Factory factory = Factory.getInstance();
		this.controladorEvento = factory.getControladorEventoImpl();
		
		this.datos = controladorEvento.GetDatosAltaEdicionEvento();
		
		setBounds(100, 100, 450, 300);
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		JLabel lblEventos = new JLabel("Eventos:");
		GridBagConstraints gbc_lblEventos = new GridBagConstraints();
		gbc_lblEventos.insets = new Insets(0, 0, 5, 5);
		gbc_lblEventos.gridx = 2;
		gbc_lblEventos.gridy = 1;
		getContentPane().add(lblEventos, gbc_lblEventos);
		
		comboBoxEventos = getComboEventos();
		GridBagConstraints gbc_comboBoxEventos = new GridBagConstraints();
		gbc_comboBoxEventos.gridwidth = 2;
		gbc_comboBoxEventos.insets = new Insets(0, 0, 5, 0);
		gbc_comboBoxEventos.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBoxEventos.gridx = 6;
		gbc_comboBoxEventos.gridy = 1;
		getContentPane().add(comboBoxEventos, gbc_comboBoxEventos);
		
		JLabel lblOrganizadores = new JLabel("Organizadores:");
		GridBagConstraints gbc_lblOrganizadores = new GridBagConstraints();
		gbc_lblOrganizadores.insets = new Insets(0, 0, 5, 5);
		gbc_lblOrganizadores.gridx = 2;
		gbc_lblOrganizadores.gridy = 2;
		getContentPane().add(lblOrganizadores, gbc_lblOrganizadores);
		
		comboBoxOrganizadores = getComboOrganizador();
		GridBagConstraints gbc_comboBoxOrganizadores = new GridBagConstraints();
		gbc_comboBoxOrganizadores.gridwidth = 2;
		gbc_comboBoxOrganizadores.insets = new Insets(0, 0, 5, 0);
		gbc_comboBoxOrganizadores.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBoxOrganizadores.gridx = 6;
		gbc_comboBoxOrganizadores.gridy = 2;
		getContentPane().add(comboBoxOrganizadores, gbc_comboBoxOrganizadores);
		
		JLabel lblNombreEdicion = new JLabel("Nombre edicion:");
		GridBagConstraints gbc_lblNombreEdicion = new GridBagConstraints();
		gbc_lblNombreEdicion.insets = new Insets(0, 0, 5, 5);
		gbc_lblNombreEdicion.gridx = 2;
		gbc_lblNombreEdicion.gridy = 3;
		getContentPane().add(lblNombreEdicion, gbc_lblNombreEdicion);
		
		nombreEdicionTextField = new JTextField();
		GridBagConstraints gbc_nombreEdicionTextField = new GridBagConstraints();
		gbc_nombreEdicionTextField.insets = new Insets(0, 0, 5, 0);
		gbc_nombreEdicionTextField.fill = GridBagConstraints.HORIZONTAL;
		gbc_nombreEdicionTextField.gridx = 7;
		gbc_nombreEdicionTextField.gridy = 3;
		getContentPane().add(nombreEdicionTextField, gbc_nombreEdicionTextField);
		nombreEdicionTextField.setColumns(10);
		
		JLabel lblSigla = new JLabel("Sigla");
		GridBagConstraints gbc_lblSigla = new GridBagConstraints();
		gbc_lblSigla.insets = new Insets(0, 0, 5, 5);
		gbc_lblSigla.gridx = 2;
		gbc_lblSigla.gridy = 4;
		getContentPane().add(lblSigla, gbc_lblSigla);
		
		siglaTextField = new JTextField();
		GridBagConstraints gbc_siglaTextField = new GridBagConstraints();
		gbc_siglaTextField.insets = new Insets(0, 0, 5, 0);
		gbc_siglaTextField.fill = GridBagConstraints.HORIZONTAL;
		gbc_siglaTextField.gridx = 7;
		gbc_siglaTextField.gridy = 4;
		getContentPane().add(siglaTextField, gbc_siglaTextField);
		siglaTextField.setColumns(10);
		
		JLabel lblCiudad = new JLabel("Ciudad");
		GridBagConstraints gbc_lblCiudad = new GridBagConstraints();
		gbc_lblCiudad.insets = new Insets(0, 0, 5, 5);
		gbc_lblCiudad.gridx = 2;
		gbc_lblCiudad.gridy = 5;
		getContentPane().add(lblCiudad, gbc_lblCiudad);
		
		ciudadTextField = new JTextField();
		GridBagConstraints gbc_ciudadTextField = new GridBagConstraints();
		gbc_ciudadTextField.insets = new Insets(0, 0, 5, 0);
		gbc_ciudadTextField.fill = GridBagConstraints.HORIZONTAL;
		gbc_ciudadTextField.gridx = 7;
		gbc_ciudadTextField.gridy = 5;
		getContentPane().add(ciudadTextField, gbc_ciudadTextField);
		ciudadTextField.setColumns(10);
		
		JLabel lblPais = new JLabel("Pais");
		GridBagConstraints gbc_lblPais = new GridBagConstraints();
		gbc_lblPais.insets = new Insets(0, 0, 5, 5);
		gbc_lblPais.gridx = 2;
		gbc_lblPais.gridy = 6;
		getContentPane().add(lblPais, gbc_lblPais);
		
		paisTextField = new JTextField();
		GridBagConstraints gbc_paisTextField = new GridBagConstraints();
		gbc_paisTextField.insets = new Insets(0, 0, 5, 0);
		gbc_paisTextField.fill = GridBagConstraints.HORIZONTAL;
		gbc_paisTextField.gridx = 7;
		gbc_paisTextField.gridy = 6;
		getContentPane().add(paisTextField, gbc_paisTextField);
		paisTextField.setColumns(10);
		
		JLabel lblFechaInicio = new JLabel("Fecha inicio");
		GridBagConstraints gbc_lblFechaInicio = new GridBagConstraints();
		gbc_lblFechaInicio.insets = new Insets(0, 0, 5, 5);
		gbc_lblFechaInicio.gridx = 2;
		gbc_lblFechaInicio.gridy = 7;
		getContentPane().add(lblFechaInicio, gbc_lblFechaInicio);
		
		// Patron para el LocalDateTime de la fecha de inicio y fin
        formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        MaskFormatter mask = null;
        try {
            mask = new MaskFormatter("##/##/#### ##:##");
            mask.setPlaceholderCharacter('_');
        } catch (ParseException e) {
			JOptionPane.showMessageDialog(this, e.getMessage(), 
					"Error en formato de fecha", JOptionPane.ERROR_MESSAGE);
        }

		inicioFormattedTextField = new JFormattedTextField(mask);
		GridBagConstraints gbc_inicioFormattedTextField = new GridBagConstraints();
		gbc_inicioFormattedTextField.insets = new Insets(0, 0, 5, 0);
		gbc_inicioFormattedTextField.fill = GridBagConstraints.HORIZONTAL;
		gbc_inicioFormattedTextField.gridx = 7;
		gbc_inicioFormattedTextField.gridy = 7;
		getContentPane().add(inicioFormattedTextField, gbc_inicioFormattedTextField);
		
		JLabel lblFechaFin = new JLabel("Fecha fin");
		GridBagConstraints gbc_lblFechaFin = new GridBagConstraints();
		gbc_lblFechaFin.insets = new Insets(0, 0, 5, 5);
		gbc_lblFechaFin.gridx = 2;
		gbc_lblFechaFin.gridy = 8;
		getContentPane().add(lblFechaFin, gbc_lblFechaFin);
		
		finFormattedTextField = new JFormattedTextField(mask);
		GridBagConstraints gbc_finFormattedTextField = new GridBagConstraints();
		gbc_finFormattedTextField.insets = new Insets(0, 0, 5, 0);
		gbc_finFormattedTextField.fill = GridBagConstraints.HORIZONTAL;
		gbc_finFormattedTextField.gridx = 7;
		gbc_finFormattedTextField.gridy = 8;
		getContentPane().add(finFormattedTextField, gbc_finFormattedTextField);
		
		btnAceptar = new JButton("Aceptar");
		btnAceptar.addActionListener(this);
		GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
		gbc_btnAceptar.insets = new Insets(0, 0, 0, 5);
		gbc_btnAceptar.gridx = 5;
		gbc_btnAceptar.gridy = 9;
		getContentPane().add(btnAceptar, gbc_btnAceptar);
		
		btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(this);
		GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
		gbc_btnCancelar.gridx = 7;
		gbc_btnCancelar.gridy = 9;
		getContentPane().add(btnCancelar, gbc_btnCancelar);
		
	}
	
	public JComboBox<DTEvento> getComboEventos() {
    	DTEvento[] eventos = new DTEvento[datos.getEventos().values().size()];
    	eventos = datos.getEventos().values().toArray(eventos);
    	JComboBox<DTEvento> comboEventos = new JComboBox<>(eventos);
    	comboEventos.setRenderer(new DefaultListCellRenderer() {
			@Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                if (value instanceof DTEvento e) {
                    setText(e.getNombre() + " (" + e.getSigla() + ")" + " - " + e.getDescripcion());
                }
                return this;
            }
        });
    	comboEventos.setSelectedIndex(-1);
    	return comboEventos;
    }
	
	public JComboBox<DTOrganizador> getComboOrganizador() {
    	DTOrganizador[] organizadores = new DTOrganizador[datos.getOrganizadores().values().size()];
    	organizadores = datos.getOrganizadores().values().toArray(organizadores);
    	JComboBox<DTOrganizador> comboOrganizadores = new JComboBox<>(organizadores);
    	comboOrganizadores.setRenderer(new DefaultListCellRenderer() {
			@Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                if (value instanceof DTOrganizador e) {
                    setText(e.getNombre() + " (" + e.getNickname() + ")" + " - " + e.getDescripcion());
                }
                return this;
            }
        });
    	comboOrganizadores.setSelectedIndex(-1);
    	return comboOrganizadores;
    }
	
	public void aceptarAction() {
		String nombreEvento = ((DTEvento) this.comboBoxEventos.getSelectedItem()).getNombre();
		String nicknameOrganizador = ((DTOrganizador) this.comboBoxOrganizadores.getSelectedItem()).getNickname();
		LocalDateTime inicio;
		try {
		    inicio = LocalDateTime.parse(inicioFormattedTextField.getText(), formatter);
		} catch (DateTimeParseException ex) {
		    JOptionPane.showMessageDialog(this, "Fecha de inicio inválida.", "Error", JOptionPane.ERROR_MESSAGE);
		    return;
		}		
		
		LocalDateTime fin;
		try {
		    fin = LocalDateTime.parse(this.finFormattedTextField.getText(), formatter);
		} catch (DateTimeParseException ex) {
		    JOptionPane.showMessageDialog(this, "Fecha de fin inválida.", "Error", JOptionPane.ERROR_MESSAGE);
		    return;
		}
		
		try {
			this.controladorEvento.AltaDeEdicion(
				nombreEvento, nicknameOrganizador, 
				this.nombreEdicionTextField.getText(),
				this.siglaTextField.getText(), 
				this.ciudadTextField.getText(),
				this.paisTextField.getText(), 
				inicio,	fin, LocalDateTime.now());
				JOptionPane.showMessageDialog(this, 
					"La edicion del evento fue dada de alta exitosamente",
					"Alta de edicion de evento",
					JOptionPane.INFORMATION_MESSAGE
				);
				this.comboBoxEventos.setSelectedIndex(-1);
				this.comboBoxOrganizadores.setSelectedIndex(-1);
				this.nombreEdicionTextField.setText("");
				this.siglaTextField.setText("");
				this.ciudadTextField.setText("");
				this.paisTextField.setText("");
				this.inicioFormattedTextField.setText("");
				this.finFormattedTextField.setText("");
		} catch (NombreEdicionYaExiste e) {
			JOptionPane.showMessageDialog(this, e.getMessage(), 
					"Alta de edicion", JOptionPane.ERROR_MESSAGE);
		} catch (IllegalArgumentException e) {
			JOptionPane.showMessageDialog(this, e.getMessage(), 
					"Alta de edicion", JOptionPane.ERROR_MESSAGE);
		}
		
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == this.btnAceptar)
			aceptarAction();
		
		if(e.getSource() == this.btnCancelar)
			dispose();
	}

}
