package presentacion;

import datatypes.DTTipoRegistro;
import datatypes.EstadoEdicion;
import datatypes.DTPatrocinio;
import datatypes.DTRegistro;
import datatypes.DTEdicionExtendido;
import logica.ControladorEvento;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;

@SuppressWarnings("serial")
public class ConsultaDeEdicionDeEvento extends JInternalFrame {

    private final ControladorEvento controladorE;
    private final JComboBox<String> cboEventos   = new JComboBox<>();
    private final JComboBox<String> cboEdiciones = new JComboBox<>();
    private final JTextArea taDetalles  = new JTextArea(5, 40);
    private final JComboBox<DTPatrocinio> cbPatrocinios = new JComboBox<>();
    private final JComboBox<DTTipoRegistro> cboTipos = new JComboBox<>();
    private final JTextArea taPatrocinio = new JTextArea(6, 30);
    private final JTextArea taTipo       = new JTextArea(6, 30);
    private final JButton btnCerrar = new JButton("Cerrar");

    public ConsultaDeEdicionDeEvento(ControladorEvento controladorE,String EventoPreseleccionado, String EdicionPreseleccionada) {
        super("Consulta de Edición de Evento", true, true, true, true);
        this.controladorE = controladorE;
        
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setSize(820, 600);
        setLayout(new GridBagLayout());

        addToGrid(headerCombo("Evento", cboEventos),0, 0, 2, 1, 1.0, 0.0, GridBagConstraints.HORIZONTAL,new Insets(8, 10, 4, 10));
        addToGrid(headerCombo("Edición", cboEdiciones),0, 1, 2, 1, 1.0, 0.0, GridBagConstraints.HORIZONTAL,new Insets(4, 10, 8, 10));
        addToGrid(new JScrollPane(taDetalles), 0, 2, 2, 1, 1.0, 1.0, GridBagConstraints.BOTH, new Insets(8, 10, 8, 10));
        addToGrid(headerCombo("Patrocinio", cbPatrocinios), 0, 3, 1, 1, 0.5, 0, GridBagConstraints.HORIZONTAL, new Insets(4,10,4,6));
        addToGrid(headerCombo("Tipo de Registro", cboTipos), 1, 3, 1, 1, 0.5, 0, GridBagConstraints.HORIZONTAL, new Insets(4,6,4,10));
        addToGrid(new JScrollPane(taPatrocinio), 0, 4, 1, 1, 0.5, 1.0, GridBagConstraints.BOTH, new Insets(4, 10, 8, 5));
        addToGrid(new JScrollPane(taTipo),       1, 4, 1, 1, 0.5, 1.0, GridBagConstraints.BOTH, new Insets(4, 5, 8, 10));
        
        JPanel centro = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centro.add(btnCerrar);
        addToGrid(centro, 0, 5, 2, 1, 0, 0, GridBagConstraints.HORIZONTAL, new Insets(6, 10, 10, 10));

        configurarTextAreas();
        configurarRenderers();
        configurarEventos();
        cargarEventos();
        if (EventoPreseleccionado != null) {
            cboEventos.setSelectedItem(EventoPreseleccionado);
            if (EdicionPreseleccionada != null) {
                cboEdiciones.setSelectedItem(EdicionPreseleccionada);
            }
        }
        
    }

    
    private void configurarTextAreas() {
       taDetalles.setLineWrap(true);
       taDetalles.setWrapStyleWord(true);
       taDetalles.setEditable(false);
       taDetalles.setBorder(new TitledBorder("Detalles"));
       
       taPatrocinio.setLineWrap(true);
       taPatrocinio.setWrapStyleWord(true);
       taPatrocinio.setEditable(false);
       taPatrocinio.setBorder(new TitledBorder("Informacion"));
       
       taTipo.setLineWrap(true);
       taTipo.setWrapStyleWord(true);
       taTipo.setEditable(false);
       taTipo.setBorder(new TitledBorder("Informacion"));
    }
    
