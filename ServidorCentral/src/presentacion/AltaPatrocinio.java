package presentacion;

import javax.swing.*;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;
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
    private List<DTInstitucion> institucionesList;  // para buscar la institución por nombre
    private Map<String, List<String>> eventosEdiciones; // evento → lista de ediciones

    public AltaPatrocinio(ControladorPatrocinioInstitucion ICPI) {
        super("Alta de Patrocinio", true, true, true, true);
        this.ICPI = ICPI;

        setSize(600, 400);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        // Eventos
        panel.add(new JLabel("Evento:"));
        cbEventos = new JComboBox<>();
        eventosEdiciones = ICPI.listarEventosYEdiciones(); // nuevo método en el controlador
        for (String evento : eventosEdiciones.keySet()) cbEventos.addItem(evento);
        panel.add(cbEventos);

        // Ediciones
        panel.add(new JLabel("Edición:"));
        cbEdiciones = new JComboBox<>();    
        panel.add(cbEdiciones);

        cbEventos.addActionListener(e -> {
            String eventoSeleccionado = (String) cbEventos.getSelectedItem();
            cbEdiciones.removeAllItems();
            if (eventoSeleccionado != null && eventosEdiciones.containsKey(eventoSeleccionado)) {
                List<String> ediciones = eventosEdiciones.get(eventoSeleccionado);
                for (String ed : ediciones) cbEdiciones.addItem(ed);
            }
        });

        // Instituciones
        panel.add(new JLabel("Institución:"));
        cbInstituciones = new JComboBox<>();
        institucionesList = ICPI.obtenerInstituciones();
        for (DTInstitucion dt : institucionesList) cbInstituciones.addItem(dt.getNombre());
        panel.add(cbInstituciones);

        // Nivel de patrocinio
        panel.add(new JLabel("Nivel de Patrocinio:"));
        cbNivel = new JComboBox<>(NivelPatrocinio.values());
        panel.add(cbNivel);

        // Aporte económico
        panel.add(new JLabel("Aporte económico:"));
        txtAporte = new JTextField(15);
        panel.add(txtAporte);

        // Tipo de registro
        panel.add(new JLabel("Tipo de Registro:"));
        cbTipoRegistro = new JComboBox<>();
        List<DTTipoRegistro> tipos = ICPI.obtenerTiposRegistro();
        for (DTTipoRegistro tr : tipos) cbTipoRegistro.addItem(tr);
        panel.add(cbTipoRegistro);

        // Cantidad de registros gratuitos
        panel.add(new JLabel("Cantidad de registros gratuitos:"));
        txtCantidadRegistros = new JTextField(15);
        panel.add(txtCantidadRegistros);    

        // Código de patrocinio
        panel.add(new JLabel("Código de patrocinio:"));
        txtCodigo = new JTextField(15);
        panel.add(txtCodigo);

        // Botones
        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(this::registrarPatrocinio);
        panel.add(btnAceptar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> this.dispose());
        panel.add(btnCancelar);

        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.add(panel);
        add(panelCentral);
        setVisible(true);

        // Inicializar ediciones
        if (!eventosEdiciones.isEmpty()) {
            String primerEvento = cbEventos.getItemAt(0);
            cbEventos.setSelectedItem(primerEvento);
            for (String ed : eventosEdiciones.get(primerEvento)) cbEdiciones.addItem(ed);
        }

        // 👉 Centrar automáticamente dentro del desktop cuando se abre
        addInternalFrameListener(new InternalFrameAdapter() {
            @Override
            public void internalFrameOpened(InternalFrameEvent e) {
                if (getDesktopPane() != null) {
                    int x = (getDesktopPane().getWidth() - getWidth()) / 2;
                    int y = (getDesktopPane().getHeight() - getHeight()) / 2;
                    setLocation(x, y);
                }
            }
        });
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
