package presentacion;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;

import logica.Factory;
import logica.ControladorEvento;
import excepciones.NombreTipoDeRegistroParaEdicionExistenteException;

public class AltaDeTipoDeRegistro extends JInternalFrame {
    private final JComboBox<String> cbEvento = new JComboBox<>();
    private final JComboBox<String> cbEdicion = new JComboBox<>();
    private final JTextField tfNombre = new JTextField();
    private final JTextArea taDescripcion = new JTextArea(4, 20);
    private final JTextField tfCosto = new JTextField();
    private final JTextField tfCupo = new JTextField();
    private final JButton btnAceptar = new JButton("Aceptar");
    private final JButton btnCancelar = new JButton("Cancelar");

    // Dependencias lógicas
    private final Factory factory = Factory.getInstance();
    private final ControladorEvento controlador = factory.getControladorEventoImpl();

    public AltaDeTipoDeRegistro() {
        super("Alta de Tipo de Registro", true, true, true, true);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setSize(640, 420);
        //setMinimumSize(new Dimension(560, 380));

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 0;

        JLabel lbEvento = new JLabel("Evento:");
        JLabel lbEdicion = new JLabel("Edición:");
        JLabel lbNombre = new JLabel("Nombre:");
        JLabel lbDescripcion = new JLabel("Descripción:");
        JLabel lbCosto = new JLabel("Costo:");
        JLabel lbCupo = new JLabel("Cupo:");

        cbEvento.setPrototypeDisplayValue("Evento de ejemplo larguísimo 2025"); //para que los combo tomen un tamano de referencia
        cbEdicion.setPrototypeDisplayValue("Edición 2025-1 super larga");
        taDescripcion.setLineWrap(true);
        taDescripcion.setWrapStyleWord(true);
        JScrollPane spDescripcion = new JScrollPane(taDescripcion, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        setIntegerFilter(tfCupo); //restringe lo que se puede typear
        setDecimalFilter(tfCosto);

        int row = 0;
        c.gridx = 0; c.gridy = row; root.add(lbEvento, c);
        c.gridx = 1; c.gridy = row; c.weightx = 1; root.add(cbEvento, c);
        row++;

        c.gridx = 0; c.gridy = row; c.weightx = 0; root.add(lbEdicion, c);
        c.gridx = 1; c.gridy = row; c.weightx = 1; root.add(cbEdicion, c);
        row++;

        c.gridx = 0; c.gridy = row; c.weightx = 0; root.add(lbNombre, c);
        c.gridx = 1; c.gridy = row; c.weightx = 1; root.add(tfNombre, c);
        row++;

        c.gridx = 0; c.gridy = row; c.weightx = 0; c.anchor = GridBagConstraints.NORTHWEST; root.add(lbDescripcion, c);
        c.gridx = 1; c.gridy = row; c.weightx = 1; c.fill = GridBagConstraints.BOTH; root.add(spDescripcion, c);
        c.fill = GridBagConstraints.HORIZONTAL; c.anchor = GridBagConstraints.WEST;
        row++;

        c.gridx = 0; c.gridy = row; c.weightx = 0; root.add(lbCosto, c);
        c.gridx = 1; c.gridy = row; c.weightx = 1; root.add(tfCosto, c);
        row++;

        c.gridx = 0; c.gridy = row; c.weightx = 0; root.add(lbCupo, c);
        c.gridx = 1; c.gridy = row; c.weightx = 1; root.add(tfCupo, c);
        row++;

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(btnAceptar);
        buttons.add(btnCancelar);
        c.gridx = 0; c.gridy = row; c.gridwidth = 2; c.weightx = 1; root.add(buttons, c);

        setContentPane(root);

        // Cargar eventos y reaccionar a cambios de evento
        cargarEventos();
        cbEvento.addActionListener(e -> {
            String ev = getEventoSeleccionado();
            
            if (ev != null && !ev.isEmpty()) {
                var eds = controlador.obtenerEdiciones(ev);
                setEdiciones(eds == null ? java.util.List.of() : new java.util.ArrayList<>(eds));
            } else {
                setEdiciones(java.util.List.of());
            }
        });

        // Acciones por defecto
        btnAceptar.addActionListener(e -> intentarCrear());
        btnCancelar.addActionListener(e -> dispose());
    }

    public void setEventos(List<String> eventos) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        if (eventos != null) eventos.forEach(model::addElement);
        cbEvento.setModel(model);
        cbEvento.setSelectedIndex(model.getSize() > 0 ? 0 : -1);
    }

