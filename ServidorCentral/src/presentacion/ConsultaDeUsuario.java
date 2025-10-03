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
import java.util.List;

public class ConsultaDeUsuario extends JInternalFrame{
	private ControladorUsuario controlador;
	//para mostrar los nicknames de los usuarios mismos a elegir
    private JComboBox<String> comboUsuarios;
    //para mostrar los ids de los registros o ids d ediciones dependiendo que DT sea
    private JComboBox<String> comboRegistrosEdiciones;
    private JTextArea detalleArea;
    private JLabel lblRegistrosEdiciones;
    
    //panel para asistente y organizador
    private JPanel panelAsistente, panelOrganizador, panelSur;
    //para mostrar todos los datos (excepto la info del registro y edicion em caso de ser seleccionadods)
    private JTextField txtNickname, txtNombre, txtMail, txtApellido, txtFechadeNac,txtIdInstitucion, txtDescripcion, txtSitioWeb;
    private JLabel registroUorganizador;
    private JButton botonCancelar;
    
    public ConsultaDeUsuario(ControladorUsuario ICU) {
    	super("Consulta de Usuarios", true, true, true, true);
        this.controlador = ICU;
        setSize(700, 600);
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
        txtDescripcion = crearCampo(panelOrganizador, gbcO, "Descripción:", 0);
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

        // Inicialmente lo dejamos deshabilitado
        comboRegistrosEdiciones.setEnabled(false);
       
        
        
        //y esta es la parte donde mostrare la info
        detalleArea = new JTextArea(10,50);
        detalleArea.setEditable(false);
        detalleArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollDetalle = new JScrollPane(detalleArea);
        panelAsistente.setVisible(false);
        panelOrganizador.setVisible(false);
        comboRegistrosEdiciones.setVisible(false);
        lblRegistrosEdiciones.setVisible(false);
        detalleArea.setVisible(false);
        
       
        
    
        usuarioSeleccionado();
        
        panelSur= new JPanel(new BorderLayout());
        panelSur.add(scrollDetalle,BorderLayout.CENTER);
        panelSur.setPreferredSize(new Dimension(700,200));
        
        JPanel panelBotones= new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton botonCerrar= new JButton("Cerrar");
        panelBotones.add(botonCerrar);
        
        panelSur.add(panelBotones,BorderLayout.SOUTH);
        add(panelSur,BorderLayout.SOUTH);
        
        botonCerrar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		dispose();
        	}
        });
        
        
        
        
        
    }
    //funcion para cada vez que quiera crear un cada uno de los JText fields, le paso el nombre de la etiqeuta, fila en la que lo pondre y voy agregando los Jtext fields y sus Jlabels
    //me devuelve el JText field creaos para esos campos que le pase
    private JTextField crearCampo(JPanel panel,GridBagConstraints gbc, String label, int fila) {
    	gbc.gridx = 0; gbc.gridy = fila;
        gbc.weightx = 0; // etiqueta no se expande
        panel.add(new JLabel(label), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0; // el JTextField sí ocupa todo el espacio
        JTextField campo = new JTextField(25);
        campo.setEditable(false);
        gbc.fill = GridBagConstraints.HORIZONTAL; // rellena horizontalmente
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
        	    detalleArea.setVisible(false);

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
            detalleArea.setText("");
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
                detalleArea.setVisible(true); 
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
            	    detalleArea.setVisible(true); 

              }}
            	
            
        	
}
        
        private void mostrarDetalleSeleccionado() {
        	String nickname = (String) comboUsuarios.getSelectedItem();     
        	if (nickname==null) return;
        	
        	DTUsuario dt= controlador.Leer(nickname);
        	String seleccionado = (String) comboRegistrosEdiciones.getSelectedItem();
        	if (seleccionado==null)
        		return;
        	
        	if (seleccionado.equals("Ver informacion:")) {
        		detalleArea.setText("");
        		return;
        	}
        	
        	StringBuilder sb= new StringBuilder();
        	
        	if (dt instanceof DTAsistente) {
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
        			
                    sb.append("\n--- Detalle del Registro ---\n");
                    sb.append("ID Registro: ").append(registrosDeAsistenteSeleccionado.getId()).append("\n");
                    sb.append("ID Tipo de Registro: ").append(registrosDeAsistenteSeleccionado.getIdTipoRegistro()).append("\n");
                    sb.append("Nickname Asistente: ").append(registrosDeAsistenteSeleccionado.getNicknameAsistente()).append("\n");
                    sb.append("Nombre de la Edición: ").append(registrosDeAsistenteSeleccionado.getNombreEdicion()).append("\n");
                    sb.append("Costo: $").append(registrosDeAsistenteSeleccionado.getCosto()).append("\n");
                    sb.append("Fecha: ").append(registrosDeAsistenteSeleccionado.getFecha()).append("\n");
                } catch (NumberFormatException ex) {
                    sb.append("Error: el id de registro no es válido.\n");
                }
        		detalleArea.setText(sb.toString());
        	}
         else if (dt instanceof DTOrganizador) {
            DTEdicionExtendido edicion = controlador.ObtenerDTExtendidoEdicion(seleccionado);
            if (edicion==null) {
            	detalleArea.setText("No se encontró información para la edición seleccionada.");
            }
            sb.append("\n--- Detalle Edicion ---\n");
            sb.append("Nombre: ").append(edicion.getNombre()).append("\n");
            sb.append("Estado: ").append(edicion.getEstado()).append("\n");
            sb.append("Sigla: ").append(edicion.getSigla()).append("\n");
            sb.append("Inicio: ").append(edicion.getInicio()).append("\n");
            sb.append("Fin: ").append(edicion.getFin()).append("\n");
            sb.append("Ciudad: ").append(edicion.getCiudad()).append("\n");
            sb.append("Pais: ").append(edicion.getPais()).append("\n");
            sb.append("Organizador: ").append(edicion.getOrganizador()).append("\n");

            
            sb.append("\n--- Tipos de Registro (nicknames) ---\n");
            for (DTTipoRegistro tipo : edicion.getTiposRegistro()) {
            	sb.append("Nombre: ").append(tipo.getNombre()).append("\n");
                sb.append("Costo: ").append(tipo.getCosto()).append("\n");
                sb.append("Cupos: ").append(tipo.getCupo()).append("\n");
                sb.append("------------\n");
            }
       
            sb.append("\n--- Registros ---\n");
            for (DTRegistro reg : edicion.getRegistros()) {
                sb.append("ID registro: ").append(reg.getId()).append("\n");
                sb.append("nickname Asistente: ").append(reg.getNicknameAsistente()).append("\n");
                sb.append("Costo: ").append(reg.getCosto()).append("\n");
                sb.append("NombreEdicion: ").append(reg.getNombreEdicion()).append("\n");
                sb.append("------------\n");
            }

           
            sb.append("\n--- Patrocinios ---\n");
            for (DTPatrocinio pat : edicion.getPatrocinios()) {
                sb.append("Nombre institucion: ").append(pat.getNombreInstitucion()).append("\n");
                sb.append("Nivel: ").append(pat.getNivel()).append("\n");
                sb.append("Aporte: ").append(pat.getAporte()).append("\n");
                sb.append("Entradas patrocinadas: ").append(pat.getMaxEntradasPatrocinadas()).append("\n");
                sb.append("------------\n");
            }
            detalleArea.setText(sb.toString());

        }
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
    


    


    