    private void configurarEventos() {
        // evento seleccionado → si es null sus ediciones, carga lista vacia, si no obtiene las ediciones con el controlador
        cboEventos.addActionListener(e -> {
            String ev = (String) cboEventos.getSelectedItem();
            if (ev != null && !ev.isEmpty()) {
                Set<String> eds = controladorE.obtenerEdiciones(ev);
                setEdiciones(eds == null ? List.of() : new ArrayList<>(eds));
            } else {
                setEdiciones(List.of());
            }
        });

        // edición seleccionada → si no esta vacia, obtengo con controlador lista de los tipos y patrocinios
        cboEdiciones.addActionListener(e -> {
            String ed = (String) cboEdiciones.getSelectedItem();
            if (ed != null && !ed.isEmpty()) {
            	
            	DTEdicionExtendido ext = controladorE.ObtenerDTExtendidoEdicion(ed);
            	MostrarInfo(ext);
            	
            	if (ext != null && ext.getEstado() == EstadoEdicion.ACEPTADA) {
                    // Sólo si está aceptada cargo tipos y patrocinios
                    List<DTTipoRegistro> tipos = safeList(controladorE.listarTiposRegistroDeEdicion(ed));
                    setTipos(tipos);

                    List<DTPatrocinio> pats = safeListPatrocinio(ext.getPatrocinios());
                    setPatrocinios(pats);

                } else {
                    // Si no está aceptada, vaciamos
                    setTipos(List.of());
                    setPatrocinios(List.of());
                }

                mostrarTipo(null);
                mostrarPatrocinio(null);

            } else {
                setTipos(List.of());
                setPatrocinios(List.of());
                MostrarInfo(null);
                mostrarTipo(null);
                mostrarPatrocinio(null);
            }
        });

        // tipo seleccionado → si no es null, lo despliega
        cboTipos.addActionListener(e -> {
            DTTipoRegistro tipo = (DTTipoRegistro) cboTipos.getSelectedItem();
            mostrarTipo(tipo);
        });

        // patrocinio seleccionado → si no es null, lo muestra en el textarea (si querés)
        cbPatrocinios.addActionListener(e -> {
            DTPatrocinio pat = (DTPatrocinio) cbPatrocinios.getSelectedItem();
            mostrarPatrocinio(pat);
        });

        btnCerrar.addActionListener(e -> dispose());
    }

    // carga de datos y setters de combos
    private void cargarEventos() {
        Set<String> set = controladorE.listarEventos();
        setEventos(set == null ? List.of() : new ArrayList<>(set));
    }

    private void setEventos(List<String> eventos) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        if (eventos != null) eventos.forEach(model::addElement);
        cboEventos.setModel(model);
        cboEventos.setSelectedIndex(model.getSize() > 0 ? 0 : -1);

