package presentacion;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Panel;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JSpinner;
public class ModificarDatosUsuario extends JInternalFrame{
	private JButton botonAceptar2;
	public ModificarDatosUsuario() {
		super("Modificar datos de Usuario",true,true,true);
		setSize(500,300);
		getContentPane().setLayout(new BorderLayout());
		setVisible(true);
		JPanel panel = new JPanel(new GridLayout(0,2,10,10));
		

		JLabel label  = new JLabel("Nombre:");
		JTextField text = new JTextField(15);
		panel.add(label);
		panel.add(text);	
		
		JLabel label2 = new JLabel("Apellido:");
		JTextField text2 = new JTextField(15);
		panel.add(label2);
		panel.add(text2);
		
		JLabel label3 = new JLabel("Fecha de Nacimiento");
		panel.add(label3);
		
		
		
		GridBagLayout gbl_panelcentral = new GridBagLayout();
		gbl_panelcentral.columnWeights = new double[]{1.0};
		JPanel panelcentral= new JPanel(gbl_panelcentral);
		
		JLabel lblNewLabel = new JLabel("Seleccionar Usuario");
		GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
		gbc_lblNewLabel.insets = new Insets(0, 0, 5, 0);
		gbc_lblNewLabel.gridx = 0;
		gbc_lblNewLabel.gridy = 0;
		panelcentral.add(lblNewLabel, gbc_lblNewLabel);
		
		JComboBox<String> comboBox = new JComboBox<>();
		comboBox.addItem(" ");
		comboBox.addItem("Asistente1");
		comboBox.addItem("Organizador1");
		
		GridBagConstraints gbc_comboBox = new GridBagConstraints();
		gbc_comboBox.insets = new Insets(0, 0, 5, 0);
		gbc_comboBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBox.gridx = 0;
		gbc_comboBox.gridy = 1;
		panelcentral.add(comboBox, gbc_comboBox);
		GridBagConstraints gbc_panel = new GridBagConstraints();
		gbc_panel.gridx = 0;
		gbc_panel.gridy = 3;
		panelcentral.add(panel, gbc_panel);
		
		
		SpinnerDateModel dateModel = new SpinnerDateModel();
		JSpinner spinner = new JSpinner(dateModel);
		JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(spinner, "dd/MM/yyyy");
		spinner.setEditor(dateEditor);
		panel.add(spinner);
		
		JButton botonAceptar= new JButton("Aceptar");
		panel.add(botonAceptar);
		botonAceptar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		
		botonAceptar2= new JButton("Cancelar");
		panel.add(botonAceptar2);
		getContentPane().add(panelcentral);
	}
}
