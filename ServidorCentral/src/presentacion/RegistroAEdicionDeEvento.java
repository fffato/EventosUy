package presentacion;

import javax.swing.*;
import java.awt.*;

public class RegistroAEdicionDeEvento extends JInternalFrame {

    private static final long serialVersionUID = 1L;
    private JButton btnAceptar, btnCancelar;
    private JComboBox<String> comboEventos;
    private JComboBox<String> comboEdiciones;
    private JComboBox<String> comboTiposRegistro;
    private JComboBox<String> comboAsistentes;

    public RegistroAEdicionDeEvento() {
        super("Registro a edición de evento", true, true, true, true);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setSize(450, 300);

        JPanel panel = new JPanel(new GridBagLayout());
        Insets padding = new Insets(5, 5, 5, 5);

        JLabel lblEventos = new JLabel("Eventos:");
        GridBagConstraints gbcLblEventos = new GridBagConstraints();
        gbcLblEventos.gridx = 0;
        gbcLblEventos.gridy = 0;
        gbcLblEventos.gridwidth = 2;
        gbcLblEventos.insets = padding;
        gbcLblEventos.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lblEventos, gbcLblEventos);

        comboEventos = new JComboBox<>(new String[]{"Evento1", "Evento2"});
        GridBagConstraints gbcComboEventos = new GridBagConstraints();
        gbcComboEventos.gridx = 0;
        gbcComboEventos.gridy = 1;
        gbcComboEventos.gridwidth = 2;
        gbcComboEventos.weightx = 1.0;
        gbcComboEventos.insets = padding;
        gbcComboEventos.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comboEventos, gbcComboEventos);

        JLabel lblEdiciones = new JLabel("Ediciones del evento:");
        GridBagConstraints gbcLblEdiciones = new GridBagConstraints();
        gbcLblEdiciones.gridx = 0;
        gbcLblEdiciones.gridy = 2;
        gbcLblEdiciones.gridwidth = 2;
        gbcLblEdiciones.insets = padding;
        gbcLblEdiciones.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lblEdiciones, gbcLblEdiciones);

        comboEdiciones = new JComboBox<>(new String[]{"Bienvenida evento 1", "Capacitación evento 1"});
        GridBagConstraints gbcComboEdiciones = new GridBagConstraints();
        gbcComboEdiciones.gridx = 0;
        gbcComboEdiciones.gridy = 3;
        gbcComboEdiciones.gridwidth = 2;
        gbcComboEdiciones.insets = padding;
        gbcComboEdiciones.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comboEdiciones, gbcComboEdiciones);

        JLabel lblTiposRegistro = new JLabel("Tipos de registro:");
        GridBagConstraints gbcLblTiposRegistro = new GridBagConstraints();
        gbcLblTiposRegistro.gridx = 0;
        gbcLblTiposRegistro.gridy = 4;
        gbcLblTiposRegistro.insets = padding;
        gbcLblTiposRegistro.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lblTiposRegistro, gbcLblTiposRegistro);

        JLabel lblAsistentes = new JLabel("Asistentes:");
        GridBagConstraints gbcLblAsistentes = new GridBagConstraints();
        gbcLblAsistentes.gridx = 1;
        gbcLblAsistentes.gridy = 4;
        gbcLblAsistentes.insets = padding;
        gbcLblAsistentes.fill = GridBagConstraints.HORIZONTAL;
        panel.add(lblAsistentes, gbcLblAsistentes);

        comboTiposRegistro = new JComboBox<>(new String[]{"Tipo1", "Tipo2"});
        GridBagConstraints gbcComboTipos = new GridBagConstraints();
        gbcComboTipos.gridx = 0;
        gbcComboTipos.gridy = 5;
        gbcComboTipos.insets = padding;
        gbcComboTipos.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comboTiposRegistro, gbcComboTipos);

        comboAsistentes = new JComboBox<>(new String[]{"A1", "A2"});
        GridBagConstraints gbcComboAsistentes = new GridBagConstraints();
        gbcComboAsistentes.gridx = 1;
        gbcComboAsistentes.gridy = 5;
        gbcComboAsistentes.insets = padding;
        gbcComboAsistentes.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comboAsistentes, gbcComboAsistentes);

        btnAceptar = new JButton("Aceptar");
        GridBagConstraints gbcBtnAceptar = new GridBagConstraints();
        gbcBtnAceptar.gridx = 0;
        gbcBtnAceptar.gridy = 6;
        gbcBtnAceptar.insets = padding;
        panel.add(btnAceptar, gbcBtnAceptar);

        btnCancelar = new JButton("Cancelar");
        GridBagConstraints gbcBtnCancelar = new GridBagConstraints();
        gbcBtnCancelar.gridx = 1;
        gbcBtnCancelar.gridy = 6;
        gbcBtnCancelar.insets = padding;
        panel.add(btnCancelar, gbcBtnCancelar);

        add(panel);
    }

    public JButton getBtnAceptar() { return btnAceptar; }
    public JButton getBtnCancelar() { return btnCancelar; }
    public JComboBox<String> getComboEventos() { return comboEventos; }
    public JComboBox<String> getComboEdiciones() { return comboEdiciones; }
    public JComboBox<String> getComboTiposRegistro() { return comboTiposRegistro; }
    public JComboBox<String> getComboAsistentes() { return comboAsistentes; }
}