    public void setEdiciones(List<String> ediciones) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        if (ediciones != null) ediciones.forEach(model::addElement);
        cbEdicion.setModel(model);
        cbEdicion.setSelectedIndex(model.getSize() > 0 ? 0 : -1);
    }

    public void onAceptar(ActionListener l) { btnAceptar.addActionListener(l); }
    public void onCancelar(ActionListener l) { btnCancelar.addActionListener(l); }

    public String getEventoSeleccionado() {
        Object v = cbEvento.getSelectedItem();
        return v == null ? null : v.toString();
    }

    public String getEdicionSeleccionada() {
        Object v = cbEdicion.getSelectedItem();
        return v == null ? null : v.toString();
    }

    public String getNombre() { return tfNombre.getText().trim(); }
    public String getDescripcion() { return taDescripcion.getText().trim(); }
    public BigDecimal getCosto() { return parseDecimal(tfCosto.getText().trim()); }
    public Integer getCupo() { return parseInteger(tfCupo.getText().trim()); }

    private static BigDecimal parseDecimal(String s) {
        if (s == null || s.isEmpty()) return null;
        s = s.replace(',', '.');
        try {
            return new BigDecimal(s);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Integer parseInteger(String s) {
        if (s == null || s.isEmpty()) return null;
        try { return Integer.parseInt(s); } catch (NumberFormatException e) { return null; }
    }

    private static void setIntegerFilter(JTextField field) {
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override public void insertString(FilterBypass fb, int offs, String str, AttributeSet a) throws BadLocationException {
                if (str != null && str.matches("[0-9]+")) super.insertString(fb, offs, str, a);
            }
            @Override public void replace(FilterBypass fb, int offs, int len, String str, AttributeSet a) throws BadLocationException {
                if (str == null || str.matches("[0-9]+")) super.replace(fb, offs, len, str, a);
            }
        });
    }

    private static void setDecimalFilter(JTextField field) {
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override public void insertString(FilterBypass fb, int offs, String str, AttributeSet a) throws BadLocationException {
                if (isDecimalCandidate(fb.getDocument(), str)) super.insertString(fb, offs, str, a);
            }
            @Override public void replace(FilterBypass fb, int offs, int len, String str, AttributeSet a) throws BadLocationException {
                if (isDecimalCandidate(fb.getDocument(), str)) super.replace(fb, offs, len, str, a);
            }
            private boolean isDecimalCandidate(Document doc, String str) throws BadLocationException {
                if (str == null) return true;
                String current = doc.getText(0, doc.getLength());
                if (!str.matches("[0-9.,]+")) return false;
                String normalized = (current + str).replace(',', '.');
                if (normalized.chars().filter(ch -> ch == '.').count() > 1) return false;
                if (normalized.startsWith(".")) return false;
                return true;
            }
        });
    }
    // ----- Integración -----
    private void cargarEventos() {
    	var set = controlador.listarEventos();
    	setEventos(set == null ? java.util.List.of() : new java.util.ArrayList<>(set));
    	}


    	private void intentarCrear() {
    	String evento = getEventoSeleccionado();
    	String edicion = getEdicionSeleccionada();
    	String nombre = getNombre();
    	String descripcion = getDescripcion();
    	BigDecimal costo = getCosto();
    	Integer cupo = getCupo();


    	if (evento == null || evento.isEmpty()) { mostrarError("Debe seleccionar un evento."); return; }
    	if (edicion == null || edicion.isEmpty()) { mostrarError("Debe seleccionar una edición."); return; }
    	if (nombre == null || nombre.isBlank()) { mostrarError("El nombre no puede estar vacío."); return; }
    	if (costo == null|| costo.compareTo(BigDecimal.ZERO) < 0) { mostrarError("Costo inválido. Debe ser mayor o igual a cero."); return; }
    	if (cupo == null || cupo < 0) { mostrarError("Cupo inválido. Debe ser entero no negativo."); return; }


    	try {
    	controlador.AltaDeTipoDeRegistro(nombre, descripcion == null ? "" : descripcion, costo, cupo, edicion);
    	JOptionPane.showMessageDialog(this, "Tipo de registro creado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    	tfNombre.setText(""); taDescripcion.setText(""); tfCosto.setText(""); tfCupo.setText("");
    	} catch (NombreTipoDeRegistroParaEdicionExistenteException ex) {
    	mostrarError(ex.getMessage());
    	} catch (RuntimeException ex) {
    	mostrarError("Error inesperado: " + ex.getMessage());
    	}
    	}


    	private void mostrarError(String msg) {
    	JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    	}
    	}