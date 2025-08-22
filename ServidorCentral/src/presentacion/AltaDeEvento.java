package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.ListSelectionModel;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.GridBagLayout;
import java.util.Date;
import javax.swing.JCheckBox;


public class AltaDeEvento extends JInternalFrame {

    private JTextField tNombre;
    private JTextArea tDescripcion;
    private JSpinner sFechaAlta;
    private JTextField tSigla;
    private JList<String> lCategorias;
    private DefaultListModel<String> cat;
    private JCheckBox multiple;

    public AltaDeEvento() {
        super("Alta de Evento", true, true, true, true);
        setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        setSize(550, 380);
        setLayout(new BorderLayout());
        setVisible(true);

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        JLabel nombre = new JLabel("Nombre:");
        tNombre = new JTextField(20);
        panel.add(nombre);
        panel.add(tNombre);

        JLabel descripcion = new JLabel("Descripción:");
        tDescripcion = new JTextArea(4, 20);
        tDescripcion.setLineWrap(true);
        tDescripcion.setWrapStyleWord(true);
        JScrollPane spDescripcion = new JScrollPane(tDescripcion,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        panel.add(descripcion);
        panel.add(spDescripcion);

        //(dd/mm/yyyy)
        JLabel fecha = new JLabel("Fecha de alta:");
        sFechaAlta = new JSpinner(new SpinnerDateModel(new Date(), null, null, java.util.Calendar.DAY_OF_MONTH));
        sFechaAlta.setEditor(new JSpinner.DateEditor(sFechaAlta, "dd/MM/yyyy"));
        panel.add(fecha);
        panel.add(sFechaAlta);

        JLabel sigla = new JLabel("Sigla:");
        tSigla = new JTextField(12);
        panel.add(sigla);
        panel.add(tSigla);

       
        panel.add(new JLabel("Categorías:"));
        cat = new DefaultListModel<>();
        cat.addElement("Evento1");
        cat.addElement("Evento2");
        cat.addElement("Evento3");
        lCategorias = new JList<>(cat);
        lCategorias.setVisibleRowCount(5);

        // Por defecto uno solo
        lCategorias.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane spCategorias = new JScrollPane(lCategorias);
        panel.add(spCategorias);

        panel.add(new JLabel("Selección de multiples categorias:"));
        JCheckBox multiple = new JCheckBox("Si");
        multiple.addActionListener(e -> {
            if (multiple.isSelected()) {
            	// Con ctrl se pueden seleccionar mas de 1, hay que ver si encontramos manera mas sencilla para el administrador, pero con JList se puede hacer esto al menos.
            	lCategorias.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
            } else {
            	lCategorias.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
            }
        });
        panel.add(multiple);
        

        
        JButton bAceptar = new JButton("Aceptar");
        JButton bCancelar = new JButton("Cancelar");
        panel.add(bAceptar);
        panel.add(bCancelar);

        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.add(panel);
        add(panelCentral, BorderLayout.CENTER);
    }

 
}
