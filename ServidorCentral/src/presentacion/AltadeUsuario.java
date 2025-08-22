package presentacion;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.GridBagLayout;

public class AltadeUsuario extends JInternalFrame{
	public AltadeUsuario(){
		super("Alta de Usuario", true, true, true);
		setSize(600,400);
		setLayout(new BorderLayout());
		setVisible(true);
		
		JPanel panel= new JPanel(new GridLayout(0,2,10,10));
		
		JLabel label  = new JLabel("Nick:");
		JTextField text = new JTextField(15);
		panel.add(label);
		panel.add(text);	
		
		JLabel label2 = new JLabel("Nombre:");
		JTextField text2 = new JTextField(15);
		panel.add(label2);
		panel.add(text2);
		
		JLabel label3 = new JLabel("Correo:");
		JTextField text3 = new JTextField(15);
		panel.add(label3);
		panel.add(text3);
		
		JLabel label4= new JLabel("Tipo de usuario:");
		JRadioButton boton = new JRadioButton("Organizador");
		JRadioButton boton2= new JRadioButton("Asistente");
		JPanel panelbotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 5,0));
		panel.add(label4);
		panelbotones.add(boton);
		panelbotones.add(boton2);
		panel.add(panelbotones);
		
		JButton botonAceptar= new JButton("Aceptar");
		panel.add(botonAceptar);
		
		JButton botonAceptar2= new JButton("Cancelar");
		panel.add(botonAceptar2);
		
		
		JPanel panelcentral= new JPanel(new GridBagLayout());
		panelcentral.add(panel);
		add(panelcentral);
	}
}

