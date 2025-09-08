package presentacion;
import javax.swing.*;

import datatypes.DTAsistente;
import datatypes.DTEdicionExtendido;
import datatypes.DTInstitucion;
import datatypes.DTOrganizador;
import datatypes.DTPatrocinio;
import datatypes.DTUsuario;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import logica.ControladorUsuario;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDeUsuario extends JInternalFrame{
	private ControladorUsuario controlador;
	//para mostrar los nicknames de los usuarios mismos a elegir
    private JComboBox<String> comboUsuarios;
    //para mostrar los ids de los registros o ids d ediciones dependiendo que DT sea
    private JComboBox<String> comboRegistrosEdiciones;
    private JLabel lblRegistrosEdiciones;
    
    //panel para asistente y organizador
    private JPanel panelAsistente, panelOrganizador;
    //para mostrar todos los datos (excepto la info del registro y edicion em caso de ser seleccionadods)
    private JTextField txtNickname, txtNombre, txtMail, txtApellido, txtFechadeNac,txtIdInstitucion, txtSitioWeb;
    private JTextArea txtDescripcion;
    private JScrollPane scrollDescripcion;
    private JLabel registroUorganizador;
    private JButton botonCancelar;
    private JTextField txtRegID, txtRegTipo, txtRegNombreEd, txtRegCosto, txtRegFecha;
    private JTextField txtEdNombre, txtEdSigla, txtEdInicio, txtEdFin, txtEdCiudad, txtEdPais;
    private JPanel panelSur;
    private JPanel panelDetalleRegistro;
    private JPanel panelDetalleEdicion;
    private JPanel panelEdicionDetalle;
    private JPanel panelTiposRegistro;
    private JPanel panelRegistros;
    private JPanel panelPatrocinios;
    private List<JTextField> tipoNombreFields = new ArrayList<>();
    private List<JTextField> tipoCostoFields = new ArrayList<>();
    private List<JTextField> tipoCupoFields = new ArrayList<>();

    // Registros
    private List<JTextField> regIDFields = new ArrayList<>();
    private List<JTextField> regNickFields = new ArrayList<>();
    private List<JTextField> regCostoFields = new ArrayList<>();
    private List<JTextField> regNombreEdFields = new ArrayList<>();

    // Patrocinios
    private List<JTextField> patNombreFields = new ArrayList<>();
    private List<JTextField> patNivelFields = new ArrayList<>();
    private List<JTextField> patAporteFields = new ArrayList<>();
    private List<JTextField> patEntradasFields = new ArrayList<>();
    
    public ConsultaDeUsuario(ControladorUsuario ICU) {
    	super("Consulta de Usuarios", true, true, true, true);
        this.controlador = ICU;
        setSize(900, 800);
        setLayout(new BorderLayout());
        initComponents();
        setVisible(true);
    }
    private void initComponents() {
    	setLayout(new BorderLayout());
    	JPanel panelSuperior = new JPanel(new FlowLayout());
    	

        // ComboBox de usuarios: le muestro los ids y selecciona uno
        comboUsuarios = new JComboBox<>();
        comboUsuarios.addItem("Selecciona un usuario:");
        List<String> usuarios = controlador.ListarIds();
        for (String u : usuarios) { 
            comboUsuarios.addItem(u);
        }

        // si elige un usuario, llama a la funcion usuario selccionado
        comboUsuarios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                usuarioSeleccionado();
                
            }
        });
        panelSuperior.add(comboUsuarios);
        add(panelSuperior, BorderLayout.NORTH);
        
        JPanel panelInfo = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        panelInfo.setPreferredSize(new Dimension(900, 300));
        
        //creo nomas para ambos
        txtNickname= crearCampo(panelInfo,gbc, "Nickname", 0);
        txtNombre   = crearCampo(panelInfo, gbc, "Nombre:", 1);
        txtMail     = crearCampo(panelInfo, gbc, "Mail:", 2);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        
        //creo el panel que voy a poner en el medio en caso de que sea asistente, por eso lo agrego al panel de info que es el del medio
        panelAsistente = new JPanel(new GridBagLayout());
        GridBagConstraints gbcA = new GridBagConstraints();
        gbcA.insets = new Insets(5, 5, 5, 5);
        gbcA.fill = GridBagConstraints.HORIZONTAL;
        gbcA.weightx = 1.0;

        //los agrego directamente a el panel de asistente
        txtApellido    = crearCampo(panelAsistente, gbcA, "Apellido:", 0);
        txtFechadeNac    = crearCampo(panelAsistente, gbcA, "Fecha Nacimiento:", 1);
        txtIdInstitucion = crearCampo(panelAsistente, gbcA, "Id Institución:", 2);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panelInfo.add(panelAsistente, gbc);

        // creo otro panel para en caso de que sea organizador
        panelOrganizador = new JPanel(new GridBagLayout());
        GridBagConstraints gbcO = new GridBagConstraints();
        gbcO.insets = new Insets(5, 5, 5, 5);
        gbcO.fill = GridBagConstraints.HORIZONTAL;
        gbcO.weightx = 1.0;

        //ahora al panel que cree de organizador le agrego sus respectivos campos (Text fields con sus nombres al lado, para rellenarlos con la info)
        gbcO.gridx = 0;
        gbcO.gridy = 0;
        gbcO.weightx = 0;
        gbcO.fill = GridBagConstraints.NONE;
        panelOrganizador.add(new JLabel("Descripción:"), gbcO);

        // JTextArea con Scroll
        txtDescripcion = new JTextArea(15, 30); // 4 filas, 25 columnas
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setEditable(false); // solo lectura

        scrollDescripcion = new JScrollPane(txtDescripcion);
        scrollDescripcion.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        gbcO.gridx = 1;
        gbcO.gridy = 0;
        gbcO.weightx = 1.0;
        gbcO.weighty = 1.0;
        gbcO.fill = GridBagConstraints.BOTH; // que se expanda vertical y horizontal
        panelOrganizador.add(scrollDescripcion, gbcO);
        txtSitioWeb= crearCampo(panelOrganizador, gbcO, "WebSite", 1);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panelInfo.add(panelOrganizador, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 1;
        JPanel wrapper = new JPanel(new GridBagLayout());
        GridBagConstraints gbcWrapper = new GridBagConstraints();
        gbcWrapper.gridx = 0;
        gbcWrapper.gridy = 0;
        gbcWrapper.weightx = 1.0;
        gbcWrapper.weighty = 1.0;
        gbcWrapper.anchor = GridBagConstraints.CENTER;
        wrapper.add(panelInfo, gbcWrapper);

        add(wrapper, BorderLayout.CENTER);
        
        registroUorganizador= new JLabel();
        panelInfo.add(registroUorganizador, gbc);
        gbc.gridx = 1;
        //ahora, otro combo box para que cuando le muestre la info del asistente u organizador, 
        //pueda mostrarle la list de ediciones o registros, en un combobox, 
        //y luego que pueda elegir una y yo desplegarle la informacion
         lblRegistrosEdiciones = new JLabel();  // etiqueta fija
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0;
        panelInfo.add(lblRegistrosEdiciones, gbc);

        comboRegistrosEdiciones = new JComboBox<>();
        comboRegistrosEdiciones.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarDetalleSeleccionado();
            }
        });
        gbc.gridx = 1; gbc.weightx = 1.0;
        panelInfo.add(comboRegistrosEdiciones, gbc);
       
       
        
    
        usuarioSeleccionado();
        
 
        panelSur = new JPanel(new CardLayout());
        JPanel panelVacio = new JPanel();
        panelSur.add(panelVacio, "Vacio");

     // --- Panel Detalle Registro ---
     panelDetalleRegistro = new JPanel(new GridBagLayout());
     GridBagConstraints gbcc = new GridBagConstraints();
     gbcc.insets = new Insets(3,3,3,3);
     gbcc.fill = GridBagConstraints.HORIZONTAL;
     gbcc.weightx = 1.0;

     txtRegID = crearCampo(panelDetalleRegistro, gbcc, "ID Registro:", 0);
     txtRegTipo = crearCampo(panelDetalleRegistro, gbcc, "Tipo Registro:", 1);
     txtRegNombreEd = crearCampo(panelDetalleRegistro, gbcc, "Nombre Edición:", 2);
     txtRegCosto = crearCampo(panelDetalleRegistro, gbcc, "Costo:", 3);
     txtRegFecha = crearCampo(panelDetalleRegistro, gbcc, "Fecha:", 4);

     panelSur.add(panelDetalleRegistro, "Registro");

     // --- Panel Detalle Edición (con toda la info: campos básicos, tipos, registros y patrocinios) ---
     panelEdicionDetalle = new JPanel(new GridLayout(4,1)); // 4 filas: campos, tipos, registros, patrocinios

     panelDetalleEdicion = new JPanel(new GridBagLayout());
     gbcc.insets = new Insets(3,3,3,3);
     gbcc.fill = GridBagConstraints.HORIZONTAL;
     gbcc.weightx = 1.0;

     txtEdNombre = crearCampo(panelDetalleEdicion, gbcc, "Nombre Edición:", 0);
     txtEdSigla = crearCampo(panelDetalleEdicion, gbcc, "Sigla:", 1);
     txtEdInicio = crearCampo(panelDetalleEdicion, gbcc, "Inicio:", 2);
     txtEdFin = crearCampo(panelDetalleEdicion, gbcc, "Fin:", 3);
     txtEdCiudad = crearCampo(panelDetalleEdicion, gbcc, "Ciudad:", 4);
     txtEdPais = crearCampo(panelDetalleEdicion, gbcc, "País:", 5);

    
     panelTiposRegistro = new JPanel(new GridBagLayout());
     panelRegistros = new JPanel(new GridBagLayout());
     panelPatrocinios = new JPanel(new GridBagLayout());

     // Agregar todas las filas al panel principal de edición
     panelEdicionDetalle.add(panelDetalleEdicion);  // fila 1
     panelEdicionDetalle.add(panelTiposRegistro);   // fila 2
     panelEdicionDetalle.add(panelRegistros);       // fila 3
     panelEdicionDetalle.add(panelPatrocinios);     // fila 4

     // Agregar al CardLayout
     panelSur.add(panelEdicionDetalle, "Edicion");

     // --- Agregar panelSur al layout principal ---
     add(panelSur, BorderLayout.SOUTH);
     panelSur.setPreferredSize(new Dimension(700, 460));
     }

     // Función para limpiar campos de registro
     private void limpiarCamposRegistro() {
         txtRegID.setText("");
         txtRegTipo.setText("");
         txtRegNombreEd.setText("");
         txtRegCosto.setText("");
         txtRegFecha.setText("");
     }
  // Función para limpiar campos de edición
     private void limpiarCamposEdicion() {
         txtEdNombre.setText("");
         txtEdSigla.setText("");
         txtEdInicio.setText("");
         txtEdFin.setText("");
         txtEdCiudad.setText("");
         txtEdPais.setText("");
     }

        
        
        
        
        
        
    
    //funcion para cada vez que quiera crear un cada uno de los JText fields, le paso el nombre de la etiqeuta, fila en la que lo pondre y voy agregando los Jtext fields y sus Jlabels
    //me devuelve el JText field creaos para esos campos que le pase
    private JTextField crearCampo(JPanel panel,GridBagConstraints gbc, String labelTexto, int fila) {
    	gbc.gridx = 0; 
        gbc.gridy = fila;
        gbc.weightx = 0; // etiqueta no se expande
        gbc.fill = GridBagConstraints.NONE; // no se estira

        JLabel label = new JLabel(labelTexto);
        label.setFont(new Font("Arial", Font.PLAIN, 14)); // fuente consistente
        label.setPreferredSize(new Dimension(120, 25));    // ancho fijo para todas las etiquetas
        panel.add(label, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0; // el JTextField sí ocupa todo el espacio
        gbc.fill = GridBagConstraints.HORIZONTAL; // se estira horizontalmente
        JTextField campo = new JTextField(25);
        campo.setEditable(false);
        panel.add(campo, gbc);
        
        return campo;
    
    }
    
        private void usuarioSeleccionado() {
        	//getteo el usuario seleccionado en el combo box de los id de usuarios, entonces obtengo el id y luego con una funcion su datatype, al cual le pido toda la informacion para mostrar
        	String nickname= (String) comboUsuarios.getSelectedItem();
        	if ((nickname==null)||nickname.equals("Selecciona un usuario:")){
        		limpiarCampos();
        	    panelAsistente.setVisible(false);
        	    panelOrganizador.setVisible(false);
        	    comboRegistrosEdiciones.setVisible(false);
        	    lblRegistrosEdiciones.setVisible(false);
        	    

        	    // ocultar los JTextField
        	    txtNickname.setVisible(false);
        	    txtNombre.setVisible(false);
        	    txtMail.setVisible(false);

        	    // ocultar las etiquetas correspondientes
        	    for (Component c : txtNickname.getParent().getComponents()) {
        	        if (c instanceof JLabel) {
        	            JLabel label = (JLabel) c;
        	            if (label.getText().equals("Nickname") ||
        	                label.getText().equals("Nombre:") ||
        	                label.getText().equals("Mail:")) {
        	                label.setVisible(false);
        	            }
        	        }
        	    }
        	    return;
        	}
        	DTUsuario usuario= controlador.Leer(nickname);
        	comboRegistrosEdiciones.removeAllItems();
        	limpiarCampos();
         
            txtNickname.setVisible(true);
            txtNombre.setVisible(true);
            txtMail.setVisible(true);

            // mostrar las etiquetas
            for (Component c : txtNickname.getParent().getComponents()) {
                if (c instanceof JLabel) {
                    JLabel label = (JLabel) c;
                    if (label.getText().equals("Nickname") ||
                        label.getText().equals("Nombre:") ||
                        label.getText().equals("Mail:")) {
                        label.setVisible(true);
                    }
                }
            
            //estos campos los muestro si o si ya que los tienen ambos
            txtNickname.setText(usuario.getNickname());
            txtNombre.setText(usuario.getNombre());
            txtMail.setText(usuario.getMail());
            
            
            if (usuario instanceof DTAsistente) {
            	DTAsistente asistente= (DTAsistente) usuario;
            	DTInstitucion institucion = this.controlador.getDTInstitucionById(asistente.getIdInstitucion());
            	panelAsistente.setVisible(true);
                panelOrganizador.setVisible(false);
            	
            	txtApellido.setText(asistente.getApellido());
            	txtFechadeNac.setText(asistente.getFechaNac().toString());
            	if (asistente.getIdInstitucion()!=-1) {
            	txtIdInstitucion.setText(institucion.getNombre());
            	}
            	
            	lblRegistrosEdiciones.setText("Registro:");
            	comboRegistrosEdiciones.setEnabled(true);
                comboRegistrosEdiciones.removeAllItems();
                comboRegistrosEdiciones.addItem("Ver informacion:");
                List<DTRegistro> registros= controlador.getRegistrosAsistente(asistente.getNickname());
                for (DTRegistro reg: registros) {
                    comboRegistrosEdiciones.addItem(reg.getNombreEdicion());
                }
                comboRegistrosEdiciones.setVisible(true);
                lblRegistrosEdiciones.setVisible(true);
               
                comboRegistrosEdiciones.setEnabled(true);
            }
            
              else if (usuario instanceof DTOrganizador) {
            	 panelAsistente.setVisible(false);
                 panelOrganizador.setVisible(true);
            	 DTOrganizador organizador= (DTOrganizador) usuario;
            	 txtDescripcion.setText(organizador.getDescripcion());
            	 
            	 txtSitioWeb.setText(organizador.getWebSite() != null ? organizador.getWebSite() : "");
            	 //getteo las ediciones y las agrego en el combo box que cree en el principal para esto
            	    lblRegistrosEdiciones.setText("Edición:");
            	    comboRegistrosEdiciones.removeAllItems();
            	    comboRegistrosEdiciones.addItem("Ver informacion:");
            	    List<String> ediciones= organizador.getEdiciones();
            	    for(String edic:ediciones) {
            	        comboRegistrosEdiciones.addItem(edic);
            	    }
            	    comboRegistrosEdiciones.setEnabled(true);
            	    comboRegistrosEdiciones.setVisible(true);
            	    lblRegistrosEdiciones.setVisible(true);
            	  
              }}
            	
            
        	
}
        
        private void mostrarDetalleSeleccionado() {
        	String nickname = (String) comboUsuarios.getSelectedItem();     
        	if (nickname==null) return;
        	
        	DTUsuario dt= controlador.Leer(nickname);
        	String seleccionado = (String) comboRegistrosEdiciones.getSelectedItem();
        	if (seleccionado==null|| seleccionado.equals("Ver informacion:")) {
                ((CardLayout)panelSur.getLayout()).show(panelSur, "Vacio"); // Por defecto
                limpiarCamposRegistro();
                limpiarCamposEdicion();
                return;
        	}
        	
     
        	
        	if (dt instanceof DTAsistente) {
        		limpiarCamposRegistro();
        		try {
        			
        			List<DTRegistro> registros = this.controlador.getRegistrosAsistente(nickname);
        			DTRegistro registrosDeAsistenteSeleccionado = null;
        			for (DTRegistro registro : registros)
        				if (registro.getNombreEdicion().equalsIgnoreCase(seleccionado)) {
        					registrosDeAsistenteSeleccionado = registro;
        					break;
        				}
        			
        			if (registrosDeAsistenteSeleccionado == null)
        				throw new IllegalArgumentException("El registro seleccionado no existe.");
        			
        			txtRegID.setText(String.valueOf(registrosDeAsistenteSeleccionado.getId()));
                    txtRegTipo.setText(String.valueOf(registrosDeAsistenteSeleccionado.getIdTipoRegistro()));
                    txtRegNombreEd.setText(registrosDeAsistenteSeleccionado.getNombreEdicion());
                    txtRegCosto.setText("$" + registrosDeAsistenteSeleccionado.getCosto());
                    txtRegFecha.setText(registrosDeAsistenteSeleccionado.getFecha().toString());

                    // Mostrar panel registro
                    ((CardLayout) panelSur.getLayout()).show(panelSur, "Registro");

        		} catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error al obtener el registro: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }

        		
        	}
         else if (dt instanceof DTOrganizador) {
        	 DTEdicionExtendido edicion = controlador.ObtenerDTExtendidoEdicion(seleccionado);
        	    if (edicion == null) {
        	        JOptionPane.showMessageDialog(this, "No se encontró información para la edición seleccionada.", "Error", JOptionPane.ERROR_MESSAGE);
        	        return;
        	    }

        	    // Limpiar panelEdicionDetalle
        	    panelEdicionDetalle.removeAll();

        	    // --- Panel Edición ---
        	    JPanel panelInfoEdicion = new JPanel();
        	    panelInfoEdicion.setLayout(new BoxLayout(panelInfoEdicion, BoxLayout.Y_AXIS));
        	    panelInfoEdicion.setBorder(BorderFactory.createTitledBorder("Edición"));
        	    JTextArea areaEdicion = new JTextArea(
        	        "Nombre: " + edicion.getNombre() + "\n" +
        	        "Sigla: " + edicion.getSigla() + "\n" +
        	        "Periodo: " + edicion.getInicio() + " - " + edicion.getFin() + "\n" +
        	        "Ubicación: " + edicion.getCiudad() + ", " + edicion.getPais()
        	    );
        	    areaEdicion.setEditable(false);
        	    areaEdicion.setLineWrap(true);
        	    areaEdicion.setWrapStyleWord(true);
        	    panelInfoEdicion.add(areaEdicion);

        	    // --- Panel Patrocinios ---
        	    JPanel panelPat = new JPanel();
        	    panelPat.setLayout(new BoxLayout(panelPat, BoxLayout.Y_AXIS));
        	    panelPat.setBorder(BorderFactory.createTitledBorder("Patrocinios"));
        	    for (DTPatrocinio pat : edicion.getPatrocinios()) {
        	        JTextArea areaPat = new JTextArea(
        	            "Institución: " + pat.getNombreInstitucion() + "\n" +
        	            "Nivel: " + pat.getNivel() + "\n" +
        	            "Aporte: " + pat.getAporte() + "\n" +
        	            "Entradas: " + pat.getMaxEntradasPatrocinadas()
        	        );
        	        areaPat.setEditable(false);
        	        areaPat.setLineWrap(true);
        	        areaPat.setWrapStyleWord(true);
        	        panelPat.add(areaPat);
        	        panelPat.add(Box.createVerticalStrut(5)); // separación entre patrocinios
        	    }

        	    // --- Panel Registros ---
        	    JPanel panelRegs = new JPanel();
        	    panelRegs.setLayout(new BoxLayout(panelRegs, BoxLayout.Y_AXIS));
        	    panelRegs.setBorder(BorderFactory.createTitledBorder("Registros"));
        	    for (DTRegistro reg : edicion.getRegistros()) {
        	        JTextArea areaReg = new JTextArea(
        	            "ID: " + reg.getId() + "\n" +
        	            "Asistente: " + reg.getNicknameAsistente() + "\n" +
        	            "Costo: $" + reg.getCosto() + "\n" +
        	            "Edición: " + reg.getNombreEdicion()
        	        );
        	        areaReg.setEditable(false);
        	        areaReg.setLineWrap(true);
        	        areaReg.setWrapStyleWord(true);
        	        panelRegs.add(areaReg);
        	        panelRegs.add(Box.createVerticalStrut(5));
        	    }

        	    // --- Panel Tipos de Registro ---
        	    JPanel panelTipos = new JPanel();
        	    panelTipos.setLayout(new BoxLayout(panelTipos, BoxLayout.Y_AXIS));
        	    panelTipos.setBorder(BorderFactory.createTitledBorder("Tipos de Registro"));
        	    for (DTTipoRegistro tipo : edicion.getTiposRegistro()) {
        	        JTextArea areaTipo = new JTextArea(
        	            "Nombre: " + tipo.getNombre() + "\n" +
        	            "Costo: $" + tipo.getCosto() + "\n" +
        	            "Cupo: " + tipo.getCupo()
        	        );
        	        areaTipo.setEditable(false);
        	        areaTipo.setLineWrap(true);
        	        areaTipo.setWrapStyleWord(true);
        	        panelTipos.add(areaTipo);
        	        panelTipos.add(Box.createVerticalStrut(5));
        	    }
        	    panelInfoEdicion.setMaximumSize(new Dimension(Integer.MAX_VALUE, panelInfoEdicion.getPreferredSize().height));
        	    panelPat.setMaximumSize(new Dimension(Integer.MAX_VALUE, panelPat.getPreferredSize().height));
        	    panelRegs.setMaximumSize(new Dimension(Integer.MAX_VALUE, panelRegs.getPreferredSize().height));
        	    panelTipos.setMaximumSize(new Dimension(Integer.MAX_VALUE, panelTipos.getPreferredSize().height));
        	    // --- Agregar todos los paneles al panelEdicionDetalle ---
        	    panelEdicionDetalle.setLayout(new BoxLayout(panelEdicionDetalle, BoxLayout.Y_AXIS));
        	    panelEdicionDetalle.add(panelInfoEdicion);
        	    panelEdicionDetalle.add(panelPat);
        	    panelEdicionDetalle.add(panelRegs);
        	    panelEdicionDetalle.add(panelTipos);

        	    // Refrescar y mostrar
        	    panelEdicionDetalle.revalidate();
        	    panelEdicionDetalle.repaint();
        	    ((CardLayout) panelSur.getLayout()).show(panelSur, "Edicion");}
       
        }
        
        	private void limpiarCampos() {
        		txtNickname.setText("");
        		txtNombre.setText("");
        		txtMail.setText("");
        		txtApellido.setText("");
        		txtFechadeNac.setText("");
        		txtIdInstitucion.setText("");
        		txtDescripcion.setText("");
        		txtSitioWeb.setText("");       		
        	}
}
    


    


    





