package presentacion;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import java.awt.BorderLayout;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import java.awt.GridLayout;
import javax.swing.JLabel;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JButton;

public class ConsultaRegistroAEvento extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ConsultaRegistroAEvento frame = new ConsultaRegistroAEvento();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ConsultaRegistroAEvento() {
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(new GridLayout(1, 0, 0, 0));
		
		JPanel panel = new JPanel();
		getContentPane().add(panel);
		GridBagLayout gbl_panel = new GridBagLayout();
		gbl_panel.columnWidths = new int[]{55, 79, 146, 143, 0};
		gbl_panel.rowHeights = new int[]{48, 26, 39, 26, 76, 0, 0};
		gbl_panel.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		gbl_panel.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		panel.setLayout(gbl_panel);
		
		JLabel lblAsistentes = new JLabel("Asistentes:");
		GridBagConstraints gbc_lblAsistentes = new GridBagConstraints();
		gbc_lblAsistentes.fill = GridBagConstraints.HORIZONTAL;
		gbc_lblAsistentes.insets = new Insets(0, 0, 5, 5);
		gbc_lblAsistentes.gridx = 1;
		gbc_lblAsistentes.gridy = 1;
		panel.add(lblAsistentes, gbc_lblAsistentes);
		
		JComboBox comboBox = new JComboBox();
		GridBagConstraints gbc_comboBox = new GridBagConstraints();
		gbc_comboBox.anchor = GridBagConstraints.NORTH;
		gbc_comboBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBox.insets = new Insets(0, 0, 5, 0);
		gbc_comboBox.gridx = 3;
		gbc_comboBox.gridy = 1;
		panel.add(comboBox, gbc_comboBox);
		
		JLabel lblRegistros = new JLabel("Registros:");
		GridBagConstraints gbc_lblRegistros = new GridBagConstraints();
		gbc_lblRegistros.anchor = GridBagConstraints.WEST;
		gbc_lblRegistros.insets = new Insets(0, 0, 5, 5);
		gbc_lblRegistros.gridx = 1;
		gbc_lblRegistros.gridy = 3;
		panel.add(lblRegistros, gbc_lblRegistros);
		
		JComboBox comboBox_1 = new JComboBox();
		GridBagConstraints gbc_comboBox_1 = new GridBagConstraints();
		gbc_comboBox_1.insets = new Insets(0, 0, 5, 0);
		gbc_comboBox_1.anchor = GridBagConstraints.NORTH;
		gbc_comboBox_1.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBox_1.gridx = 3;
		gbc_comboBox_1.gridy = 3;
		panel.add(comboBox_1, gbc_comboBox_1);
		
		JButton btnCancelar = new JButton("Cancelar");
		GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
		gbc_btnCancelar.insets = new Insets(0, 0, 0, 5);
		gbc_btnCancelar.gridx = 2;
		gbc_btnCancelar.gridy = 5;
		panel.add(btnCancelar, gbc_btnCancelar);
		
		JButton btnAceptar = new JButton("Aceptar");
		GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
		gbc_btnAceptar.gridx = 3;
		gbc_btnAceptar.gridy = 5;
		panel.add(btnAceptar, gbc_btnAceptar);

	}
}
