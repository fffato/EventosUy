package presentacion;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import datatypes.DTAsistente;
import datatypes.DTOrganizador;
import datatypes.DTUsuario;
import logica.ControladorUsuario;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.*;
import java.util.Map;

public class ModificarDatosUsuario extends JInternalFrame {
    private JButton botonAceptar, botonCancelar;
    private List<String> todosLosUsuarios;

    public ModificarDatosUsuario(ControladorUsuario ICU) {
        super("Modificar datos de Usuario", true, true, true, true);
        setSize(600, 400);
        getContentPane().setLayout(new BorderLayout());

        Map<String, DTUsuario> usuariosMap = ICU.Listar();
        todosLosUsuarios = new ArrayList<>(usuariosMap.keySet());

        GridBagLayout gbl = new GridBagLayout();
        gbl.columnWeights = new double[]{1.0};
        JPanel panelCentral = new JPanel(gbl);

        JLabel lblSeleccion = new JLabel("Seleccionar usuario:");
        GridBagConstraints gbcLbl = new GridBagConstraints();
        gbcLbl.insets = new Insets(0, 0, 5, 0);
        gbcLbl.gridx = 0;
        gbcLbl.gridy = 0;
        panelCentral.add(lblSeleccion, gbcLbl);

        JComboBox<String> comboBox = new JComboBox<>();
        comboBox.setEditable(true);
        for (String u : todosLosUsuarios) comboBox.addItem(u);

        GridBagConstraints gbcCombo = new GridBagConstraints();
        gbcCombo.insets = new Insets(0, 0, 5, 0);
        gbcCombo.fill = GridBagConstraints.HORIZONTAL;
        gbcCombo.gridx = 0;
        gbcCombo.gridy = 1;
        panelCentral.add(comboBox, gbcCombo);

        JPanel panelContenedor = new JPanel(new CardLayout());

        JPanel panelVacio = new JPanel();
        panelContenedor.add(panelVacio, "Vacio");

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

        GridBagConstraints gbcPanelCont = new GridBagConstraints();
        gbcPanelCont.gridx = 0;
        gbcPanelCont.gridy = 2;
        gbcPanelCont.fill = GridBagConstraints.BOTH;
        gbcPanelCont.weightx = 1.0;
        gbcPanelCont.weighty = 1.0;
        panelCentral.add(panelContenedor, gbcPanelCont);

        JPopupMenu popup = new JPopupMenu();
        popup.setFocusable(false);
        JList<String> listaFiltrada = new JList<>();
        listaFiltrada.setFocusable(false);
        JScrollPane scroll = new JScrollPane(listaFiltrada);
        scroll.setFocusable(false);
        popup.add(scroll);

        JTextField editor = (JTextField) comboBox.getEditor().getEditorComponent();

        editor.getDocument().addDocumentListener(new DocumentListener() {
            private final int MAX_ALTURA = 150;

            private void filtrar() {
                SwingUtilities.invokeLater(() -> {
                    String texto = editor.getText().trim().toLowerCase();
                    List<String> resultados = new ArrayList<>();
                    if (!texto.isEmpty()) {
                        for (String opcion : todosLosUsuarios) {
                            if (opcion.toLowerCase().startsWith(texto)) {
                                resultados.add(opcion);
                            }
                        }
                    }
                    listaFiltrada.setListData(resultados.toArray(new String[0]));
                    if (!resultados.isEmpty()) {
                        listaFiltrada.setVisibleRowCount(Math.min(resultados.size(), 8));
                        scroll.setPreferredSize(new Dimension(editor.getWidth(), Math.min(MAX_ALTURA, resultados.size() * 22)));
                        popup.pack();
                        popup.show(editor, 0, editor.getHeight());
                    } else {
                        popup.setVisible(false);
                    }
                });
            }

            public void insertUpdate(DocumentEvent e) { filtrar(); }
            public void removeUpdate(DocumentEvent e) { filtrar(); }
            public void changedUpdate(DocumentEvent e) { filtrar(); }
        });

        listaFiltrada.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                String seleccionado = listaFiltrada.getSelectedValue();
                if (seleccionado != null) {
                    editor.setText(seleccionado);
                    popup.setVisible(false);
                    CardLayout cl = (CardLayout) panelContenedor.getLayout();
                    DTUsuario usuario = usuariosMap.get(seleccionado);
                    if (usuario instanceof DTAsistente) {
                        cl.show(panelContenedor, "Asistente");
                    } else if (usuario instanceof DTOrganizador) {
                        cl.show(panelContenedor, "Organizador");
                    } else {
                        cl.show(panelContenedor, "Vacio");
                    }
                }
            }
        });

        comboBox.addActionListener(e -> {
            Object sel = comboBox.getSelectedItem();
            if (sel == null) return;
            String seleccionado = sel.toString();
            CardLayout cl = (CardLayout) panelContenedor.getLayout();
            DTUsuario usuario = usuariosMap.get(seleccionado);
            if (usuario instanceof DTAsistente) {
                cl.show(panelContenedor, "Asistente");
            } else if (usuario instanceof DTOrganizador) {
                cl.show(panelContenedor, "Organizador");
            } else {
                cl.show(panelContenedor, "Vacio");
            }
        });

        getContentPane().add(panelCentral, BorderLayout.CENTER);
        setVisible(true);
    }
}
