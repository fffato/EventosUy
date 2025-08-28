package presentacion;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.GridBagLayout;

public class AltaDeUsuario extends JInternalFrame {
    public AltaDeUsuario() {
        super("Alta de Usuario", true, true, true);
        setSize(500, 400);
        setLayout(new BorderLayout());
        setVisible(true);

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
        JTextField text = new JTextField(15);
        panel.add(text, gbc);

  
        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        JTextField text2 = new JTextField(15);
        panel.add(text2, gbc);

 
        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 1;
        JTextField text3 = new JTextField(15);
        panel.add(text3, gbc);

        
        gbc.gridx = 0; gbc.gridy++;
        panel.add(new JLabel("Tipo de usuario:"), gbc);

        gbc.gridx = 1;
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        JRadioButton botonOrganizador = new JRadioButton("Organizador");
        JRadioButton botonAsistente = new JRadioButton("Asistente");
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
        JTextField txtApellido = new JTextField(15);
        panelAsistente.add(txtApellido);

        panelAsistente.add(new JLabel("Fecha Nacimiento (dd/MM/yyyy):"));
        JTextField txtFechaNac = new JTextField(15);
        panelAsistente.add(txtFechaNac);
        panelAsistente.add(new JLabel("Pertenece a institución?"));
        JCheckBox chkInstitucion = new JCheckBox();
        panelAsistente.add(chkInstitucion);
        JTextField txtInstitucion = new JTextField(15);
        txtInstitucion.setEnabled(false);
        panelAsistente.add(new JLabel("Nombre institución:"));
        panelAsistente.add(txtInstitucion);

        chkInstitucion.addActionListener(e -> {
            txtInstitucion.setEnabled(chkInstitucion.isSelected());
        });

        panel.add(panelAsistente, gbc);

        // Panel organizador
        gbc.gridy++;
        JPanel panelOrganizador = new JPanel(new GridLayout(0, 2, 10, 10));
        panelOrganizador.add(new JLabel("Descripción:"));
        JTextField txtDescripcion = new JTextField(15);
        panelOrganizador.add(txtDescripcion);

        panelOrganizador.add(new JLabel("Sitio Web (opcional):"));
        JTextField txtWeb = new JTextField(15);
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
    }
}
