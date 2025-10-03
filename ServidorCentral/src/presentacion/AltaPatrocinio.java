package presentacion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import logica.ControladorPatrocinioInstitucion;
import datatypes.NivelPatrocinio;
import datatypes.DTTipoRegistro;
import datatypes.DTInstitucion;
import datatypes.DTEdicion;
import datatypes.EstadoEdicion;
import excepciones.CostoExcedidoException;
import excepciones.PatrocinioYaExiste;

public class AltaPatrocinio extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    private JComboBox<String> cbEventos;
    private JComboBox<String> cbEdiciones;
    private JComboBox<String> cbInstituciones;
    private JComboBox<NivelPatrocinio> cbNivel;
    private JComboBox<DTTipoRegistro> cbTipoRegistro;
    private JTextField txtAporte, txtCantidadRegistros, txtCodigo;

    private ControladorPatrocinioInstitucion ICPI;
    private List<DTInstitucion> institucionesList;
    private Map<String, List<String>> eventosEdiciones;

    public AltaPatrocinio(ControladorPatrocinioInstitucion ICPI) {
        super("Alta de Patrocinio", true, true, true);
        this.ICPI = ICPI;

        setSize(700, 500);
        setLayout(new BorderLayout());

        // PANEL DE SELECCIÓN (EVENTO Y EDICIÓN)
        JPanel panelSeleccion = new JPanel(new GridLayout(0, 2, 10, 10));

        panelSeleccion.add(new JLabel("Evento:"));
        cbEventos = new JComboBox<>();
        eventosEdiciones = ICPI.listarEventosYEdiciones();
        for (String evento : eventosEdiciones.keySet()) cbEventos.addItem(evento);
        panelSeleccion.add(cbEventos);

        panelSeleccion.add(new JLabel("Edición:"));
        cbEdiciones = new JComboBox<>();
        panelSeleccion.add(cbEdiciones);

        cbEventos.addActionListener(e -> {
            actualizarEdiciones((String) cbEventos.getSelectedItem());
        });

        add(panelSeleccion, BorderLayout.NORTH);

        // PANEL DE DETALLE
        JPanel panelDetalle = new JPanel(new GridLayout(0, 2, 10, 10));

        panelDetalle.add(new JLabel("Institución:"));
        cbInstituciones = new JComboBox<>();
        panelDetalle.add(cbInstituciones);
        actualizarInstituciones();

        panelDetalle.add(new JLabel("Nivel de patrocinio:"));
        cbNivel = new JComboBox<>(NivelPatrocinio.values());
        panelDetalle.add(cbNivel);

        panelDetalle.add(new JLabel("Aporte económico:"));
        txtAporte = new JTextField(15);
        panelDetalle.add(txtAporte);

        panelDetalle.add(new JLabel("Tipo de registro:"));
        cbTipoRegistro = new JComboBox<>();
        panelDetalle.add(cbTipoRegistro);

        panelDetalle.add(new JLabel("Cantidad de registros gratuitos:"));
        txtCantidadRegistros = new JTextField(15);
        panelDetalle.add(txtCantidadRegistros);

        panelDetalle.add(new JLabel("Código de patrocinio:"));
        txtCodigo = new JTextField(15);
        panelDetalle.add(txtCodigo);

        add(panelDetalle, BorderLayout.CENTER);

        // PANEL DE BOTONES
        JPanel panelInferior = new JPanel();
        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(this::registrarPatrocinio);
        panelInferior.add(btnAceptar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> this.dispose());
        panelInferior.add(btnCancelar);

        add(panelInferior, BorderLayout.SOUTH);

        if (!eventosEdiciones.isEmpty()) {
            String primerEvento = cbEventos.getItemAt(0);
            cbEventos.setSelectedItem(primerEvento);
            actualizarEdiciones(primerEvento);
        }

        cbEdiciones.addActionListener(e -> {
            actualizarTiposRegistro((String) cbEdiciones.getSelectedItem());
        });

        setVisible(true);
    }

    private void actualizarInstituciones() {
        cbInstituciones.removeAllItems();
        institucionesList = ICPI.obtenerInstituciones();
        for (DTInstitucion dt : institucionesList) {
            cbInstituciones.addItem(dt.getNombre());
        }
    }

    private void actualizarEdiciones(String eventoSeleccionado) {
        cbEdiciones.removeAllItems();
        if (eventoSeleccionado != null && eventosEdiciones.containsKey(eventoSeleccionado)) {
            for (String ed : eventosEdiciones.get(eventoSeleccionado)) {
                DTEdicion dted = ICPI.obtenerDTEdicion(ed);
                if (dted.getEstado() == EstadoEdicion.ACEPTADA) {
                	cbEdiciones.addItem(ed);
                }
            }
            if (cbEdiciones.getItemCount() > 0) {
                cbEdiciones.setSelectedIndex(0);
                actualizarTiposRegistro((String) cbEdiciones.getSelectedItem());
            } else {
                cbTipoRegistro.removeAllItems();
            }
        }
    }

    private void actualizarTiposRegistro(String edicionSeleccionada) {
        cbTipoRegistro.removeAllItems();
        if (edicionSeleccionada != null) {
            List<DTTipoRegistro> tipos = ICPI.obtenerTiposRegistroPorEdicion(edicionSeleccionada);
            for (DTTipoRegistro tr : tipos) {
                cbTipoRegistro.addItem(tr);
            }
        }
    }

    private void registrarPatrocinio(ActionEvent e) {
        try {
            String nombreEdicion = (String) cbEdiciones.getSelectedItem();
            String nombreInstitucion = (String) cbInstituciones.getSelectedItem();
            DTInstitucion institucion = institucionesList.stream()
                    .filter(dt -> dt.getNombre().equals(nombreInstitucion))
                    .findFirst()
                    .orElseThrow(() -> new Exception("Institución no encontrada"));
            DTTipoRegistro tipoRegistro = (DTTipoRegistro) cbTipoRegistro.getSelectedItem();

            // Validación tipo de registro
            if (tipoRegistro == null) {
                JOptionPane.showMessageDialog(this,
                        "Debe seleccionar un tipo de registro",
                        "Error", JOptionPane.ERROR_MESSAGE);
                cbTipoRegistro.requestFocus();
                return;
            }

            // Validación código de patrocinio
            if (txtCodigo.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Debe ingresar un código de patrocinio",
                        "Error", JOptionPane.ERROR_MESSAGE);
                txtCodigo.requestFocus();
                return;
            }

            // Validación aporte
            BigDecimal aporte;
            try {
                aporte = new BigDecimal(txtAporte.getText().trim());
                if (aporte.compareTo(BigDecimal.ZERO) <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "El aporte debe ser un número positivo",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    txtAporte.requestFocus();
                    return;
                }
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this,
                        "El aporte ingresado no es un número válido",
                        "Error", JOptionPane.ERROR_MESSAGE);
                txtAporte.requestFocus();
                return;
            }

            // Validación cantidad de registros
            int cantidadRegistros;
            try {
                cantidadRegistros = Integer.parseInt(txtCantidadRegistros.getText().trim());
                if (cantidadRegistros < 0) {
                    JOptionPane.showMessageDialog(this,
                            "La cantidad de registros gratuitos no puede ser negativa",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    txtCantidadRegistros.requestFocus();
                    return;
                }
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this,
                        "La cantidad de registros gratuitos debe ser un número entero",
                        "Error", JOptionPane.ERROR_MESSAGE);
                txtCantidadRegistros.requestFocus();
                return;
            }

            // Llamada al controlador
            ICPI.AltaPatrocinio(
                    nombreEdicion,
                    institucion.getId(),
                    (NivelPatrocinio) cbNivel.getSelectedItem(),
                    aporte,
                    tipoRegistro.getId(),
                    LocalDate.now(),
                    cantidadRegistros,
                    txtCodigo.getText().trim(),
                    nombreInstitucion
            );

            JOptionPane.showMessageDialog(this, "Patrocinio registrado exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
            this.dispose();

        } catch (CostoExcedidoException ex) {
            JOptionPane.showMessageDialog(this,
                    "El costo de los registros gratuitos supera el 20% del aporte",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (PatrocinioYaExiste ex) {
            JOptionPane.showMessageDialog(this,
                    "Ya existe un patrocinio de esta institución para la edición",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al registrar patrocinio: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
