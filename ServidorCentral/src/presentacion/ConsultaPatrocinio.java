package presentacion;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import logica.ControladorEvento;
import logica.ControladorPatrocinioInstitucion;
import datatypes.DTPatrocinio;
import datatypes.DTInstitucion;

public class ConsultaPatrocinio extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    private JComboBox<String> cbEventos;
    private JComboBox<String> cbEdiciones;
    private JComboBox<String> cbPatrocinios;
    private JTextArea txtDetallePatrocinio;

    private ControladorPatrocinioInstitucion ICPI;
    private ControladorEvento ICE;

    public ConsultaPatrocinio(ControladorPatrocinioInstitucion ICPI, ControladorEvento ICE) {
        super("Consulta de Patrocinio", true, true, true);
        this.ICPI = ICPI;
        this.ICE = ICE;

        setSize(700, 500);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        panel.add(new JLabel("Evento:"));
        cbEventos = new JComboBox<>();
        List<String> eventos = new ArrayList<>(ICE.listarEventos()); // casteo a ArrayList
        for (String evento : eventos) cbEventos.addItem(evento);
        panel.add(cbEventos);

        panel.add(new JLabel("Edición:"));
        cbEdiciones = new JComboBox<>();
        panel.add(cbEdiciones);

        panel.add(new JLabel("Patrocinio:"));
        cbPatrocinios = new JComboBox<>();
        panel.add(cbPatrocinios);

        txtDetallePatrocinio = new JTextArea(10, 40);
        txtDetallePatrocinio.setEditable(false);
        JScrollPane scrollDetalle = new JScrollPane(txtDetallePatrocinio);

        JPanel panelSuperior = new JPanel(new GridBagLayout());
        panelSuperior.add(panel);

        add(panelSuperior, BorderLayout.NORTH);
        add(scrollDetalle, BorderLayout.CENTER);

        // Listeners para llenar comboBox de ediciones
        cbEventos.addActionListener(e -> {
            String eventoSeleccionado = (String) cbEventos.getSelectedItem();
            cbEdiciones.removeAllItems();
            cbPatrocinios.removeAllItems();
            txtDetallePatrocinio.setText("");

            if (eventoSeleccionado != null) {
                List<String> ediciones = new ArrayList<>(ICE.obtenerEdiciones(eventoSeleccionado)); // casteo
                for (String ed : ediciones) cbEdiciones.addItem(ed);
            }
        });

        // Listener para llenar comboBox de patrocinios
        cbEdiciones.addActionListener(e -> {
            String nombreEdicion = (String) cbEdiciones.getSelectedItem();
            cbPatrocinios.removeAllItems();
            txtDetallePatrocinio.setText("");

            if (nombreEdicion != null) {
                List<DTInstitucion> instituciones = ICPI.obtenerInstituciones();
                for (DTInstitucion inst : instituciones) {
                    if (ICPI.ObtenerDetalles(inst.getId(), nombreEdicion) != null) {
                        cbPatrocinios.addItem(inst.getNombre());
                    }
                }
            }
        });

        // Listener para mostrar detalles del patrocinio seleccionado
        cbPatrocinios.addActionListener(e -> {
            String nombreInstitucion = (String) cbPatrocinios.getSelectedItem();
            String nombreEdicion = (String) cbEdiciones.getSelectedItem();
            txtDetallePatrocinio.setText("");

            if (nombreInstitucion != null && nombreEdicion != null) {
                DTInstitucion inst = ICPI.obtenerInstituciones().stream()
                        .filter(i -> i.getNombre().equals(nombreInstitucion))
                        .findFirst()
                        .orElse(null);

                if (inst != null) {
                    DTPatrocinio p = ICPI.ObtenerDetalles(inst.getId(), nombreEdicion);
                    if (p != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Institución: ").append(nombreInstitucion).append("\n");
                        sb.append("Edición: ").append(nombreEdicion).append("\n");
                        sb.append("Nivel: ").append(p.getNivel()).append("\n");
                        sb.append("Aporte económico: ").append(p.getAporte()).append("\n");
                        sb.append("Código: ").append(p.getCodigoPromocional()).append("\n");
                        sb.append("Max. entradas gratuitas: ").append(p.getMaxEntradasPatrocinadas()).append("\n");
                        sb.append("Fecha alta: ").append(p.getFecha()).append("\n");

                        txtDetallePatrocinio.setText(sb.toString());
                    }
                }
            }
        });

        setVisible(true);
    }
}
