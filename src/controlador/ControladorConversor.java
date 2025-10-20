/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.*;
import javax.swing.*;
import modelo.Conversor;
import vista.FrmConversor;

public class ControladorConversor implements ActionListener {

    private FrmConversor vista;
    private Conversor modelo;

    public ControladorConversor(FrmConversor vista, Conversor modelo) {
        this.vista = vista;
        this.modelo = modelo;
        this.vista.getBtnConvertir().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double valor = Double.parseDouble(vista.getTxtEntrada().getText().trim());
            String tipo = (String) vista.getComboConversion().getSelectedItem();
            double resultado;

            if (tipo.equals("Celsius a Fahrenheit")) {
                resultado = modelo.celsiusAFahrenheit(valor);
            } else {
                resultado = modelo.fahrenheitACelsius(valor);
            }

            vista.getTxtResultado().setText(String.format("%.2f", resultado));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(vista, "Ingrese un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

