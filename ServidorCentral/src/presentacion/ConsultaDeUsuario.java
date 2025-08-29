package presentacion;
import javax.swing.*;

import datatypes.DTAsistente;
import datatypes.DTOrganizador;
import datatypes.DTUsuario;
import logica.ControladorUsuario;

import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ConsultaDeUsuario extends JInternalFrame{
	private ControladorUsuario controlador;
    private JComboBox<String> comboUsuarios;
    private JComboBox<String> comboRegistrosEdiciones;
    private JTextArea detalleArea;

    
    public ConsultaDeUsuario(ControladorUsuario ICU) {
    	super("Consulta de Usuarios", true, true, true, true);
        this.controlador = ICU;
        setSize(700, 500);
        setLayout(new BorderLayout());
        initComponents();
        setVisible(true);
    }
    private void initComponents() {
    	JPanel panelSuperior = new JPanel(new FlowLayout());

        // ComboBox de usuarios: le muestro los ids y selecciona uno
        comboUsuarios = new JComboBox<>();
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
        
        panelSuperior.add(new JLabel("Selecciona un Usuario:"));
        panelSuperior.add(comboUsuarios);
        
        
        //ahora, otro combo box para que cuando le muestre la info del asistente u organizador, 
        //pueda mostrarle la list de ediciones o registros, en un combobox, 
        //y luego que pueda elegir una y yo desplegarle la informacion
        comboRegistrosEdiciones = new JComboBox<>();
        comboRegistrosEdiciones.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarDetalleSeleccionado();
            }
        });
        
        panelSuperior.add(comboRegistrosEdiciones);
        
        //y esta es la parte donde mostrare la info
        detalleArea = new JTextArea();
        detalleArea.setEditable(false);
        detalleArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollDetalle = new JScrollPane(detalleArea);

        add(panelSuperior, BorderLayout.NORTH);
        add(scrollDetalle, BorderLayout.CENTER);
        
        }
        private void usuarioSeleccionado() {
        	String nickname= (String) comboUsuarios.getSelectedItem();
        	if (nickname==null) return;
        	DTUsuario usuario= controlador.Leer(nickname);
        	comboRegistrosEdiciones.removeAllItems();
            detalleArea.setText("");
            
            if (usuario instanceof DTAsistente) {
            	DTAsistente asistente= (DTAsistente) usuario;
            	
            	// muestro la info del asistente, incluyendo registros (muestro solo sus ids???)
            	StringBuilder txtInfo= new StringBuilder();
            	txtInfo.append("Nickname: ").append(asistente.getNickname()).append("\n");
            	txtInfo.append("Nombre: ").append(asistente.getNombre()).append("\n");
            	txtInfo.append("Mail: ").append(asistente.getMail()).append("\n");
            	txtInfo.append("Apellido: ").append(asistente.getApellido()).append("\n");
            	txtInfo.append("Fecha de nacimiento:").append(asistente.getFechaNac()).append("\n");
            	if (asistente.getIdInstitucion()!=-1) {
            	txtInfo.append("ID Institucion:").append(asistente.getIdInstitucion()).append("\n");
            	}
            	detalleArea.setText(txtInfo.toString());
            	
            	List<Integer> registros= asistente.getRegistros();
            	for (Integer reg: registros) {
            		comboRegistrosEdiciones.addItem(Integer.toString(reg));
            	}
             } else if (usuario instanceof DTOrganizador) {
            	 DTOrganizador organizador= (DTOrganizador) usuario;
            	 StringBuilder txtInfo2= new StringBuilder();
            	 txtInfo2.append("Nickname:").append(organizador.getNickname()).append("\n");
            	 txtInfo2.append("Nombre:").append(organizador.getNombre()).append("\n");
            	 txtInfo2.append("Mail:").append(organizador.getMail()).append("\n");
            	 txtInfo2.append("Descripcion:").append(organizador.getDescripcion()).append("\n");
            	 if(organizador.getDescripcion()!=null) {
            		 txtInfo2.append("Sitio Web:").append(organizador.getWebSite()).append("\n");
            	 }
            	 // pongo aca tb las ediciones?
            	 detalleArea.setText(txtInfo2.toString());
            	 List<String> ediciones= organizador.getEdiciones();
            	 for(String edic:ediciones) {
            		 comboRegistrosEdiciones.addItem(edic);
            	 }
            	 
             }
           
            
        	}
        
        private void mostrarDetalleSeleccionado() {}
    }


    




