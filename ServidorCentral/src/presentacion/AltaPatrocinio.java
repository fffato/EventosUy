package presentacion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import logica.ControladorEvento;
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
    private JComboBox<DTInstitucion> cbInstituciones;
    private JComboBox<NivelPatrocinio> cbNivel;
    private JComboBox<DTTipoRegistro> cbTipoRegistro;
    private JTextField txtAporte, txtCantidadRegistros, txtCodigo;

    private ControladorPatrocinioInstitucion ICPI;
    private ControladorEvento ICE;

    public AltaPatrocinio(ControladorPatrocinioInstitucion ICPI, ControladorEvento ICE) {
        super("Alta de Patrocinio", true, true, true);
        this.ICPI = ICPI;
        this.ICE = ICE;

        setSize(600, 400);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        // Evento
        panel.add(new JLabel("Evento:"));
        cbEventos = new JComboBox<>();
        List<String> eventos = new ArrayList<>(ICE.listarEventos());
        for (String evento : eventos) cbEventos.addItem(evento);
        panel.add(cbEventos);

        // Edición
        panel.add(new JLabel("Edición:"));
        cbEdiciones = new JComboBox<>();
        panel.add(cbEdiciones);

        cbEventos.addActionListener(e -> {
            String eventoSeleccionado = (String) cbEventos.getSelectedItem();
            cbEdiciones.removeAllItems();
            if (eventoSeleccionado != null) {
                List<String> ediciones = new ArrayList<>(ICE.obtenerEdiciones(eventoSeleccionado));
                for (String ed : ediciones) cbEdiciones.addItem(ed);
            }
        });

        
        panel.add(new JLabel("Institución:"));
        cbInstituciones = new JComboBox<>();
        List<DTInstitucion> instituciones = ICPI.obtenerInstituciones();
        for (DTInstitucion dt : instituciones) cbInstituciones.addItem(dt);
        panel.add(cbInstituciones);

        
        panel.add(new JLabel("Nivel de Patrocinio:"));
        cbNivel = new JComboBox<>(NivelPatrocinio.values());
        panel.add(cbNivel);
        panel.add(new JLabel("Aporte económico:"));
        txtAporte = new JTextField(15);
        panel.add(txtAporte);

        panel.add(new JLabel("Tipo de Registro:"));
        cbTipoRegistro = new JComboBox<>();
        List<DTTipoRegistro> tipos = ICPI.obtenerTiposRegistro();
        for (DTTipoRegistro tr : tipos) cbTipoRegistro.addItem(tr);
        panel.add(cbTipoRegistro);

        panel.add(new JLabel("Cantidad de registros gratuitos:"));
        txtCantidadRegistros = new JTextField(15);
        panel.add(txtCantidadRegistros);

   
        panel.add(new JLabel("Código de patrocinio:"));
        txtCodigo = new JTextField(15);
        panel.add(txtCodigo);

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

        if (!eventos.isEmpty()) {
            cbEventos.setSelectedIndex(0);
            String primerEvento = eventos.get(0);
            List<String> ediciones = new ArrayList<>(ICE.obtenerEdiciones(primerEvento));
            for (String ed : ediciones) cbEdiciones.addItem(ed);
        }
    }

    private void registrarPatrocinio(ActionEvent e) {
        try {
            String nombreEdicion = (String) cbEdiciones.getSelectedItem();
            DTInstitucion institucion = (DTInstitucion) cbInstituciones.getSelectedItem();
            DTTipoRegistro tipoRegistro = (DTTipoRegistro) cbTipoRegistro.getSelectedItem();

            ICPI.AltaPatrocinio(
                    nombreEdicion,
                    institucion.getId(),
                    (NivelPatrocinio) cbNivel.getSelectedItem(),
                    new BigDecimal(txtAporte.getText().trim()),
                    tipoRegistro.getId(),
                    LocalDate.now(),
                    Integer.parseInt(txtCantidadRegistros.getText().trim()),
                    txtCodigo.getText().trim()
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