        if (model.getSize() == 0) {
            setEdiciones(List.of());
            setTipos(List.of());
            setPatrocinios(List.of());
            MostrarInfo(null);
            mostrarTipo(null);
            mostrarPatrocinio(null);
        }
    }

    private void setEdiciones(List<String> ediciones) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        if (ediciones != null) ediciones.forEach(model::addElement);
        cboEdiciones.setModel(model);
        cboEdiciones.setSelectedIndex(model.getSize() > 0 ? 0 : -1);

        if (model.getSize() == 0) {
            setTipos(List.of());
            setPatrocinios(List.of());
            MostrarInfo(null);
            mostrarTipo(null);
            mostrarPatrocinio(null);
        }
    }

    private void setTipos(List<DTTipoRegistro> tipos) {
        DefaultComboBoxModel<DTTipoRegistro> model = new DefaultComboBoxModel<>();
        if (tipos != null) tipos.forEach(model::addElement);
        cboTipos.setModel(model);
        cboTipos.setSelectedIndex(model.getSize() > 0 ? 0 : -1);

        if (model.getSize() == 0) {
            mostrarTipo(null);
        }
    }

    private void setPatrocinios(List<DTPatrocinio> pats) {
        DefaultComboBoxModel<DTPatrocinio> model = new DefaultComboBoxModel<>();
        if (pats != null) pats.forEach(model::addElement);
        cbPatrocinios.setModel(model);
        cbPatrocinios.setSelectedIndex(model.getSize() > 0 ? 0 : -1);

        if (model.getSize() == 0) {
        	mostrarPatrocinio(null);
        }
    }

    // helpers para null
    private static List<DTTipoRegistro> safeList(List<DTTipoRegistro> in) {
        return (in == null) ? new ArrayList<>() : in;
    }
    
    private static List<DTPatrocinio> safeListPatrocinio(Set<DTPatrocinio> in) {
        return (in == null) ? new ArrayList<>() : new ArrayList<>(in);
    }
        
    private void configurarRenderers() { 
        // en cb tipos y cb patrocinios guardo los DT, esto es para mostrar unicamente los nombres :
        cboTipos.setRenderer((list, value, index, isSelected, cellHasFocus) ->
                defaultRenderer(list, value == null ? "" : value.getNombre(), index, isSelected, cellHasFocus));
        cbPatrocinios.setRenderer((list, value, index, isSelected, cellHasFocus) ->
                defaultRenderer(list, value == null ? "" : value.getNombreInstitucion(), index, isSelected, cellHasFocus)); 
    }
    
    private static Component defaultRenderer(JList<?> list, String text, int index, boolean isSelected, boolean cellHasFocus) { //esto si
        var r = new DefaultListCellRenderer();
        r.getListCellRendererComponent(list, text, index, isSelected, cellHasFocus);
        return r;
    }
    
    private static Insets insets(int t, int l, int b, int r) { return new Insets(t,l,b,r); }
    
    //--- funciones de mostrar
    private void MostrarInfo(DTEdicionExtendido dt) { //mostrar no toda la info, comentado asi se muestra en los combos correspondientes, si no pierden la utilidad
        StringBuilder sb = new StringBuilder();
        if (dt== null || dt.getEstado()!= EstadoEdicion.ACEPTADA ) {
        	
        	if(dt!=null) {
            sb.append("La edicion esta en estado: ").append(dt.getEstado());
        	}
            
        } else {
            sb.append("Información de la edición:\n");
            sb.append(" Nombre: ").append(dt.getNombre()).append("\n");
            sb.append(" Sigla: ").append(dt.getSigla()).append("\n");
            sb.append(" Inicio: ").append(dt.getInicio()).append("\n");
            sb.append(" Fin: ").append(dt.getFin()).append("\n");
            sb.append(" Ciudad: ").append(dt.getCiudad()).append("\n");
            sb.append(" País: ").append(dt.getPais()).append("\n");
            sb.append(" Organizador: ").append(dt.getOrganizador()).append("\n");

            sb.append("\nAsistentes registrados:\n");
            if (dt.getRegistros() != null && !dt.getRegistros().isEmpty()) {
                for (DTRegistro reg : dt.getRegistros()) {
                    sb.append(" - ").append(reg.getNicknameAsistente()).append("\n");
                }
            } else {
                sb.append(" (Sin registros)\n");
            }

            sb.append("\nTipos de registro:\n");
            if (dt.getTiposRegistro() != null && !dt.getTiposRegistro().isEmpty()) {
                for (DTTipoRegistro tipo : dt.getTiposRegistro()) {
                    sb.append("-").append(tipo.getNombre()).append("\n");
                    //sb.append(" Costo: ").append(tipo.getCosto()).append("\n");
                    //sb.append(" Cupos: ").append(tipo.getCupo()).append("\n");
                }
            } else {
                sb.append(" (Sin tipos de registro)\n");
            }

            sb.append("\nPatrocinios: (Institucion patrocinadora) \n");
            if (dt.getPatrocinios() != null && !dt.getPatrocinios().isEmpty()) {
                for (DTPatrocinio pat : dt.getPatrocinios()) {
                    sb.append("-").append(pat.getNombreInstitucion()).append("\n"); 
                    //sb.append(" Entradas: ").append(pat.getMaxEntradasPatrocinadas()).append("\n");
                    //sb.append(" Aporte: ").append(pat.getAporte()).append("\n");
                    //sb.append(" Nivel: ").append(pat.getNivel()).append("\n");
                }
            } else {
                sb.append(" (Sin patrocinios)\n");
            }
        }
        taDetalles.setText(sb.toString()); 
    }
  
    private void mostrarTipo(DTTipoRegistro tr) {
        taTipo.setText(tr == null ? "" : tr.toString());
    }

    private void mostrarPatrocinio(DTPatrocinio p) {
        taPatrocinio.setText(p == null ? "" : p.toString());
    }
    
    private void addLabeled(JComponent comp, String label, int x, int y, int w) {
    	addToGrid(new JLabel(label), x, y, 1, 1, 0, 0, GridBagConstraints.NONE, insets(6,10,4,6));
    	addToGrid(comp, x + (w==1 ? 0 : 1), y, w==1 ? 1 : w-1, 1, 1, 0,
    			GridBagConstraints.HORIZONTAL, insets(6,0,4,10));
    }
    
    private void addToGrid(Component c, int x, int y, int w, int h, double wx, double wy,
    		int fill, Insets ins) {
    	var gc = new GridBagConstraints();
    	gc.gridx = x; gc.gridy = y; gc.gridwidth = w; gc.gridheight = h;
    	gc.weightx = wx; gc.weighty = wy; gc.fill = fill; gc.insets = ins;
    	add(c, gc);
    }
    
    private JPanel headerCombo(String titulo, JComponent combo) {
        JPanel p = new JPanel(new BorderLayout(6, 4));
        JLabel lbl = new JLabel(titulo, JLabel.CENTER); 
        p.add(lbl, BorderLayout.NORTH);
        p.add(combo, BorderLayout.CENTER);
        p.setBorder(BorderFactory.createEmptyBorder(0, 0, 6, 0));
        return p;
    }


}
	    
	    
	    