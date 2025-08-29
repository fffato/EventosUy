package presentacion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import logica.ControladorPatrocinioInstitucionImpl;
import datatypes.NivelPatrocinio;
import datatypes.DTTipoRegistro;
import datatypes.DTInstitucion;
import excepciones.CostoExcedidoException;
import excepciones.PatrocinioYaExiste;

public class AltaPatrocinio extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtEdicion, txtAporte, txtCantidadRegistros, txtCodigo;
    private JComboBox<DTInstitucion> cbInstituciones;
    private JComboBox<NivelPatrocinio> cbNivel;
    private JComboBox<DTTipoRegistro> cbTipoRegistro;

    private ControladorPatrocinioInstitucionImpl controlador;

    public AltaPatrocinio() {
        super("Alta de Patrocinio", true, true, true);
        setSize(600, 400);
        setLayout(new BorderLayout());
        controlador = new ControladorPatrocinioInstitucionImpl();

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        panel.add(new JLabel("Edición del Evento:"));
        txtEdicion = new JTextField(15);
        panel.add(txtEdicion);

        panel.add(new JLabel("Institución:"));
        cbInstituciones = new JComboBox<>();
        List<DTInstitucion> instituciones = controlador.obtenerInstituciones();
        for (DTInstitucion dt : instituciones) 
        	cbInstituciones.addItem(dt);
        panel.add(cbInstituciones);

        panel.add(new JLabel("Nivel de Patrocinio:"));
        cbNivel = new JComboBox<>(NivelPatrocinio.values());
        panel.add(cbNivel);

        panel.add(new JLabel("Aporte económico:"));
        txtAporte = new JTextField(15);
        panel.add(txtAporte);

        panel.add(new JLabel("Tipo de Registro:"));
        cbTipoRegistro = new JComboBox<>();
        List<DTTipoRegistro> tipos = controlador.obtenerTiposRegistro();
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
    }

    private void registrarPatrocinio(ActionEvent e) {
        try {
            DTInstitucion institucion = (DTInstitucion) cbInstituciones.getSelectedItem();
            DTTipoRegistro tipoRegistro = (DTTipoRegistro) cbTipoRegistro.getSelectedItem();

            controlador.AltaPatrocinio(
                    txtEdicion.getText().trim(),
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
