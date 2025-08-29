package presentacion;
import javax.swing.*;

import datatypes.DTAsistente;
import datatypes.DTEdicionExtendido;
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
            	
            	//List<Integer> registros= asistente.getRegistros();
            	List<DTRegistro> registros= controlador.getRegistrosAsistente(asistente.getNickname());
            	for (DTRegistro reg: registros) {
            		//comboRegistrosEdiciones.addItem(Integer.toString(reg));
            		comboRegistrosEdiciones.addItem(Integer.toString(reg.getId()));
            		
            	}
             } else if (usuario instanceof DTOrganizador) {
            	 DTOrganizador organizador= (DTOrganizador) usuario;
            	 StringBuilder txtInfo2= new StringBuilder();
            	 txtInfo2.append("Nickname:").append(organizador.getNickname()).append("\n");
            	 txtInfo2.append("Nombre:").append(organizador.getNombre()).append("\n");
            	 txtInfo2.append("Mail:").append(organizador.getMail()).append("\n");
            	 txtInfo2.append("Descripcion:").append(organizador.getDescripcion()).append("\n");
            	 if(organizador.getWebSite()!=null) {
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
        
        private void mostrarDetalleSeleccionado() {
        	String nickname= (String) comboUsuarios.getSelectedItem();     
        	if (nickname==null) return;
        	
        	DTUsuario dt= controlador.Leer(nickname);
        	String seleccionado= (String)comboRegistrosEdiciones.getSelectedItem();
        	if (seleccionado==null)return;
        	
        	StringBuilder sb= new StringBuilder(detalleArea.getText());
        	
        	if (dt instanceof DTAsistente) {
        		DTRegistro registro= controlador.getRegistrobyId(Integer.parseInt(seleccionado));
        		StringBuilder s = new StringBuilder();

        	    s.append("\n--- Detalle del Registro ---\n");
        	    s.append("ID Registro: ").append(registro.getId()).append("\n");
        	    s.append("ID Patrocinio: ").append(registro.getIdPatrocinio()).append("\n");
        	    s.append("ID Tipo de Registro: ").append(registro.getIdTipoRegistro()).append("\n");
        	    s.append("Nickname Asistente: ").append(registro.getNicknameAsistente()).append("\n");
        	    s.append("Nombre de la Edición: ").append(registro.getNombreEdicion()).append("\n");
        	    s.append("Costo: $").append(registro.getCosto()).append("\n");
        	    s.append("Fecha: ").append(registro.getFecha()).append("\n");

        	    sb.append(s);
        	    detalleArea.setText(sb.toString());
        	}
         else if (dt instanceof DTOrganizador) {
            DTEdicionExtendido edicion = controlador.ObtenerDTExtendidoEdicion(seleccionado);
            sb.append("\n--- Detalle Edicion ---\n");
            sb.append("Nombre: ").append(edicion.getNombre()).append("\n");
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
                sb.append("ID: ").append(reg.getId()).append("\n");
                sb.append("Costo: ").append(reg.getCosto()).append("\n");
                sb.append("NombreEdicion: ").append(reg.getNombreEdicion()).append("\n");
                sb.append("------------\n");
            }

           
            sb.append("\n--- Patrocinios ---\n");
            for (DTPatrocinio pat : edicion.getPatrocinios()) {
                sb.append("ID: ").append(pat.getId()).append("\n");
                sb.append("Nivel: ").append(pat.getNivel()).append("\n");
                sb.append("Aporte: ").append(pat.getAporte()).append("\n");
                sb.append("------------\n");
            }

        }
    }
        }
    


    




