package paneles;

import javax.swing.*;
import java.awt.*;
import modules.Producto;

public class panelProducto {

    public JPanel getPanel( String listaProductos) {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel titulo = new JLabel("Producto");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(20, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        mainPanel.add(titulo, gbc);

        JPanel panelProductos = new JPanel(new GridLayout(2, 4, 20, 20));
        for (int i = 0; i < 8; i++) {
            panelProductos.add(new Producto());
        }

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 20, 20, 20);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1;
        gbc.weighty = 1;
        mainPanel.add(panelProductos, gbc);

        return mainPanel;
    }
}
