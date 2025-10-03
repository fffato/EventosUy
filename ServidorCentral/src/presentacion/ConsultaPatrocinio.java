package presentacion;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import logica.ControladorPatrocinioInstitucion;
import datatypes.DTPatrocinio;
import datatypes.DTEdicion;
import datatypes.EstadoEdicion;
import datatypes.DTInstitucion;

public class ConsultaPatrocinio extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    private JComboBox<String> cbEventos;
    private JComboBox<String> cbEdiciones;
    private JComboBox<String> cbPatrocinios;
    private JButton btnCancelar;

    private JTextField tfInstitucion;
    private JTextField tfEdicion;
    private JTextField tfNivel;
    private JTextField tfAporte;
    private JTextField tfCodigo;
    private JTextField tfMaxEntradas;
    private JTextField tfFecha;

    private ControladorPatrocinioInstitucion ICPI;

    public ConsultaPatrocinio(ControladorPatrocinioInstitucion ICPI) {
        super("Consulta de Patrocinio", true, true, true);
        this.ICPI = ICPI;

        setSize(700, 500);
        setLayout(new BorderLayout());

        JPanel panelSeleccion = new JPanel(new GridLayout(0, 2, 10, 10));

        panelSeleccion.add(new JLabel("Evento:"));
        cbEventos = new JComboBox<>();
        Map<String, List<String>> eventosYEdiciones = ICPI.listarEventosYEdiciones();
        for (String evento : eventosYEdiciones.keySet()) cbEventos.addItem(evento);
        panelSeleccion.add(cbEventos);

        panelSeleccion.add(new JLabel("Edición:"));
        cbEdiciones = new JComboBox<>();
        panelSeleccion.add(cbEdiciones);

        panelSeleccion.add(new JLabel("Patrocinio:"));
        cbPatrocinios = new JComboBox<>();
        panelSeleccion.add(cbPatrocinios);

        add(panelSeleccion, BorderLayout.NORTH);

        JPanel panelDetalle = new JPanel(new GridLayout(0, 2, 10, 10));
        tfInstitucion = new JTextField(20); tfInstitucion.setEditable(false);
        tfEdicion = new JTextField(20); tfEdicion.setEditable(false);
        tfNivel = new JTextField(20); tfNivel.setEditable(false);
        tfAporte = new JTextField(20); tfAporte.setEditable(false);
        tfCodigo = new JTextField(20); tfCodigo.setEditable(false);
        tfMaxEntradas = new JTextField(20); tfMaxEntradas.setEditable(false);
        tfFecha = new JTextField(20); tfFecha.setEditable(false);

        panelDetalle.add(new JLabel("Institucion:")); panelDetalle.add(tfInstitucion);
        panelDetalle.add(new JLabel("Edicion:")); panelDetalle.add(tfEdicion);
        panelDetalle.add(new JLabel("Nivel:")); panelDetalle.add(tfNivel);
        panelDetalle.add(new JLabel("Aporte economico:")); panelDetalle.add(tfAporte);
        panelDetalle.add(new JLabel("Codigo:")); panelDetalle.add(tfCodigo);
        panelDetalle.add(new JLabel("Max. entradas gratuitas:")); panelDetalle.add(tfMaxEntradas);
        panelDetalle.add(new JLabel("Fecha alta:")); panelDetalle.add(tfFecha);

        add(panelDetalle, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel();
        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> this.dispose());
        panelInferior.add(btnCancelar);
        add(panelInferior, BorderLayout.SOUTH);

        cbEventos.addActionListener(e -> {
            String eventoSeleccionado = (String) cbEventos.getSelectedItem();
            cbEdiciones.removeAllItems();
            cbPatrocinios.removeAllItems();
            limpiarCampos();
            if (eventoSeleccionado != null) {
                List<String> ediciones = eventosYEdiciones.get(eventoSeleccionado);
                if (ediciones != null) {
                    for (String ed : ediciones) {
                    	DTEdicion dted = ICPI.obtenerDTEdicion(ed);
                    	if (dted.getEstado()==EstadoEdicion.ACEPTADA) {
                    	cbEdiciones.addItem(ed);
                    	}
                    }
                    	
                }
            }
        });

        cbEdiciones.addActionListener(e -> {
            String nombreEdicion = (String) cbEdiciones.getSelectedItem();
            cbPatrocinios.removeAllItems();
            limpiarCampos();
            if (nombreEdicion != null) {
                List<DTInstitucion> instituciones = ICPI.obtenerInstituciones();
                for (DTInstitucion inst : instituciones) {
                    if (ICPI.ObtenerDetalles(inst.getId(), nombreEdicion) != null) {
                        cbPatrocinios.addItem(inst.getNombre());
                    }
                }
            }
        });

        cbPatrocinios.addActionListener(e -> {
            String nombreInstitucion = (String) cbPatrocinios.getSelectedItem();
            String nombreEdicion = (String) cbEdiciones.getSelectedItem();
            if (nombreInstitucion != null && nombreEdicion != null) {
                DTInstitucion inst = ICPI.obtenerInstituciones().stream()
                        .filter(i -> i.getNombre().equals(nombreInstitucion))
                        .findFirst()
                        .orElse(null);
                if (inst != null) {
                    DTPatrocinio p = ICPI.ObtenerDetalles(inst.getId(), nombreEdicion);
                    if (p != null) {
                        tfInstitucion.setText(nombreInstitucion);
                        tfEdicion.setText(nombreEdicion);
                        tfNivel.setText(p.getNivel().toString());
                        tfAporte.setText(p.getAporte().toString());
                        tfCodigo.setText(p.getCodigoPromocional());
                        tfMaxEntradas.setText(String.valueOf(p.getMaxEntradasPatrocinadas()));
                        tfFecha.setText(p.getFecha().toString());
                    }
                }
            }
        });

        setVisible(true);
    }

    private void limpiarCampos() {
        tfInstitucion.setText("");
        tfEdicion.setText("");
        tfNivel.setText("");
        tfAporte.setText("");
        tfCodigo.setText("");
        tfMaxEntradas.setText("");
        tfFecha.setText("");
    }
}
