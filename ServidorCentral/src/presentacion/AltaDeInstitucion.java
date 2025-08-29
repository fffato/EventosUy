package presentacion;

import java.awt.EventQueue;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;

public class AltaDeInstitucion extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AltaDeInstitucion frame = new AltaDeInstitucion();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();	
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AltaDeInstitucion() {
		super("Alta de Institucion", true, true, true);
		setSize(500,300);
		getContentPane().setLayout(new BorderLayout());
		setVisible(true);
		
		JPanel panel= new JPanel(new GridLayout(0,2,10,10));
		
		JLabel lblNombre  = new JLabel("Nombre:");
		JTextField text = new JTextField(15);
		panel.add(lblNombre);
		panel.add(text);	
		
		JLabel label2 = new JLabel("Descripcion:");
		JTextField text2 = new JTextField(15);
		panel.add(label2);
		panel.add(text2);
		
		JLabel label3 = new JLabel("Sitio web:");
		JTextField text3 = new JTextField(15);
		panel.add(label3);
		panel.add(text3);
		
		JButton botonAceptar= new JButton("Aceptar");
		panel.add(botonAceptar);
		
		JButton botonAceptar2= new JButton("Cancelar");
		panel.add(botonAceptar2);
		
		
		JPanel panelcentral= new JPanel(new GridBagLayout());
		panelcentral.add(panel);
		getContentPane().add(panelcentral);

	}

}
