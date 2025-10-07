package presentacion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import datatypes.DTAsistente;
import datatypes.DTEvento;
import datatypes.DTPatrocinio;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.DTUsuario;
import logica.ControladorPatrocinioInstitucion;
import logica.ControladorUsuario;
import logica.Factory;

@SuppressWarnings("serial")
public class ConsultaDeRegistro extends JInternalFrame{
	private ControladorUsuario ctrluser;
	private ControladorPatrocinioInstitucion ctrlPatrInst;
	
	/**
	 * Este es el id de patrocinio que se usa en caso de que NO
	 * exista un patrocinio.
	 */
	private final int NO_PATROCINIO = -1;
	
	private JComboBox<Object> comboUsuarios;
	private JComboBox<Object> comboRegistros;
	private JLabel lblUsuarios;
	private JLabel lblRegistros;
	private JLabel lblinfoReg;
	private JTextArea areaInfoReg;
	private JScrollPane scrollarea;
	private JButton BotonCerrar;
	
	
	public ConsultaDeRegistro(ControladorUsuario ctrlu) {
		ctrluser = ctrlu;
		this.ctrlPatrInst = Factory.getInstance().getControladorPatrocinioInstitucion();
		setTitle("Consulta de registro");
		setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setClosable(true);
        setMaximizable(true);
        setResizable(true);
        setIconifiable(true);
		setSize(350, 350);
		JPanel panel = new JPanel(new GridBagLayout());
		GridBagConstraints gridC = new GridBagConstraints();
		gridC.weightx = 1.0;
		gridC.fill = GridBagConstraints.HORIZONTAL;
		gridC.anchor = GridBagConstraints.NORTH;
		gridC.insets = new Insets(5, 5, 5, 5);
		
		lblUsuarios = new JLabel("Usuarios:");
		gridC.gridy = 0;
		gridC.gridwidth = 2;
		
		panel.add(lblUsuarios,gridC);
		
		comboUsuarios = new JComboBox<Object>();
		Map<String,DTUsuario> users = ctrluser.Listar();
		comboUsuarios.removeAllItems();
        comboUsuarios.addItem( "seleccionar usuario");
		for(DTUsuario user: users.values()) {
			comboUsuarios.addItem(user);
		}
		

		comboUsuarios.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Object select = comboUsuarios.getSelectedItem();
				if(select instanceof DTUsuario ) {
					InicializarRegistros(e);
				}

				
			}
		});
		gridC.gridy=1;
		gridC.gridwidth=2;
		panel.add(comboUsuarios,gridC);
		
		

		lblRegistros = new JLabel("Registros del usuario: ");
		gridC.gridy =2;
		gridC.gridwidth = 2;
		panel.add(lblRegistros,gridC);
		
		comboRegistros = new JComboBox<	Object>();
		gridC.gridy=3;
		gridC.weightx = 1.0;
		gridC.gridwidth=2;
		panel.add(comboRegistros,gridC);
		
		areaInfoReg = new JTextArea(4,10);
		areaInfoReg.setEditable(false);
		gridC.fill = GridBagConstraints.HORIZONTAL;
		
		areaInfoReg .setLineWrap(true);       // que el texto haga wrap
		areaInfoReg .setWrapStyleWord(true);
		areaInfoReg .setEditable(false);

		
		JScrollPane scrollarea = new JScrollPane(areaInfoReg );

		// 3. GridBagConstraints para que ocupe espacio
		GridBagConstraints gridd = new GridBagConstraints();
		gridd.insets = new Insets(5,5,5,5);
		gridd.gridy = 4;
		gridd.gridwidth = 2;
		gridd.weightx = 1.0;
		gridd.weighty = 0.75;
		gridd.fill = GridBagConstraints.BOTH;
		panel.add(areaInfoReg, gridd);
		
		GridBagConstraints gridboton = new GridBagConstraints();
		gridboton.insets = new Insets(5,5,5,5);
		gridboton.gridy = 5;
		gridboton.gridwidth = 2;
		gridboton.weightx = 1.0;
		gridboton.anchor = GridBagConstraints.CENTER;
		gridboton.fill = GridBagConstraints.NONE;
		BotonCerrar = new JButton("Cerrar");
        gridC.weightx = 1.0;
		panel.add(BotonCerrar,gridboton);
		
		BotonCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		
	
		
		add(panel);
		setVisible(true);
		
	}
	
	private void InicializarRegistros(ActionEvent e) {
		comboRegistros.removeAllItems();
		areaInfoReg.setText("");
		DTUsuario seleccionado = (DTUsuario)comboUsuarios.getSelectedItem();
		
		if(seleccionado instanceof DTAsistente) {
			
			List<DTRegistro> regs = ctrluser.getRegistrosAsistente(seleccionado.getNickname());
			if(!regs.isEmpty()) {
				comboRegistros.addItem( "seleccionar Registro");
				for(DTRegistro reg: regs) {
					comboRegistros.addItem(reg);
				}
				
				
				
				
		
				
				for (ActionListener al : comboRegistros.getActionListeners()) {
					
	                comboRegistros.removeActionListener(al);
	            }
				
				
				comboRegistros.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent ev) {
						Object select = comboRegistros.getSelectedItem();
	                    
	                    if (select instanceof DTRegistro) {
	                        MostrarInfoRegistro(ev,(DTRegistro)select);
	                    } else {
	                        areaInfoReg.setText(""); // Si está en "Seleccionar registro", no mostrar nada
	                    }
						
						
					}
				});
				
				
				
			}else {
				JOptionPane.showMessageDialog(this,"El asistente no tiene registros asociados","Consulta de registro",JOptionPane.INFORMATION_MESSAGE);
				
			}
			
			
		}else {
			JOptionPane.showMessageDialog(this,"El usuario es un organizador y no tiene registros asociados","Consulta de registro",JOptionPane.INFORMATION_MESSAGE);
		}
		
	}
	private void MostrarInfoRegistro(ActionEvent ev, DTRegistro select) {
		if(select == null)
			return;
		
		areaInfoReg.setText("");
		
		StringBuilder sb = new StringBuilder();
		sb.append(" Detalles del registo a: ").append(select.getNombreEdicion()).append("\n");
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		sb.append(" Fecha : ").append(select.getFecha().format(formatter)).append("\n");
		sb.append(" Costo : ").append(select.getCosto()).append("\n");
		DTTipoRegistro d = (DTTipoRegistro)ctrluser.ObtenerdtTipoRegistroId(select.getIdTipoRegistro());
		sb.append(" Tipo: ").append(d.getNombre() + "\n");
		
		if (select.getIdPatrocinio() != this.NO_PATROCINIO) {
			DTPatrocinio patrocinio = this.ctrlPatrInst.ObtenerPatrocinioPorId(select.getIdPatrocinio());
			String infoPatrocinio = "El asistnete esta usando un patrocionio con nivel " + patrocinio.getNivel().toString() 
					+ " de la institucion " + patrocinio.getNombreInstitucion();
			
			sb.append(infoPatrocinio);
		}
		
		areaInfoReg.setText(sb.toString());	
	}	
}
