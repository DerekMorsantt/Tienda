package views;

import javax.swing.*;
import java.awt.*;
import paneles.panelBuscador;
import paneles.panelProducto;

public class Dashboard {

    JFrame miVentana;

    public Dashboard(String listaProductos) {
        miVentana = new JFrame();
        miVentana.setTitle("Fake Store");
        miVentana.setSize(1300, 800);
        miVentana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        miVentana.setLayout(new BorderLayout());
        miVentana.setLocationRelativeTo(null);

        panelProducto loginPanel = new panelProducto();
        miVentana.add(loginPanel.getPanel(listaProductos), BorderLayout.CENTER);

        panelBuscador panelBanner = new panelBuscador();
        miVentana.add(panelBanner.getBanner(), BorderLayout.WEST);

        miVentana.setVisible(true);
    }
}
