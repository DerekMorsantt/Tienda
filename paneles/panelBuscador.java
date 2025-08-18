package paneles;

import javax.swing.*;
import java.awt.*;

public class panelBuscador {
    public JPanel getBanner() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setPreferredSize(new Dimension(300, 400));
        panel.setBackground(new Color(0, 0, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 10, 20);
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel labelBuscar = new JLabel("Buscar");
        labelBuscar.setForeground(Color.WHITE);
        labelBuscar.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(labelBuscar, gbc);

        gbc.gridy = 1;
        JTextField entradaContrasenna = new JTextField(20);
        entradaContrasenna.setPreferredSize(new Dimension(300, 40));
        panel.add(entradaContrasenna, gbc);

        gbc.gridy = 2;
        JButton botonBuscar = new JButton("Buscar");
        botonBuscar.setPreferredSize(new Dimension(100, 40));
        panel.add(botonBuscar, gbc);

        gbc.gridy = 3;
        gbc.weighty = 1.0;
        panel.add(new JLabel(), gbc);

        return panel;
    }
}
