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

        // Panel de selección (arriba)
        JPanel panelSeleccion = new JPanel(new GridLayout(0, 2, 10, 10));

        // Evento
        panelSeleccion.add(new JLabel("Evento:"));
        cbEventos = new JComboBox<>();
        eventosEdiciones = ICPI.listarEventosYEdiciones();
        for (String evento : eventosEdiciones.keySet()) cbEventos.addItem(evento);
        panelSeleccion.add(cbEventos);

        // Edición
        panelSeleccion.add(new JLabel("Edición:"));
        cbEdiciones = new JComboBox<>();
        panelSeleccion.add(cbEdiciones);

        cbEventos.addActionListener(e -> {
            String eventoSeleccionado = (String) cbEventos.getSelectedItem();
            cbEdiciones.removeAllItems();
            if (eventoSeleccionado != null && eventosEdiciones.containsKey(eventoSeleccionado)) {
                for (String ed : eventosEdiciones.get(eventoSeleccionado)) cbEdiciones.addItem(ed);
            }
        });

        add(panelSeleccion, BorderLayout.NORTH);

        // Panel de detalle (centro)
        JPanel panelDetalle = new JPanel(new GridLayout(0, 2, 10, 10));

        // Instituciones
        panelDetalle.add(new JLabel("Institución:"));
        cbInstituciones = new JComboBox<>();
        institucionesList = ICPI.obtenerInstituciones();
        for (DTInstitucion dt : institucionesList) cbInstituciones.addItem(dt.getNombre());
        panelDetalle.add(cbInstituciones);

        // Nivel
        panelDetalle.add(new JLabel("Nivel de patrocinio:"));
        cbNivel = new JComboBox<>(NivelPatrocinio.values());
        panelDetalle.add(cbNivel);

        // Aporte
        panelDetalle.add(new JLabel("Aporte económico:"));
        txtAporte = new JTextField(15);
        panelDetalle.add(txtAporte);

        // Tipo de registro
        panelDetalle.add(new JLabel("Tipo de registro:"));
        cbTipoRegistro = new JComboBox<>();
        List<DTTipoRegistro> tipos = ICPI.obtenerTiposRegistro();
        for (DTTipoRegistro tr : tipos) cbTipoRegistro.addItem(tr);
        panelDetalle.add(cbTipoRegistro);

        // Cantidad
        panelDetalle.add(new JLabel("Cantidad de registros gratuitos:"));
        txtCantidadRegistros = new JTextField(15);
        panelDetalle.add(txtCantidadRegistros);

        // Código
        panelDetalle.add(new JLabel("Código de patrocinio:"));
        txtCodigo = new JTextField(15);
        panelDetalle.add(txtCodigo);

        add(panelDetalle, BorderLayout.CENTER);

        // Panel de botones (abajo)
        JPanel panelInferior = new JPanel();
        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(this::registrarPatrocinio);
        panelInferior.add(btnAceptar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> this.dispose());
        panelInferior.add(btnCancelar);

        add(panelInferior, BorderLayout.SOUTH);

        // Inicializar combo de ediciones
        if (!eventosEdiciones.isEmpty()) {
            String primerEvento = cbEventos.getItemAt(0);
            cbEventos.setSelectedItem(primerEvento);
            for (String ed : eventosEdiciones.get(primerEvento)) cbEdiciones.addItem(ed);
        }

        setVisible(true);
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

            ICPI.AltaPatrocinio(
                    nombreEdicion,
                    institucion.getId(),
                    (NivelPatrocinio) cbNivel.getSelectedItem(),
                    new BigDecimal(txtAporte.getText().trim()),
                    tipoRegistro.getId(),
                    LocalDate.now(),
                    Integer.parseInt(txtCantidadRegistros.getText().trim()),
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
