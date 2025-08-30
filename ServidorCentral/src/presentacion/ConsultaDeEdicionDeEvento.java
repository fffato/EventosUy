package presentacion;

import datatypes.DTTipoRegistro;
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

    public ConsultaDeEdicionDeEvento(ControladorEvento controladorE) {
        super("Consulta de Edición de Evento", true, true, true, true);
        this.controladorE = controladorE;
        
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setSize(820, 600);
        setLayout(new GridBagLayout());

        addLabeled(cboEventos, "Evento:", 0, 0, 2);
        addLabeled(cboEdiciones, "Edición:", 0, 1, 2);
        addToGrid(new JScrollPane(taDetalles), 0, 2, 2, 1, 1.0, 1.0, GridBagConstraints.BOTH, new Insets(8, 10, 8, 10));
        addLabeled(cbPatrocinios, "Patrocinio:", 0, 3, 1);
        addLabeled(cboTipos, "Tipo de Registro:", 1, 3, 1);
        addToGrid(new JScrollPane(taPatrocinio), 0, 4, 1, 1, 0.5, 1.0, GridBagConstraints.BOTH, new Insets(4, 10, 8, 5));
        addToGrid(new JScrollPane(taTipo),       1, 4, 1, 1, 0.5, 1.0, GridBagConstraints.BOTH, new Insets(4, 5, 8, 10));
        
        JPanel centro = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centro.add(btnCerrar);
        addToGrid(centro, 0, 5, 2, 1, 0, 0, GridBagConstraints.HORIZONTAL, new Insets(6, 10, 10, 10));

        configurarTextAreas();
        configurarRenderers();
        configurarEventos();
        cargarEventos();
    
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
    
    private void cargarEventos() {
    	Set<String> set = controladorE.listarEventos();
    	setItems(cboEventos, listOf(set));
    }
    
    private void configurarEventos() {
    	
    	cboEventos.addActionListener(e -> {
    		String ev = (String) cboEventos.getSelectedItem();
    		if(ev==null || ev.isEmpty()) {
    			setItems(cboEdiciones, List.of());
    			limpiarTodo();
    			return;
    		}
    		Set<String> eds = controladorE.obtenerEdiciones(ev);
    		setItems(cboEdiciones, listOf(eds)); //listOf definida abajo para q no tire nullPointerException si eds llega a estar vacia
    	});
    	
    	
    	cboEdiciones.addActionListener(e -> {
    		String ed = (String) cboEdiciones.getSelectedItem();
    		if(ed==null || ed.isEmpty()) {
    			limpiarTodo();
    			return;
    		}
    		
    		DTEdicionExtendido ext = controladorE.ObtenerDTExtendidoEdicion(ed);
    		if (ext==null) {
    			limpiarTodo();
    			return;
    		}
    		
    		MostrarInfo(ext);
    		
    		setItems(cboTipos, listOf(ext.getTiposRegistro()));
    		setItems(cbPatrocinios, listOf(ext.getPatrocinios()));
    		
    		taTipo.setText("");
    		taPatrocinio.setText("");
        });
    	
    	cboTipos.addActionListener(e -> {
    		DTTipoRegistro tr = (DTTipoRegistro) cboTipos.getSelectedItem();
    		taTipo.setText(tr==null ? "" : tr.toString());
    	});
    		
    	cbPatrocinios.addActionListener(e -> {
    		DTPatrocinio pat = (DTPatrocinio) cbPatrocinios.getSelectedItem();
    		taPatrocinio.setText(pat==null ? "" : pat.toString());
    	});
    		
    	btnCerrar.addActionListener((e -> dispose()));
    }
    


    private void configurarRenderers() {
        // en cb tipos y cb patrocinios guardo los DT, esto es para mostrar unicamente los nombres
        cboTipos.setRenderer((list, value, index, isSelected, cellHasFocus) ->
                defaultRenderer(list, value == null ? "" : value.getNombre(), index, isSelected, cellHasFocus));
        cbPatrocinios.setRenderer((list, value, index, isSelected, cellHasFocus) ->
                defaultRenderer(list, value == null ? "" : value.getNombreEdicion(), index, isSelected, cellHasFocus)); //get nombre institucion
    }
    
    private static Component defaultRenderer(JList<?> list, String text, int index, boolean isSelected, boolean cellHasFocus) {
        var r = new DefaultListCellRenderer();
        r.getListCellRendererComponent(list, text, index, isSelected, cellHasFocus);
        return r;
    }
    
    private static Insets insets(int t, int l, int b, int r) { return new Insets(t,l,b,r); }
    
    private static <T> void setItems(JComboBox<T> combo, List<T> items) {
    	var model = new DefaultComboBoxModel<T>();
    	if (items != null) items.forEach(model::addElement);
    	combo.setModel(model);
    	combo.setSelectedIndex(model.getSize() > 0 ? 0 : -1);
    }
 
    private void MostrarInfo(DTEdicionExtendido dt) {
        StringBuilder sb = new StringBuilder();
        if (dt == null) {
            sb.append("Información de la edición:\n");
            sb.append(" No hay información de la edición seleccionada");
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
                    sb.append(" Nombre: ").append(tipo.getNombre()).append("\n");
                    sb.append(" Costo: ").append(tipo.getCosto()).append("\n");
                    sb.append(" Cupos: ").append(tipo.getCupo()).append("\n");
                }
            } else {
                sb.append(" (Sin tipos de registro)\n");
            }

            sb.append("\nPatrocinios:\n");
            if (dt.getPatrocinios() != null && !dt.getPatrocinios().isEmpty()) {
                for (DTPatrocinio pat : dt.getPatrocinios()) {
                    sb.append(" Nombre de la Institucion patrocinadora: ").append(pat.getNombreEdicion()).append("\n"); //cambiar por get nombre institucion
                    sb.append(" Entradas: ").append(pat.getMaxEntradasPatrocinadas()).append("\n");
                    sb.append(" Aporte: ").append(pat.getAporte()).append("\n");
                    sb.append(" Nivel: ").append(pat.getNivel()).append("\n");
                }
            } else {
                sb.append(" (Sin patrocinios)\n");
            }
        }
        taDetalles.setText(sb.toString()); 
    }
    
    private static <T> List<T> listOf(Set<T> s) { return (s == null) ? new ArrayList<>() : new ArrayList<>(s); }
    private static <T> List<T> listOf(List<T> s) { return (s == null) ? new ArrayList<>() : s; }
    
    
    private void limpiarTodo() {
    	setItems(cboTipos, List.of());
    	setItems(cbPatrocinios, List.of());
    	taDetalles.setText("");
    	taTipo.setText("");
    	taPatrocinio.setText("");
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
}
	    
	    
	    