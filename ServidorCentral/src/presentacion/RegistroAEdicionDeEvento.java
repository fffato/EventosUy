package presentacion;

import javax.swing.*;

import datatypes.DTAsistente;
import datatypes.DTDatosRegistroAEdicionDeEvento;
import datatypes.DTEdicion;
import datatypes.DTEvento;
import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;
import excepciones.AsistenteYaEstaRegistradoException;
import excepciones.NoHayCuposTipoRegistroException;
import logica.ControladorEvento;
import logica.Factory;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;

public class RegistroAEdicionDeEvento extends JInternalFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JButton btnAceptar, btnCancelar;
    private JComboBox<DTEvento> comboEventos;
    private JComboBox<DTEdicion> comboEdiciones;
    private JComboBox<DTTipoRegistro> comboTiposRegistro;
    private JComboBox<DTAsistente> comboAsistentes;
    
    DTDatosRegistroAEdicionDeEvento datos;
    ControladorEvento controlador;

    public RegistroAEdicionDeEvento() {
        super("Registro a edición de evento", true, true, true, true);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setSize(750, 350);
        
        obtenerControlador();
        this.datos = controlador.GetDatosRegistroAEdicionDeEvento();

        JPanel panel = new JPanel(new GridBagLayout());
        Insets padding = new Insets(5, 5, 5, 5);

        JLabel lblEventos = new JLabel("Eventos:");
        GridBagConstraints gbcLblEventos = new GridBagConstraints();
        gbcLblEventos.gridx = 0;
        gbcLblEventos.gridy = 0;
        gbcLblEventos.gridwidth = 2;
        gbcLblEventos.insets = padding;
        gbcLblEventos.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lblEventos, gbcLblEventos);

        comboEventos = getComboEventos();
        comboEventos.addActionListener(this);
        GridBagConstraints gbcComboEventos = new GridBagConstraints();
        gbcComboEventos.gridx = 0;
        gbcComboEventos.gridy = 1;
        gbcComboEventos.gridwidth = 2;
        gbcComboEventos.weightx = 1.0;
        gbcComboEventos.insets = padding;
        gbcComboEventos.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comboEventos, gbcComboEventos);

        JLabel lblEdiciones = new JLabel("Ediciones del evento:");
        GridBagConstraints gbcLblEdiciones = new GridBagConstraints();
        gbcLblEdiciones.gridx = 0;
        gbcLblEdiciones.gridy = 2;
        gbcLblEdiciones.gridwidth = 2;
        gbcLblEdiciones.insets = padding;
        gbcLblEdiciones.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lblEdiciones, gbcLblEdiciones);

        comboEdiciones = getComboEdiciones();
        comboEdiciones.addActionListener(this);
        GridBagConstraints gbcComboEdiciones = new GridBagConstraints();
        gbcComboEdiciones.gridx = 0;
        gbcComboEdiciones.gridy = 3;
        gbcComboEdiciones.gridwidth = 2;
        gbcComboEdiciones.insets = padding;
        gbcComboEdiciones.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comboEdiciones, gbcComboEdiciones);

        JLabel lblTiposRegistro = new JLabel("Tipos de registro:");
        GridBagConstraints gbcLblTiposRegistro = new GridBagConstraints();
        gbcLblTiposRegistro.gridx = 0;
        gbcLblTiposRegistro.gridy = 4;
        gbcLblTiposRegistro.insets = padding;
        gbcLblTiposRegistro.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lblTiposRegistro, gbcLblTiposRegistro);

        JLabel lblAsistentes = new JLabel("Asistentes:");
        GridBagConstraints gbcLblAsistentes = new GridBagConstraints();
        gbcLblAsistentes.gridx = 1;
        gbcLblAsistentes.gridy = 4;
        gbcLblAsistentes.insets = padding;
        gbcLblAsistentes.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lblAsistentes, gbcLblAsistentes);

        comboTiposRegistro = getComboTiposRegistro();
        GridBagConstraints gbcComboTipos = new GridBagConstraints();
        gbcComboTipos.gridx = 0;
        gbcComboTipos.gridy = 5;
        gbcComboTipos.insets = padding;
        gbcComboTipos.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comboTiposRegistro, gbcComboTipos);

        comboAsistentes = getComboAsistentes();
        GridBagConstraints gbcComboAsistentes = new GridBagConstraints();
        gbcComboAsistentes.gridx = 1;
        gbcComboAsistentes.gridy = 5;
        gbcComboAsistentes.insets = padding;
        gbcComboAsistentes.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comboAsistentes, gbcComboAsistentes);

        btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(this);
        GridBagConstraints gbcBtnAceptar = new GridBagConstraints();
        gbcBtnAceptar.gridx = 0;
        gbcBtnAceptar.gridy = 6;
        gbcBtnAceptar.insets = padding;
        panel.add(btnAceptar, gbcBtnAceptar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(this);
        GridBagConstraints gbcBtnCancelar = new GridBagConstraints();
        gbcBtnCancelar.gridx = 1;
        gbcBtnCancelar.gridy = 6;
        gbcBtnCancelar.insets = padding;
        panel.add(btnCancelar, gbcBtnCancelar);
        
        add(panel);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
    	if (e.getSource() == this.comboEventos)
    		comboEventosAction();
    	
    	if ((e.getSource() ==  this.comboEdiciones))
    		comboEdicionesAction();    	
    	
    	if (e.getSource() == this.btnAceptar)
    		btnAceptarAction();
    	
    	if (e.getSource() == this.btnCancelar)
    		btnCancelarAction();
    }
    
    private void comboEventosAction() {
    	this.comboEdiciones.removeAllItems();
    	this.comboTiposRegistro.removeAllItems();
    	this.comboAsistentes.removeAllItems();
    	DTEvento eventoSeleccionado = (DTEvento) this.comboEventos.getSelectedItem();
    	for (String e : eventoSeleccionado.getEdiciones())
    		this.comboEdiciones.addItem(this.datos.getEdiciones().get(e));
    }
    
    private void comboEdicionesAction() {
    	this.comboTiposRegistro.removeAllItems();
    	this.comboAsistentes.removeAllItems();
    	DTEdicion edicionSeleccionada = (DTEdicion) this.comboEdiciones.getSelectedItem();
    	if (edicionSeleccionada == null || edicionSeleccionada.getEstado()!= EstadoEdicion.ACEPTADA) {
    		if(edicionSeleccionada!=null) {
	    		JOptionPane.showMessageDialog(this, 
	    				"La edicion se encuentra en estado " +edicionSeleccionada.getEstado().toString(),"Estado de edición",
	    				JOptionPane.INFORMATION_MESSAGE
	    			);    	
    		 }
    		return;
    	}
    	for (int idTipoRegistro : edicionSeleccionada.getTiposRegistro()) {
    		this.comboTiposRegistro.addItem(this.datos.getTiposDeRegistro().get(idTipoRegistro));
    	}

    	
    	this.comboAsistentes.removeAllItems();
    	for (DTAsistente a : datos.getAsistentes().values())
    		this.comboAsistentes.addItem(a);
    }
    
    public void btnAceptarAction() {
    	String nicknameAsistente = ((DTAsistente) this.comboAsistentes.getSelectedItem()).getNickname();
    	String nombreEdicion = ((DTEdicion) this.comboEdiciones.getSelectedItem()).getNombre();
    	DTTipoRegistro tipoRegistro = (DTTipoRegistro) this.comboTiposRegistro.getSelectedItem();
    	int idTipoRegistro = tipoRegistro.getId();
    	
    	try {
			this.controlador.AltaRegistroAEvento(nicknameAsistente, nombreEdicion, idTipoRegistro, LocalDateTime.now(), tipoRegistro.getCosto());
			JOptionPane.showMessageDialog(this, 
				"El Registro a Evento se dio de alta correctamente",
				"Registro a edicion de evento",
				JOptionPane.INFORMATION_MESSAGE
			);
		}catch(NoHayCuposTipoRegistroException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Registro a edicion de evento", JOptionPane.ERROR_MESSAGE);
		}catch(AsistenteYaEstaRegistradoException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage(), "Registro a edicion de evento", JOptionPane.ERROR_MESSAGE);
		}
    }
    
    public void btnCancelarAction() {
    	dispose();
    }

    public JButton getBtnAceptar() { return btnAceptar; }
    public JButton getBtnCancelar() { return btnCancelar; }
    
    public JComboBox<DTEvento> getComboEventos() {
    	DTEvento[] eventos = new DTEvento[datos.getEventos().values().size()];
    	eventos = datos.getEventos().values().toArray(eventos);
    	JComboBox<DTEvento> comboEventos = new JComboBox<>(eventos);
    	comboEventos.setRenderer(new DefaultListCellRenderer() {
			@Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                if (value instanceof DTEvento e) {
                    setText(e.getNombre() + " (" + e.getSigla() + ")" + " - " + e.getDescripcion());
                }
                return this;
            }
        });
    	return comboEventos;
    }
    
    public JComboBox<DTEdicion> getComboEdiciones() {
    	JComboBox<DTEdicion> comboEdiciones = new JComboBox<>();
    	comboEdiciones.setRenderer(new DefaultListCellRenderer() {
			@Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                if (value instanceof DTEdicion e) {
                    setText(e.getNombre() + " (" + e.getSigla() + ")");
                }
                return this;
            }
        });
    	
    	return comboEdiciones;
    }
    
    public JComboBox<DTTipoRegistro> getComboTiposRegistro() {
    	JComboBox<DTTipoRegistro> comboTipoRegistro = new JComboBox<>();
    	comboTipoRegistro.setRenderer(new DefaultListCellRenderer() {
			@Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                if (value instanceof DTTipoRegistro e) {
                    setText(e.getNombre() + " (" + e.getDescripcion() + ")" + " - $ " + e.getCosto());
                }
                return this;
            }
        });
    	
    	return comboTipoRegistro;
    }
    
    public JComboBox<DTAsistente> getComboAsistentes() {
    	JComboBox<DTAsistente> comboAsistentes = new JComboBox<>();
    	comboAsistentes.setRenderer(new DefaultListCellRenderer() {
			@Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                if (value instanceof DTAsistente e) {
                    setText(e.getNombre() + " (" + e.getNickname() + ")");
                }
                return this;
            }
        });
    	
    	return comboAsistentes;
    }
    
    private void obtenerControlador() {
    	this.controlador = Factory.getInstance().getControladorEventoImpl();
    }
   
}
