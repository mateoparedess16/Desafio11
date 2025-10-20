/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package swing.clase4;

import controlador.ControladorConversor;
import modelo.Conversor;
import vista.FrmConversor;

public class SwingClase4 {
    public static void main(String[] args) {
        FrmConversor vista = new FrmConversor();
        Conversor modelo = new Conversor();
        ControladorConversor controlador = new ControladorConversor(vista, modelo);
        vista.setVisible(true);
    }
}
