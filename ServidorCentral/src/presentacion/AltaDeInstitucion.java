package presentacion;

import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import logica.ControladorPatrocinioInstitucion;
import excepciones.InstitucionYaExisteExcepcion;

public class AltaDeInstitucion extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    public AltaDeInstitucion(ControladorPatrocinioInstitucion ICPI) {
        super("Alta de Institución", true, true, true);
        setSize(500, 300);
        getContentPane().setLayout(new BorderLayout());
        setVisible(true);

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        JLabel lblNombre = new JLabel("Nombre:");
        JTextField txtNombre = new JTextField(15);
        panel.add(lblNombre);
        panel.add(txtNombre);

        JLabel lblDescripcion = new JLabel("Descripción:");
        JTextField txtDescripcion = new JTextField(15);
        panel.add(lblDescripcion);
        panel.add(txtDescripcion);

        JLabel lblWebsite = new JLabel("Sitio web:");
        JTextField txtWebsite = new JTextField(15);
        panel.add(lblWebsite);
        panel.add(txtWebsite);

        JButton btnAceptar = new JButton("Aceptar");
        JButton btnCancelar = new JButton("Cancelar");
        panel.add(btnAceptar);
        panel.add(btnCancelar);

        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.add(panel);
        getContentPane().add(panelCentral);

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
                ICPI.AltaInstitucion(nombre, website, descripcion);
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

        btnCancelar.addActionListener(e -> dispose());
    }
}
