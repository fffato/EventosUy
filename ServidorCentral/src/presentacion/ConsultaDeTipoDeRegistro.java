package presentacion;

import datatypes.DTTipoRegistro;
import logica.ControladorEvento;
import logica.ManejadorEvento;
import logica.ManejadorUsuario;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;



public class ConsultaDeTipoDeRegistro extends JInternalFrame {
    private final ControladorEvento controlador;

    private final JComboBox<String> cboEventos   = new JComboBox<>();
    private final JComboBox<String> cboEdiciones = new JComboBox<>();
    private final JComboBox<DTTipoRegistro> cboTipos = new JComboBox<>();

    private final JTextField txtId     = new JTextField();
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtCosto  = new JTextField();
    private final JTextField txtCupo   = new JTextField();

    private final JButton btnCerrar = new JButton("Cerrar");
    
    public ConsultaDeTipoDeRegistro(ControladorEvento controlador) {
        super("Consulta de Tipo de Registro", true, true, true, true);
        this.controlador = controlador;
        
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setSize(560, 360);

        construirUI();
        configurarEventos();
        cargarEventos(); 

        
    }

    private void construirUI() {
        setLayout(new BorderLayout(10, 10));
        JPanel content = new JPanel(new GridBagLayout());
        content.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6,6,6,6);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.weightx = 1.0;

        int r = 0;

        // fila: Eventos
        gc.gridx=0; gc.gridy=r; gc.weightx=0; content.add(new JLabel("Evento:"), gc);
        gc.gridx=1; gc.gridy=r; gc.weightx=1; content.add(cboEventos, gc); r++;

        // fila: Ediciones
        gc.gridx=0; gc.gridy=r; gc.weightx=0; content.add(new JLabel("Edición:"), gc);
        gc.gridx=1; gc.gridy=r; gc.weightx=1; content.add(cboEdiciones, gc); r++;

        // fila: Tipos de Registro
        gc.gridx=0; gc.gridy=r; gc.weightx=0; content.add(new JLabel("Tipo de registro:"), gc);
        gc.gridx=1; gc.gridy=r; gc.weightx=1; content.add(cboTipos, gc); r++;

        // campos de info (no editables)
        txtId.setEditable(false);
        txtNombre.setEditable(false);
        txtCosto.setEditable(false);
        txtCupo.setEditable(false);

        // fila: id
        gc.gridx=0; gc.gridy=r; gc.weightx=0; content.add(new JLabel("ID:"), gc);
        gc.gridx=1; gc.gridy=r; gc.weightx=1; content.add(txtId, gc); r++;

        // fila: nombre
        gc.gridx=0; gc.gridy=r; gc.weightx=0; content.add(new JLabel("Nombre:"), gc);
        gc.gridx=1; gc.gridy=r; gc.weightx=1; content.add(txtNombre, gc); r++;

        // fila: costo
        gc.gridx=0; gc.gridy=r; gc.weightx=0; content.add(new JLabel("Costo:"), gc);
        gc.gridx=1; gc.gridy=r; gc.weightx=1; content.add(txtCosto, gc); r++;

        // fila: cupo
        gc.gridx=0; gc.gridy=r; gc.weightx=0; content.add(new JLabel("Cupo:"), gc);
        gc.gridx=1; gc.gridy=r; gc.weightx=1; content.add(txtCupo, gc); r++;

        add(content, BorderLayout.CENTER);

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btnCerrar);
        add(south, BorderLayout.SOUTH);

        // renderer: mostrar solo el nombre en el combo de tipos
        cboTipos.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof DTTipoRegistro tr) setText(tr.getNombre());
                else setText("");
                return this;
            }
        });
    }

    private void configurarEventos() {
        // evento seleccionado → si es null sus ediciones, carga lista vacia, si no obtiene las ediciones con el controlador
        cboEventos.addActionListener(e -> {
            String ev = (String) cboEventos.getSelectedItem();
            if (ev != null && !ev.isEmpty()) {
                Set<String> eds = controlador.obtenerEdiciones(ev);
                setEdiciones(eds == null ? List.of() : new ArrayList<>(eds));
            } else {
                setEdiciones(List.of());
            }
        });

        // edición seleccionada → si no esta vacia, obtengo con controlador lista de los tipos
        cboEdiciones.addActionListener(e -> {
            String ed = (String) cboEdiciones.getSelectedItem();
            if (ed != null && !ed.isEmpty()) {
                List<DTTipoRegistro> tipos = safeList(controlador.listarTiposRegistroDeEdicion(ed));
                setTipos(tipos);
            } else {
                setTipos(List.of());
            }
        });

        // tipo seleccionado → si no es null, lo despliega
        cboTipos.addActionListener(e -> {
            Object sel = cboTipos.getSelectedItem();
            mostrar(sel instanceof DTTipoRegistro ? (DTTipoRegistro) sel : null);
        });

        btnCerrar.addActionListener(e -> dispose());
    }

    // carga de datos y setters de combos
    private void cargarEventos() {
        Set<String> set = controlador.listarEventos();
        setEventos(set == null ? List.of() : new ArrayList<>(set)); //si no hay eventos, settea con lista vacia, si el controlador obtiene eventos crea lista con ellos
    }
    
    private void setEventos(List<String> eventos) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        if (eventos != null) eventos.forEach(model::addElement);
        cboEventos.setModel(model);
        cboEventos.setSelectedIndex(model.getSize() > 0 ? 0 : -1);

        // limpiar todos los otros combos si no hay eventos
        if (model.getSize() == 0) {
            setEdiciones(List.of());
            setTipos(List.of());
            mostrar(null);
        }
    }

    private void setEdiciones(List<String> ediciones) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        if (ediciones != null) ediciones.forEach(model::addElement);
        cboEdiciones.setModel(model);
        cboEdiciones.setSelectedIndex(model.getSize() > 0 ? 0 : -1);

        // si no hay ediciones, limpiar tipos e info de tipo
        if (model.getSize() == 0) {
            setTipos(List.of());
            mostrar(null);
        }
    }

    private void setTipos(List<DTTipoRegistro> tipos) {
        DefaultComboBoxModel<DTTipoRegistro> model = new DefaultComboBoxModel<>();
        if (tipos != null) tipos.forEach(model::addElement);
        cboTipos.setModel(model);
        cboTipos.setSelectedIndex(model.getSize() > 0 ? 0 : -1);

        // si no hay tipo, limpiar detalle
        if (model.getSize() == 0) {
            mostrar(null);
        }
    }

    // mostrar info del tipo
    private void mostrar(DTTipoRegistro tr) {
        if (tr == null) {
            txtId.setText("");
            txtNombre.setText("");
            txtCosto.setText("");
            txtCupo.setText("");
            return;
        }
        txtId.setText(String.valueOf(tr.getId()));
        txtNombre.setText(nullSafe(tr.getNombre()));
        txtCosto.setText(format(tr.getCosto()));
        txtCupo.setText(String.valueOf(tr.getCupo()));
    }

    private static List<DTTipoRegistro> safeList(List<DTTipoRegistro> in) {
        return (in == null) ? new ArrayList<>() : in;
    }

    private static String nullSafe(String s) { return (s == null) ? "" : s; }

    private static String format(BigDecimal bd) {
        return (bd == null) ? "" : bd.toPlainString();
    }
}
