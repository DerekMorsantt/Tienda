package modules;

import javax.swing.*;
import java.awt.*;

public class Producto extends JPanel { 

    public Producto() {
        // Configuración del panel principal
        this.setPreferredSize(new Dimension(150, 300));
        this.setBackground(Color.GRAY);
        this.setLayout(new BorderLayout());

        JPanel infoPanel = new JPanel();
        infoPanel.setPreferredSize(new Dimension(150, 20));
        infoPanel.setBackground(Color.LIGHT_GRAY);
        infoPanel.setLayout(new GridLayout(2, 1)); 

        JLabel descripcion = new JLabel("Descripción");
        descripcion.setFont(new Font("Arial", Font.PLAIN, 10)); 
        JLabel precio = new JLabel("Precio");
        precio.setFont(new Font("Arial", Font.BOLD, 10));

        infoPanel.add(descripcion);
        infoPanel.add(precio);

        this.add(infoPanel, BorderLayout.SOUTH);
    }
}
