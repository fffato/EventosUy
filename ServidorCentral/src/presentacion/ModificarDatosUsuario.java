package presentacion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ModificarDatosUsuario extends JInternalFrame {
    private JButton botonAceptar, botonCancelar;

    public ModificarDatosUsuario() {
        super("Modificar datos de Usuario", true, true, true, true);
        setSize(500, 300);
        getContentPane().setLayout(new BorderLayout());

        
        GridBagLayout gbl_panelcentral = new GridBagLayout();
        gbl_panelcentral.columnWeights = new double[]{1.0};
        JPanel panelcentral = new JPanel(gbl_panelcentral);

        
        JLabel lblSeleccion = new JLabel("Seleccionar tipo de usuario:");
        GridBagConstraints gbc_lbl = new GridBagConstraints();
        gbc_lbl.insets = new Insets(0, 0, 5, 0);
        gbc_lbl.gridx = 0;
        gbc_lbl.gridy = 0;
        panelcentral.add(lblSeleccion, gbc_lbl);

        
        JComboBox<String> comboBox = new JComboBox<>();
        comboBox.setEditable(true);
        comboBox.addItem(" "); // opcion nula
        comboBox.addItem("Asistente");
        comboBox.addItem("Organizador");
        

        GridBagConstraints gbc_combo = new GridBagConstraints();
        gbc_combo.insets = new Insets(0, 0, 5, 0);
        gbc_combo.fill = GridBagConstraints.HORIZONTAL;
        gbc_combo.gridx = 0;
        gbc_combo.gridy = 1;
        panelcentral.add(comboBox, gbc_combo);

        JPanel panelContenedor = new JPanel(new CardLayout());

        // Panel vacío 
        JPanel panelVacio = new JPanel();
        panelContenedor.add(panelVacio, " ");

        // Panel Asistente
        JPanel panelAsistente = new JPanel(new GridLayout(0, 2, 10, 10));
        panelAsistente.add(new JLabel("Nombre:"));
        JTextField txtNombreA = new JTextField();
        panelAsistente.add(txtNombreA);

        panelAsistente.add(new JLabel("Apellido:"));
        JTextField txtApellido = new JTextField();
        panelAsistente.add(txtApellido);

        panelAsistente.add(new JLabel("Fecha de Nacimiento:"));
        SpinnerDateModel dateModel = new SpinnerDateModel();
        JSpinner spinnerFecha = new JSpinner(dateModel);
        spinnerFecha.setEditor(new JSpinner.DateEditor(spinnerFecha, "dd/MM/yyyy"));
        panelAsistente.add(spinnerFecha);

        botonAceptar = new JButton("Aceptar");
        botonCancelar = new JButton("Cancelar");
        panelAsistente.add(botonAceptar);
        panelAsistente.add(botonCancelar);

        panelContenedor.add(panelAsistente, "Asistente");
        
        //Panel Organizador 
        JPanel panelOrganizador = new JPanel(new GridLayout(0, 2, 10, 10));
        panelOrganizador.add(new JLabel("Nombre:"));
        JTextField txtNombreO = new JTextField();
        panelOrganizador.add(txtNombreO);

        panelOrganizador.add(new JLabel("Descripción:"));
        JTextField txtDescripcion = new JTextField();
        panelOrganizador.add(txtDescripcion);

        panelOrganizador.add(new JLabel("Link:"));
        JTextField txtLink = new JTextField();
        panelOrganizador.add(txtLink);

        JButton btnAceptarO = new JButton("Aceptar");
        JButton btnCancelarO = new JButton("Cancelar");
        panelOrganizador.add(btnAceptarO);
        panelOrganizador.add(btnCancelarO);

        
        panelContenedor.add(panelOrganizador, "Organizador");

        GridBagConstraints gbc_panelContenedor = new GridBagConstraints();
        gbc_panelContenedor.gridx = 0;
        gbc_panelContenedor.gridy = 2;
        gbc_panelContenedor.fill = GridBagConstraints.BOTH;
        gbc_panelContenedor.weightx = 1.0;
        gbc_panelContenedor.weighty = 1.0;
        panelcentral.add(panelContenedor, gbc_panelContenedor);

        //Despliegue de los campos a modificar
        comboBox.addActionListener(e -> {
            String seleccionado = (String) comboBox.getSelectedItem();
            CardLayout cl = (CardLayout) panelContenedor.getLayout();
            
            if (seleccionado == null || seleccionado.equals(" ")) {
                cl.show(panelContenedor, " "); // panel vacío
            } else if (seleccionado.equals("Asistente")) {
                cl.show(panelContenedor, "Asistente");
            } else if (seleccionado.equals("Organizador")) {
                cl.show(panelContenedor, "Organizador");
            }
        });
        // Agregar al content pane
        getContentPane().add(panelcentral, BorderLayout.CENTER);
        setVisible(true);
        
    }
}

