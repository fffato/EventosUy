package presentacion;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import excepciones.MailExistenteExcepcion;
import excepciones.UsuarioExistenteExcepcion;
import logica.ControladorUsuario;

import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;


public class AltaDeUsuario extends JInternalFrame {
	private ControladorUsuario controlador;
	private JTextField text;
	private JTextField text2;
	private JTextField text3;
	private JRadioButton botonAsistente;
	private JRadioButton botonOrganizador;
	private JTextField txtApellido;
	private JTextField txtFechaNac;
	private JCheckBox chkInstitucion;
	private JTextField txtInstitucion;
	private JTextField txtDescripcion;
	private JTextField txtWeb;
	private Integer institucion;
	private JLabel labelInstitucion;
	private LocalDate fechaNac;
	private JPasswordField txtPassword;
	private JPasswordField txtConfirmPassword;
	private String img = "noimage.png";
	
    public AltaDeUsuario(ControladorUsuario ICU) {
        super("Alta de Usuario", true, true, true);
        setSize(600, 500);
        setLayout(new BorderLayout());
        setVisible(true);
        controlador= ICU;	
        
        

        // Panel principal con GridBagLayout (permite centrar y alinear)
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // margen entre componentes
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

  
        panel.add(new JLabel("Nick:"), gbc);
        gbc.gridx = 1;
        text = new JTextField(15);
        panel.add(text, gbc);

  
        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        text2 = new JTextField(15);
        panel.add(text2, gbc);

 
        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 1;
        text3 = new JTextField(15);
        panel.add(text3, gbc);
        
     // Contraseña
        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1;
        txtPassword = new JPasswordField(15);
        panel.add(txtPassword, gbc);

        // Confirmar contraseña
        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Confirmar contraseña:"), gbc);
        gbc.gridx = 1;
        txtConfirmPassword = new JPasswordField(15);
        panel.add(txtConfirmPassword, gbc);
       

        
        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Tipo de usuario:"), gbc);

        gbc.gridx = 1;
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botonOrganizador = new JRadioButton("Organizador");
        botonAsistente = new JRadioButton("Asistente");
        ButtonGroup group = new ButtonGroup();
        group.add(botonOrganizador);
        group.add(botonAsistente);
        panelBotones.add(botonOrganizador);
        panelBotones.add(botonAsistente);
        panel.add(panelBotones, gbc);

        // Panel asistente
        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        JPanel panelAsistente = new JPanel(new GridLayout(0, 2, 10, 10));
        panelAsistente.add(new JLabel("Apellido:"));
        txtApellido = new JTextField(15);
        panelAsistente.add(txtApellido);

        panelAsistente.add(new JLabel("Fecha Nacimiento (dd/MM/yyyy):"));
        txtFechaNac = new JTextField(15);
        panelAsistente.add(txtFechaNac);
        panelAsistente.add(new JLabel("Pertenece a institución?"));
        chkInstitucion = new JCheckBox();
        panelAsistente.add(chkInstitucion);
        txtInstitucion = new JTextField(15);
        //txtInstitucion.setEnabled(false);
        labelInstitucion= new JLabel("Nombre institución:");
        panelAsistente.add(labelInstitucion);
        panelAsistente.add(txtInstitucion);
        txtInstitucion.setVisible(false);
        labelInstitucion.setVisible(false);
        

        //chkInstitucion.addActionListener(e -> {
            //txtInstitucion.setEnabled(chkInstitucion.isSelected());
        //});
        chkInstitucion.addActionListener(e -> {
            txtInstitucion.setVisible(chkInstitucion.isSelected());
            labelInstitucion.setVisible(chkInstitucion.isSelected());
        });

        panel.add(panelAsistente, gbc);

        // Panel organizador
        gbc.gridy++;
        JPanel panelOrganizador = new JPanel(new GridLayout(0, 2, 10, 10));
        panelOrganizador.add(new JLabel("Descripción:"));
        txtDescripcion = new JTextField(15);
        panelOrganizador.add(txtDescripcion);

        panelOrganizador.add(new JLabel("Sitio Web (opcional):"));
        txtWeb = new JTextField(15);
        panelOrganizador.add(txtWeb);

        panel.add(panelOrganizador, gbc);

        panelAsistente.setVisible(false);
        panelOrganizador.setVisible(false);

        botonOrganizador.addActionListener(e -> {
            panelOrganizador.setVisible(true);
            panelAsistente.setVisible(false);
            panel.revalidate();
            panel.repaint();
        });

        botonAsistente.addActionListener(e -> {
            panelAsistente.setVisible(true);
            panelOrganizador.setVisible(false);
            panel.revalidate();
            panel.repaint();
        });

        gbc.gridy++;
        JPanel panelBotonera = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        JButton botonAceptar = new JButton("Aceptar");
        JButton botonCancelar = new JButton("Cancelar");
        panelBotonera.add(botonAceptar);
        panelBotonera.add(botonCancelar);
        panel.add(panelBotonera, gbc);
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.add(panel);
        add(panelCentral, BorderLayout.CENTER);
        
        botonAceptar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		botonAceptarActionPerformed(e);
        }
        });
        
        botonCancelar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		dispose();
        	}
        });
        	
       
    }
    private void botonAceptarActionPerformed(ActionEvent e) {
    	try {
    		String nickname=  text.getText();    		
    		String nombre= text2.getText();
    		String mail= text3.getText();
    		if (nickname.isEmpty()|| nombre.isEmpty()||mail.isEmpty()) {
    			JOptionPane.showMessageDialog(this, "El Nickname, Nombre y mail son campos obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
    			return;
    		}

    		String emailFormato = "^[\\w.-]+@[\\w-]+(\\.[a-zA-Z]{2,})+$";
    		if (!mail.matches(emailFormato)) {
    		    JOptionPane.showMessageDialog(this, "El mail ingresado no tiene un formato valido", "Error", JOptionPane.ERROR_MESSAGE);
    		    return;
    		}
    		String password = new String(txtPassword.getPassword());
    		String confirmPassword = new String(txtConfirmPassword.getPassword());

    		if (password.isEmpty() || confirmPassword.isEmpty()) {
    		    JOptionPane.showMessageDialog(this, "Debe ingresar y confirmar la contraseña.", "Error", JOptionPane.ERROR_MESSAGE);
    		    return;
    		}
    		if (!password.equals(confirmPassword)) {
    		    JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error", JOptionPane.ERROR_MESSAGE);
    		    return;
    		}
    		if (password.length() < 6) {
    		    JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 6 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
    		    return;
    		}

    		if(botonAsistente.isSelected()) {
    		    String apellido= txtApellido.getText();
    		    String fechaNacString= txtFechaNac.getText();    		    
    		    
    		    if (apellido.isEmpty()||txtFechaNac.getText().isEmpty()) {
    		    	JOptionPane.showMessageDialog(this, "El apellido y la fecha de nacimiento del usuario son campos obligatorios.", "ERROR", JOptionPane.ERROR_MESSAGE);
    		    	return;
    		    }
    		    try {
    		     fechaNac= LocalDate.parse(txtFechaNac.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    		    }
    		    catch(Exception ex) {
    		    	JOptionPane.showMessageDialog(this, "La fecha ingresada no tiene un formato valido. Debe tener este formato:  (dd/MM/yyyy.)", "Error", JOptionPane.ERROR_MESSAGE);
    		    	return;
    		    } institucion= -1;
    		    if (chkInstitucion.isSelected()) {
    		        if (txtInstitucion.getText().isEmpty()) {
    		            JOptionPane.showMessageDialog(this,"Debe ingresar el nombre de la institución","Error", JOptionPane.ERROR_MESSAGE);
    		            return;
    		        } else {
    		            String nombreInstitucion = txtInstitucion.getText();
    		            if(!controlador.existeInstitucion(nombreInstitucion)) {
    		                JOptionPane.showMessageDialog(this, "No existe una institución con ese nombre.", "Error", JOptionPane.ERROR_MESSAGE);
    		                return;
    		            }
    		            // ahora guardamos el nombre de la institución
    		            controlador.AltaDeAsistente(nickname, nombre, mail, password, apellido, fechaNac, nombreInstitucion, img);
    		        }
    		    } else {
    		        // si no pertenece a institución, mandamos null o string vacío
    		        controlador.AltaDeAsistente(nickname, nombre, mail, password, apellido, fechaNac, null, img);
    		    
    		}
    		}
    		else if(botonOrganizador.isSelected()) {
    			String descripcion= txtDescripcion.getText();
    			String web= txtWeb.getText().isEmpty() ? null : txtWeb.getText();
    				
    			if (descripcion.isEmpty()) {
    				JOptionPane.showMessageDialog(this, "La Descripcion es un campo obligatorio.","Error", JOptionPane.ERROR_MESSAGE);
    				return;
    			}
    			
    			controlador.AltaDeOrganizador(nickname, nombre, mail, password, descripcion, web, img);
    			
    		}
    		else { JOptionPane.showMessageDialog(this, "Debe seleccionar un tipo de usuario.", "Error",JOptionPane.ERROR_MESSAGE);
    		return;
    		}
    		
    		JOptionPane.showMessageDialog(this,"El usuario fue dado de alta con exito.");
    		dispose();
    	} catch (UsuarioExistenteExcepcion ex) {
    		JOptionPane.showMessageDialog(this,"El nickname ya esta en uso.", "Error", JOptionPane.ERROR_MESSAGE);
    		    
    	} catch(MailExistenteExcepcion ex){
    		JOptionPane.showMessageDialog(this, "El correo ya está en uso.", "Error", JOptionPane.ERROR_MESSAGE);
    	}  catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    	
    	
    }
}
