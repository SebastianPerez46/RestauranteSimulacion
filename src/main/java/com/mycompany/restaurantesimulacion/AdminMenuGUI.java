package com.mycompany.restaurantesimulacion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class AdminMenuGUI extends JFrame {

    private final UserSelectionGUI parentFrame;
    private final Admin admin;
    private final Menu menu;
    private final ArrayList<Pedido> historialPedidos;
    private final ColaPrioridad colaPedidos;

    // constructor principal
    public AdminMenuGUI(UserSelectionGUI parentFrame, Admin admin, Menu menu, ArrayList<Pedido> historialPedidos, ColaPrioridad colaPedidos) {
        this.parentFrame = parentFrame;
        this.admin = admin;
        this.menu = menu;
        this.historialPedidos = historialPedidos;
        this.colaPedidos = colaPedidos;
        
        setTitle("Menú de administración | Usuario: " + admin.getNombre());
        setSize(600, 450); // ventana más grande
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        // establecer layout principal con márgenes mayores
        setLayout(new BorderLayout(25, 25)); 
        
        // panel principal
        JPanel mainPanel = new JPanel(new GridLayout(3, 2, 20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40)); // margen lateral mayor
        // componentes de botones
        JButton addProductButton = createMenuButton("1. Agregar producto");
        JButton removeProductButton = createMenuButton("2. Eliminar producto");
        JButton viewMenuButton = createMenuButton("3. Ver menú completo");
        JButton manageQueueButton = createMenuButton("4. Gestionar pedidos (cola)");
        JButton viewHistoryButton = createMenuButton("5. Ver historial");
        JButton backButton = createMenuButton("6. Volver", new Color(170, 0, 0));
        JButton exitButton = createMenuButton("7. Salir del sistema", new Color(100, 0, 0)); // nuevo botón salir

        // agregar componentes al panel
        mainPanel.add(addProductButton);
        mainPanel.add(removeProductButton);
        mainPanel.add(viewMenuButton);
        mainPanel.add(manageQueueButton);
        mainPanel.add(viewHistoryButton);
        mainPanel.add(backButton);
        
        // panel inferior para el botón de salir
        JPanel exitPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        exitPanel.add(exitButton);

        add(mainPanel, BorderLayout.CENTER);
        add(exitPanel, BorderLayout.SOUTH);
        
        // listeners
        addProductButton.addActionListener(e -> addProduct());
        removeProductButton.addActionListener(e -> removeProduct());
        viewMenuButton.addActionListener(e -> menu.mostrarMenu());
        manageQueueButton.addActionListener(e -> openQueueDisplay());
        viewHistoryButton.addActionListener(e -> showHistory());
        backButton.addActionListener(e -> goBack());
        exitButton.addActionListener(e -> System.exit(0)); // acción de salir

        setVisible(true);
        // la principal se oculta
        parentFrame.setVisible(false);
    }
    
    // lógica para agregar producto
    private void addProduct() {
        try {
            String nombre = JOptionPane.showInputDialog(this, "Nombre del producto:");
            if (nombre == null || nombre.trim().isEmpty()) return;
            
            double precio = Double.parseDouble(JOptionPane.showInputDialog(this, "Precio:"));
            String categoria = JOptionPane.showInputDialog(this, "Categoría:");
            int stock = Integer.parseInt(JOptionPane.showInputDialog(this, "Stock inicial:"));
            
            int newId = RestauranteSimulacion.getNextPedidoId();
            Producto nuevoProducto = new Producto(newId, nombre.trim(), precio, categoria.trim(), stock);
            
            admin.agregarProducto(menu, nuevoProducto);
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error de número.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // lógica para eliminar producto
    private void removeProduct() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre del producto a eliminar:\n\n" + menu.mostrarMenuString());
        if (nombre != null && !nombre.trim().isEmpty()) {
            admin.eliminarProducto(menu, nombre.trim());
        }
    }
    
    // abrir la ventana de visualización de la cola
    private void openQueueDisplay() {
        if (colaPedidos == null) {
            JOptionPane.showMessageDialog(this, "Error: Cola no disponible.", "Error interno", JOptionPane.ERROR_MESSAGE);
            return;
        }
        new QueueDisplayGUI(colaPedidos, historialPedidos);
    }

    // mostrar la lista de pedidos completados
    private void showHistory() {
        if (historialPedidos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Historial vacío.", "Historial", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder("--- Historial de pedidos ---\n\n");
        for (Pedido p : historialPedidos) {
            sb.append(p.toString()).append("\n");
            sb.append("  Productos: ").append(p.getProductos().size()).append(" ítems\n");
            String tipo = p.isEsVIP() ? "vip" : "normal"; 
            sb.append("  Prioridad: ").append(tipo).append("\n");
            sb.append("---------------------------------\n");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 300));
        JOptionPane.showMessageDialog(this, scrollPane, "Historial completo", JOptionPane.PLAIN_MESSAGE);
    }
    
    // cerrar y volver a la principal
    private void goBack() {
        this.dispose();
        parentFrame.setVisible(true);
    }

    // método para crear botones con estilo
    private JButton createMenuButton(String text) {
        return createMenuButton(text, new Color(70, 130, 180));
    }
    
    private JButton createMenuButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("sansserif", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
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
}