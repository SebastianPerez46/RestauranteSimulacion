package com.mycompany.restaurantesimulacion;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class UserSelectionGUI extends JFrame {
    
    private ColaPrioridad colaPedidos;
    private ArrayList<Pedido> historialPedidos;
    private Menu menu;
    private int nextPedidoId;
    
    public UserSelectionGUI(ColaPrioridad colaPedidos, ArrayList<Pedido> historialPedidos, Menu menu, int idPedido) {
        this.colaPedidos = colaPedidos;
        this.historialPedidos = historialPedidos;
        this.menu = menu;
        this.nextPedidoId = idPedido;

        setTitle("Restaurante Simulación - Selección de Usuario");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        Font titleFont = new Font("SansSerif", Font.BOLD, 20);
        Font buttonFont = new Font("SansSerif", Font.PLAIN, 14);

        JLabel titleLabel = new JLabel("¿Qué tipo de usuario es usted?", SwingConstants.CENTER);
        titleLabel.setFont(titleFont);
        
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JButton adminButton = createStyledButton("1. Administrador", buttonFont, new Color(70, 130, 180));
        adminButton.addActionListener(e -> openAdminMenu());

        JButton clientButton = createStyledButton("2. Cliente", buttonFont, new Color(60, 179, 113));
        clientButton.addActionListener(e -> openClientMenu());

        JButton exitButton = createStyledButton("3. Salir", buttonFont, new Color(220, 20, 60));
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(adminButton);
        buttonPanel.add(clientButton);
        buttonPanel.add(exitButton);

        add(titleLabel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        
        setVisible(true);
    }
    
    private JButton createStyledButton(String text, Font font, Color color) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(color.darker(), 2));
        
        Color lighterColor = color.brighter();
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(lighterColor);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });
        return button;
    }

    private void openAdminMenu() {
        String nombreAdmin = JOptionPane.showInputDialog(this, "Ingrese su nombre (Admin):");
        if (nombreAdmin != null && !nombreAdmin.trim().isEmpty()) {
            Admin admin = new Admin(nombreAdmin.trim(), 0, "Administrador");
            
            new AdminMenuGUI(this, admin, menu, historialPedidos, colaPedidos);
            this.setVisible(false);
        } else if (nombreAdmin != null) {
            JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío.");
        }
    }

        private void openClientMenu() {
    // Ya no preguntamos nada aquí. ClientMenuGUI se encarga de todo.
    
        new ClientMenuGUI(menu, colaPedidos, historialPedidos, nextPedidoId);
    this.setVisible(false);
}
}