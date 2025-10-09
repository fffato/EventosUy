package presentacion;

import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import logica.ControladorPatrocinioInstitucion;
import excepciones.InstitucionYaExisteExcepcion;
import java.awt.GridBagConstraints;
import java.awt.Insets;

public class AltaDeInstitucion extends JInternalFrame {

private static final long serialVersionUID = 1L;

public AltaDeInstitucion(ControladorPatrocinioInstitucion ICPI) {
    super("Alta de Institución", true, true, true);
    setSize(600, 400);
    getContentPane().setLayout(new BorderLayout());
    setVisible(true);

    JPanel panel = new JPanel(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(8, 8, 8, 8); 
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 1;

    
    JLabel lblNombre = new JLabel("Nombre:");
    gbc.gridx = 0; gbc.gridy = 0;
    gbc.gridwidth = 1; gbc.weightx = 0;
    panel.add(lblNombre, gbc);

    JTextField txtNombre = new JTextField(20);
    gbc.gridx = 1; gbc.gridy = 0;
    gbc.weightx = 1;
    panel.add(txtNombre, gbc);

    
    JLabel lblWebsite = new JLabel("Sitio web:");
    gbc.gridx = 0; gbc.gridy = 1;
    gbc.weightx = 0;
    panel.add(lblWebsite, gbc);

    JTextField txtWebsite = new JTextField(20);
    gbc.gridx = 1; gbc.gridy = 1;
    gbc.weightx = 1;
    panel.add(txtWebsite, gbc);

    
    JLabel lblDescripcion = new JLabel("Descripción:");
    gbc.gridx = 0; gbc.gridy = 2;
    gbc.weightx = 0; gbc.anchor = GridBagConstraints.NORTH;
    panel.add(lblDescripcion, gbc);

    JTextArea txtDescripcion = new JTextArea(6, 20);
    txtDescripcion.setLineWrap(true);
    txtDescripcion.setWrapStyleWord(true);
    JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);

    gbc.gridx = 1; gbc.gridy = 2;
    gbc.weightx = 1; gbc.weighty = 1;
    gbc.fill = GridBagConstraints.BOTH; // que se expanda vertical y horizontal
    panel.add(scrollDescripcion, gbc);

    
    JPanel panelBotones = new JPanel();
    JButton btnAceptar = new JButton("Aceptar");
    JButton btnCancelar = new JButton("Cancelar");
    panelBotones.add(btnAceptar);
    panelBotones.add(btnCancelar);

    gbc.gridx = 0; gbc.gridy = 3;
    gbc.gridwidth = 2;
    gbc.weighty = 0;
    gbc.fill = GridBagConstraints.NONE;
    gbc.anchor = GridBagConstraints.CENTER;
    panel.add(panelBotones, gbc);

    
    getContentPane().add(panel, BorderLayout.CENTER);

   
    btnCancelar.addActionListener(e -> dispose());

    btnAceptar.addActionListener(e -> {
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String website = txtWebsite.getText().trim();

        if (nombre.isEmpty() || descripcion.isEmpty() || website.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Todos los campos son obligatorios.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            ICPI.AltaInstitucion(nombre, website, descripcion, "noimage.png");
            JOptionPane.showMessageDialog(this,
                    "Institución creada con éxito.",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (InstitucionYaExisteExcepcion ex) {
            JOptionPane.showMessageDialog(this,
                    "Ya existe una institución con ese nombre.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al crear la institución: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    });
}
}
