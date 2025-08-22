package presentacion;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.GridBagLayout;
import javax.swing.JComboBox;
public class RegistroAEdiciónDeEvento extends JInternalFrame {
	private JButton btnAceptar, btnCancelar;
	public RegistroAEdiciónDeEvento() {
		super("Registro a edicion de evento",true,true, true);
		setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setSize(450, 300);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

     
        JLabel lblComboEventos = new JLabel("Eventos:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblComboEventos, gbc);

       
        JComboBox<String> comboEventos = new JComboBox<>(new String[]{"Evento1", "Evento2"});
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        panel.add(comboEventos, gbc);

      
        JLabel lblComboEdicionEventos = new JLabel("Ediciones del evento:");
        gbc.gridy = 2;
        panel.add(lblComboEdicionEventos, gbc);

        
        JComboBox<String> comboEdicionEventos = new JComboBox<>(new String[]{"Bienvenida evento 1", "Capacitación evento 1"});
        gbc.gridy = 3;
        panel.add(comboEdicionEventos, gbc);

        
        JLabel lblComboTiporeg = new JLabel("Tipos de registro:");
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        panel.add(lblComboTiporeg, gbc);

        
        JLabel lblComboAsistentes = new JLabel("Asistentes:");
        gbc.gridx = 1;
        gbc.gridy = 4;
        panel.add(lblComboAsistentes, gbc);

      
        JComboBox<String> combo3 = new JComboBox<>(new String[]{"Tipo1", "Tipo2"});
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(combo3, gbc);

        // Combo derecho
        JComboBox<String> combo4 = new JComboBox<>(new String[]{"A1", "A2"});
        gbc.gridx = 1;
        gbc.gridy = 5;
        panel.add(combo4, gbc);

      
        btnAceptar = new JButton("Aceptar");
        gbc.gridx = 0;
        gbc.gridy = 6;
        panel.add(btnAceptar, gbc);

        btnCancelar = new JButton("Cancelar");
        gbc.gridx = 1;
        gbc.gridy = 6;
        panel.add(btnCancelar, gbc);

        
        add(panel);
		setVisible(true);
		
	}
	

}
