/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema;

import model.Gimnasio;
import controller.GimnasioController;
import view.VentanaPrincipal;

/**
 *
 * @author James
 */
public class Main {

    public static void main(String[] args) {
        Gimnasio gimnasio = new Gimnasio();
        GimnasioController controller = new GimnasioController(gimnasio);

        javax.swing.SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal(gimnasio, controller).setVisible(true);
        });
    }
}
