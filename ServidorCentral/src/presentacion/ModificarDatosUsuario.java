package presentacion;

import javax.swing.*;

import datatypes.DTAsistente;
import datatypes.DTOrganizador;
import datatypes.DTUsuario;
import logica.ControladorUsuario;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ModificarDatosUsuario extends JInternalFrame {
    private JButton botonAceptar, botonCancelar;
    private ControladorUsuario controlador;
    private JTextField txtNombreA;
    private JTextField txtNombreO;
    private JTextField txtApellido;
    private JTextField txtFechaNac;
    private JTextField txtNickname;
    private JTextField txtMail;
    private JTextField txtNickname2;
    private JTextField txtMail2;
    private JTextArea txtDescripcion;
    private JTextField txtLink;
    private JPanel panelContenedor;
    private CardLayout cardLayout;
    private String panelActual = "Vacio";
    private JCheckBox chkCambiarPassA, chkCambiarPassO;
    private JPasswordField txtPassA, txtPassConfA, txtPassO, txtPassConfO;
    private JPanel filaPassA1, filaPassA2, filaPassO1, filaPassO2;

    // Lista con todos los usuarios (para filtrar)
    private List<String> todosLosUsuarios;

    public ModificarDatosUsuario(ControladorUsuario ICU) {
        super("Modificar datos de Usuario", true, true, true, true);
        setSize(700, 600);
        getContentPane().setLayout(new BorderLayout());
        controlador = ICU;

        GridBagLayout gbl_panelcentral = new GridBagLayout();
        gbl_panelcentral.columnWeights = new double[]{1.0};
        JPanel panelcentral = new JPanel(gbl_panelcentral);

        // Obtener usuarios del controlador
        todosLosUsuarios = controlador.ListarIds();

        // === ComboBox editable ===
     // Crear combo editable
        JComboBox<String> comboBox = new JComboBox<>();
        comboBox.setEditable(true);

        // Primero, un string vacío
        comboBox.addItem("");

        // Después cargar los usuarios
        List<String> lista = controlador.ListarIds();
        for (String nicknameUsuario : lista) {
            comboBox.addItem(nicknameUsuario);
        }

        // Forzar que quede seleccionado vacío al inicio
        comboBox.setSelectedItem("");

        // Obtener el editor (para el filtrado)
        JTextField editor = (JTextField) comboBox.getEditor().getEditorComponent();
        editor.setText("");  // aseguramos que esté vacío

        GridBagConstraints gbc_combo = new GridBagConstraints();
        gbc_combo.insets = new Insets(0, 0, 5, 0);
        gbc_combo.fill = GridBagConstraints.HORIZONTAL;
        gbc_combo.gridx = 0;
        gbc_combo.gridy = 1;
        panelcentral.add(comboBox, gbc_combo);

        // Paneles con CardLayout 
        cardLayout = new CardLayout();
        panelContenedor = new JPanel(cardLayout);

        JPanel panelVacio = new JPanel();
        panelContenedor.add(panelVacio, "Vacio");

        // Panel Asistente
        JPanel panelAsistente = new JPanel(new GridLayout(0, 2, 10, 10));
        panelAsistente.add(new JLabel("Nickname:"));
        txtNickname = new JTextField();
        panelAsistente.add(txtNickname);

        panelAsistente.add(new JLabel("Mail:"));
        txtMail = new JTextField();
        panelAsistente.add(txtMail);

        panelAsistente.add(new JLabel("Nombre:"));
        txtNombreA = new JTextField();
        panelAsistente.add(txtNombreA);

        panelAsistente.add(new JLabel("Apellido:"));
        txtApellido = new JTextField();
        panelAsistente.add(txtApellido);

        panelAsistente.add(new JLabel("Fecha de Nacimiento:"));
        txtFechaNac = new JTextField();
        panelAsistente.add(txtFechaNac);
     // ===== Cambiar contraseña (ASISTENTE) =====
        chkCambiarPassA = new JCheckBox("Cambiar contraseña");
        panelAsistente.add(chkCambiarPassA);
        panelAsistente.add(new JLabel()); // celda vacía para cuadrar grid

        filaPassA1 = new JPanel(new GridLayout(1, 2, 10, 10));
        filaPassA1.add(new JLabel("Nueva contraseña:"));
        txtPassA = new JPasswordField();
        filaPassA1.add(txtPassA);

        filaPassA2 = new JPanel(new GridLayout(1, 2, 10, 10));
        filaPassA2.add(new JLabel("Confirmar contraseña:"));
        txtPassConfA = new JPasswordField();
        filaPassA2.add(txtPassConfA);

        // Por defecto oculto
        filaPassA1.setVisible(false);
        filaPassA2.setVisible(false);

        // Insertar filas en el grid
        panelAsistente.add(filaPassA1);
        panelAsistente.add(new JLabel()); // relleno
        panelAsistente.add(filaPassA2);
        panelAsistente.add(new JLabel()); // relleno

        // Toggle visibilidad
        chkCambiarPassA.addActionListener(e -> {
            boolean on = chkCambiarPassA.isSelected();
            filaPassA1.setVisible(on);
            filaPassA2.setVisible(on);
            panelAsistente.revalidate();
            panelAsistente.repaint();
        });

        botonAceptar = new JButton("Aceptar");
        botonCancelar = new JButton("Cancelar");
        panelAsistente.add(botonAceptar);
        panelAsistente.add(botonCancelar);

        panelContenedor.add(panelAsistente, "Asistente");

        // Panel Organizador
        JPanel panelOrganizador = new JPanel(new GridLayout(0, 2, 10, 10));
        panelOrganizador.add(new JLabel("Nickname:"));
        txtNickname2 = new JTextField();
        panelOrganizador.add(txtNickname2);

        panelOrganizador.add(new JLabel("Mail:"));
        txtMail2 = new JTextField();
        panelOrganizador.add(txtMail2);

        panelOrganizador.add(new JLabel("Nombre:"));
        txtNombreO = new JTextField();
        panelOrganizador.add(txtNombreO);

        panelOrganizador.add(new JLabel("Descripción:"));
        txtDescripcion = new JTextArea(10,20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        JScrollPane scrollParaLaDescripcion = new JScrollPane(txtDescripcion);
        panelOrganizador.add(scrollParaLaDescripcion);




        panelOrganizador.add(new JLabel("Sitio Web:"));
        txtLink = new JTextField();
        panelOrganizador.add(txtLink);
     // ===== Cambiar contraseña (ORGANIZADOR) =====
        chkCambiarPassO = new JCheckBox("Cambiar contraseña");
        panelOrganizador.add(chkCambiarPassO);
        panelOrganizador.add(new JLabel()); // relleno

        filaPassO1 = new JPanel(new GridLayout(1, 2, 10, 10));
        filaPassO1.add(new JLabel("Nueva contraseña:"));
        txtPassO = new JPasswordField();
        filaPassO1.add(txtPassO);

        filaPassO2 = new JPanel(new GridLayout(1, 2, 10, 10));
        filaPassO2.add(new JLabel("Confirmar contraseña:"));
        txtPassConfO = new JPasswordField();
        filaPassO2.add(txtPassConfO);

        filaPassO1.setVisible(false);
        filaPassO2.setVisible(false);

        panelOrganizador.add(filaPassO1);
        panelOrganizador.add(new JLabel()); // relleno
        panelOrganizador.add(filaPassO2);
        panelOrganizador.add(new JLabel()); // relleno

        chkCambiarPassO.addActionListener(e -> {
            boolean on = chkCambiarPassO.isSelected();
            filaPassO1.setVisible(on);
            filaPassO2.setVisible(on);
            panelOrganizador.revalidate();
            panelOrganizador.repaint();
        });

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

        getContentPane().add(panelcentral, BorderLayout.CENTER);
        setVisible(true);

        // Validaciones botones 
        botonAceptar.addActionListener(e -> {
            if (panelActual.equals("Asistente")) {
                if (txtNombreA.getText().trim().isEmpty() || txtApellido.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(
                            ModificarDatosUsuario.this,
                            "El nombre y el apellido no pueden estar vacíos.",
                            "Error de validación",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                try {
                    LocalDate fecha = LocalDate.parse(txtFechaNac.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                    String nuevaPass = null;
                    if (chkCambiarPassA.isSelected()) {
                        String p1 = new String(txtPassA.getPassword());
                        String p2 = new String(txtPassConfA.getPassword());
                        if (p1.isEmpty() || p2.isEmpty()) {
                            JOptionPane.showMessageDialog(this, "Debe ingresar y confirmar la nueva contraseña.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        if (!p1.equals(p2)) {
                            JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        if (p1.length() < 6) {
                            JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 6 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        nuevaPass = p1;
                    }
                    String img = "";
                    controlador.ModificarAsistente(txtNickname.getText(), txtNombreA.getText(), nuevaPass, txtApellido.getText(), fecha,img);
                    JOptionPane.showMessageDialog(ModificarDatosUsuario.this, "El usuario ha sido modificado con éxito.");
                    dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(ModificarDatosUsuario.this, "La fecha ingresada debe estar en formato dd/MM/yyyy, y ser una fecha real.", "Error en fecha", JOptionPane.ERROR_MESSAGE);
                }
                
            }
        });

        botonCancelar.addActionListener(e -> dispose());

        btnAceptarO.addActionListener(e -> {
            if (panelActual.equals("Organizador")) {
                if (txtNombreO.getText().trim().isEmpty() || txtDescripcion.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(
                            ModificarDatosUsuario.this,
                            "El nombre y la descripción no pueden estar vacíos.",
                            "Error de validación",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                String nuevaPass = null;
                if (chkCambiarPassO.isSelected()) {
                    String p1 = new String(txtPassO.getPassword());
                    String p2 = new String(txtPassConfO.getPassword());
                    if (p1.isEmpty() || p2.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Debe ingresar y confirmar la nueva contraseña.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (!p1.equals(p2)) {
                        JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (p1.length() < 6) {
                        JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 6 caracteres.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    nuevaPass = p1;
                }
                String img = "";
                controlador.ModificarOrganizador(txtNickname2.getText(), txtNombreO.getText(), nuevaPass, txtDescripcion.getText(), txtLink.getText(),img);
                JOptionPane.showMessageDialog(ModificarDatosUsuario.this, "El usuario ha sido modificado con éxito.");
                dispose();
            }
        });

        btnCancelarO.addActionListener(e -> dispose());


        // Popup para sugerencias
        JPopupMenu popup = new JPopupMenu();
        popup.setFocusable(false);
        JList<String> listaFiltrada = new JList<>();
        listaFiltrada.setFocusable(false);
        JScrollPane scroll = new JScrollPane(listaFiltrada);
        popup.add(scroll);

        editor.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            private final int MAX_ALTURA = 150;

            private void filtrar() {
                SwingUtilities.invokeLater(() -> {
                    String texto = editor.getText().trim().toLowerCase();
                    List<String> resultados = new ArrayList<>();

                    if (!texto.isEmpty()) {
                        resultados = todosLosUsuarios.stream()
                                .filter(u -> u.toLowerCase().startsWith(texto))
                                .collect(Collectors.toList());
                    }

                    listaFiltrada.setListData(resultados.toArray(new String[0]));

                    if (!resultados.isEmpty()) {
                        listaFiltrada.setVisibleRowCount(Math.min(resultados.size(), 8));
                        scroll.setPreferredSize(new Dimension(editor.getWidth(), Math.min(MAX_ALTURA, resultados.size() * 22)));
                        popup.show(editor, 0, editor.getHeight());
                    } else {
                        popup.setVisible(false);
                    }
                });
            }

            @Override public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            @Override public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            @Override public void changedUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
        });

        // Click en sugerencia
        listaFiltrada.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String seleccionado = listaFiltrada.getSelectedValue();
                if (seleccionado != null) {
                    editor.setText(seleccionado);
                    popup.setVisible(false);
                    mostrarDatosUsuario(seleccionado);
                }
            }
        });

        // Selección del comboBox
        comboBox.addActionListener(e -> {
            Object sel = comboBox.getSelectedItem();
            if (sel != null) {
                String seleccionado = sel.toString();
                if (!seleccionado.trim().isEmpty()) {
                    mostrarDatosUsuario(seleccionado);
                } else {
                    cardLayout.show(panelContenedor, "Vacio");
                }
            }
        });
    }

    private void mostrarDatosUsuario(String nicknameUsuario) {
        DTUsuario dt = controlador.Leer(nicknameUsuario);
        if (dt == null) {
            JOptionPane.showMessageDialog(null, "No se pudo cargar el Usuario.");
            return;
        }

        if (dt instanceof DTAsistente) {
            DTAsistente da = (DTAsistente) dt;
            txtNickname.setText(da.getNickname());
            txtNombreA.setText(da.getNombre());
            txtMail.setText(da.getMail());
            txtApellido.setText(da.getApellido());
            txtNickname.setEditable(false);
            txtMail.setEditable(false);
            txtFechaNac.setText(da.getFechaNac().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            cardLayout.show(panelContenedor, "Asistente");
            panelActual = "Asistente";
        } else if (dt instanceof DTOrganizador) {
            DTOrganizador dta = (DTOrganizador) dt;
            txtNickname2.setText(dta.getNickname());
            txtMail2.setText(dta.getMail());
            txtNickname2.setEditable(false);
            txtMail2.setEditable(false);
            txtNombreO.setText(dta.getNombre());
            txtDescripcion.setText(dta.getDescripcion());
            txtLink.setText(dta.getWebSite());
            cardLayout.show(panelContenedor, "Organizador");
            panelActual = "Organizador";
        }
    }
}
