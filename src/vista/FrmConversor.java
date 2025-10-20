package vista;

import javax.swing.*;

public class FrmConversor extends JFrame {

    public FrmConversor() {
        initComponents();
    }

    // Getters para acceder desde el controlador
    public JButton getBtnConvertir() { return btnConvertir; }
    public JTextField getTxtEntrada() { return txtEntrada; }
    public JTextField getTxtResultado() { return txtResultado; }
    public JComboBox<String> getComboConversion() { return comboConversion; }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new JLabel("Ingrese temperatura:");
        jLabel2 = new JLabel("Resultado:");
        txtEntrada = new JTextField();
        txtResultado = new JTextField();
        comboConversion = new JComboBox<>();
        btnConvertir = new JButton("Convertir");

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Conversor de Temperatura");
        setLocationRelativeTo(null);

        comboConversion.setModel(new DefaultComboBoxModel<>(new String[] {
            "Celsius a Fahrenheit", 
            "Fahrenheit a Celsius"
        }));

        txtResultado.setEditable(false);

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.CENTER)
            .addGroup(layout.createSequentialGroup()
                .addGap(40)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(txtEntrada, GroupLayout.PREFERRED_SIZE, 180, GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboConversion, GroupLayout.PREFERRED_SIZE, 180, GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConvertir, GroupLayout.PREFERRED_SIZE, 180, GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(txtResultado, GroupLayout.PREFERRED_SIZE, 180, GroupLayout.PREFERRED_SIZE))
                .addGap(40))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(25)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtEntrada, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(10)
                .addComponent(comboConversion, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(15)
                .addComponent(btnConvertir)
                .addGap(15)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtResultado, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                .addGap(25)
        );

        pack();
    }

    // Variables declaration
    private JButton btnConvertir;
    private JComboBox<String> comboConversion;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JTextField txtEntrada;
    private JTextField txtResultado;
}
