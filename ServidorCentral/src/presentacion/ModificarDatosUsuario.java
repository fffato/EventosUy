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
    private JTextField txtDescripcion;
    private JTextField txtLink;
    private JPanel panelContenedor;
    private CardLayout cardLayout;
    private JCheckBox checkBox;
    private String panelActual= "Vacio";
    
    public ModificarDatosUsuario(ControladorUsuario ICU) {
        super("Modificar datos de Usuario", true, true, true, true);
        setSize(600, 400);
        getContentPane().setLayout(new BorderLayout());
    	controlador= ICU;

        Map<String, DTUsuario> usuariosMap = ICU.Listar();
        List<String> todosLosUsuarios = new ArrayList<>(usuariosMap.keySet());

        GridBagLayout gbl = new GridBagLayout();
        gbl.columnWeights = new double[]{1.0};
        JPanel panelCentral = new JPanel(gbl);

        JLabel lblSeleccion = new JLabel("Seleccionar usuario:");
        GridBagConstraints gbcLbl = new GridBagConstraints();
        gbcLbl.insets = new Insets(0, 0, 5, 0);
        gbcLbl.gridx = 0;
        gbcLbl.gridy = 0;
        panelCentral.add(lblSeleccion, gbcLbl);
        
        GridBagConstraints gbc_lbl = new GridBagConstraints();
        gbc_lbl.insets = new Insets(0, 0, 5, 0);
        gbc_lbl.gridx = 0;
        gbc_lbl.gridy = 0;
        panelCentral.add(lblSeleccion, gbc_lbl);

        JComboBox<String> comboBox = new JComboBox<>();
        comboBox.setEditable(true);
        comboBox.addItem(" "); // opcion nula
        comboBox.addItem("Asistente");
        comboBox.addItem("Organizador");
        
        comboBox.addItem("Seleccionar usuario a modificar:");
        comboBox.setEditable(false);
        //comboBox.addItem(" "); // opcion nula
        List<String> lista= controlador.ListarIds();
        for(String nicknameUsuario: lista) {
        	comboBox.addItem(nicknameUsuario);
        checkBox= new JCheckBox(nicknameUsuario);
        
        checkBox.addItemListener(new ItemListener(){
        	public void itemStateChanged(ItemEvent e) {
        		if (e.getStateChange()==ItemEvent.SELECTED) {
        			mostrarDatosUsuario(nicknameUsuario);
        		}
        		else { cardLayout.show(panelContenedor, "Vacio");
        	
        	}
        	}
        		});
        }
    
        GridBagConstraints gbcCombo = new GridBagConstraints();
        gbcCombo.insets = new Insets(0, 0, 5, 0);
        gbcCombo.fill = GridBagConstraints.HORIZONTAL;
        gbcCombo.gridx = 0;
        gbcCombo.gridy = 1;
        panelCentral.add(comboBox, gbcCombo);

        cardLayout= new CardLayout();
        panelContenedor= new JPanel(cardLayout);

        JPanel panelVacio = new JPanel();
        panelContenedor.add(panelVacio, "Vacio");
        
        // Panel Asistente

        JPanel panelAsistente = new JPanel(new GridLayout(0, 2, 10, 10));
        
        panelAsistente.add(new JLabel("Nickname:"));
        txtNickname= new JTextField();
        panelAsistente.add(txtNickname);
        
        panelAsistente.add(new JLabel("Mail:"));
        txtMail=new JTextField();
        panelAsistente.add(txtMail);
        
        panelAsistente.add(new JLabel("Nombre:"));
        txtNombreA = new JTextField();
        panelAsistente.add(txtNombreA);
        panelAsistente.add(new JLabel("Apellido:"));
        txtApellido = new JTextField();
        panelAsistente.add(txtApellido);
        panelAsistente.add(new JLabel("Fecha de Nacimiento:"));
        SpinnerDateModel dateModel = new SpinnerDateModel();
        JSpinner spinnerFecha = new JSpinner(dateModel);
        spinnerFecha.setEditor(new JSpinner.DateEditor(spinnerFecha, "dd/MM/yyyy"));
        panelAsistente.add(spinnerFecha);

        txtFechaNac= new JTextField();
        panelAsistente.add(txtFechaNac);

        botonAceptar = new JButton("Aceptar");
        botonCancelar = new JButton("Cancelar");
        panelAsistente.add(botonAceptar);
        panelAsistente.add(botonCancelar);
        panelContenedor.add(panelAsistente, "Asistente");

        JPanel panelOrganizador = new JPanel(new GridLayout(0, 2, 10, 10));
        panelOrganizador.add(new JLabel("Nickname:"));
        txtNickname2= new JTextField();
        panelOrganizador.add(txtNickname2);
        
        panelOrganizador.add(new JLabel("Mail:"));
        txtMail2=new JTextField();
        panelOrganizador.add(txtMail2);
        
        panelOrganizador.add(new JLabel("Nombre:"));
        txtNombreO = new JTextField();
        panelOrganizador.add(txtNombreO);
        panelOrganizador.add(new JLabel("Descripción:"));
        txtDescripcion = new JTextField();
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

        GridBagConstraints gbc_panelContenedor = new GridBagConstraints();
        gbc_panelContenedor.gridx = 0;
        gbc_panelContenedor.gridy = 2;
        gbc_panelContenedor.fill = GridBagConstraints.BOTH;
        gbc_panelContenedor.weightx = 1.0;
        gbc_panelContenedor.weighty = 1.0;
        panelCentral.add(panelContenedor, gbc_panelContenedor);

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
        getContentPane().add(panelCentral, BorderLayout.CENTER);
        
        GridBagConstraints gbc_panelContenedor1 = new GridBagConstraints();
        gbc_panelContenedor1.gridx = 0;
        gbc_panelContenedor1.gridy = 2;
        gbc_panelContenedor1.fill = GridBagConstraints.BOTH;
        gbc_panelContenedor1.weightx = 1.0;
        gbc_panelContenedor1.weighty = 1.0;
        panelCentral.add(panelContenedor, gbc_panelContenedor1);
        
        
     // Agregar al content pane
        getContentPane().add(panelCentral, BorderLayout.CENTER);
        setVisible(true);        
        botonAceptar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if (panelActual.equals("Asistente")) {
        			
        			controlador.ModificarAsistente(txtNickname.getText(), txtNombreA.getText(),txtApellido.getText(), LocalDate.parse(txtFechaNac.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        		
        		}}
        	});
        btnAceptarO.addActionListener(new ActionListener(){
        	public void actionPerformed(ActionEvent e) {
        		if (panelActual.equals("Organizador")) {
    			controlador.ModificarOrganizador(txtNickname2.getText(), txtNombreO.getText(), txtDescripcion.getText(), txtLink.getText());
    		}
        	}
        });
        
        comboBox.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		String usuarioSeleccionado= (String) comboBox.getSelectedItem();
        		if(usuarioSeleccionado!=null && !usuarioSeleccionado.trim().isEmpty()) {
        		mostrarDatosUsuario(usuarioSeleccionado);
        		}
        		else { 
        		cardLayout.show(panelContenedor, "Vacio");
        		
        		}
        	}
        });

        
        
    }
    
    private void mostrarDatosUsuario(String nicknameUsuario) {
    	DTUsuario dt= controlador.Leer(nicknameUsuario);
    	if (dt==null) {
    		JOptionPane.showMessageDialog(null, "No se pudo cargar el Usuario.");
    		return;
    	}
    	
    	
    	if (dt instanceof DTAsistente) {
    		DTAsistente da= (DTAsistente) dt;
    		txtNickname.setText(da.getNickname());
        	txtNombreA.setText(da.getNombre());
        	txtMail.setText(da.getMail());
    		txtApellido.setText(da.getApellido());
    		txtNickname.setEditable(false);
        	txtMail.setEditable(false);
    		txtFechaNac.setText(da.getFechaNac().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    		cardLayout.show(panelContenedor, "Asistente");
    		panelActual= "Asistente";
    		
    	}
    	else if(dt instanceof DTOrganizador) {
    		DTOrganizador dta= (DTOrganizador) dt;
    		txtNickname2.setText(dta.getNickname());
        	txtMail2.setText(dta.getMail());
        	txtNickname2.setEditable(false);
        	txtMail2.setEditable(false);
        	txtNombreO.setText(dta.getNombre());
    		txtDescripcion.setText(dta.getDescripcion());
    		txtLink.setText(dta.getWebSite());
    		cardLayout.show(panelContenedor, "Organizador");
    		panelActual="Organizador";
    		
    	}
    }
}
