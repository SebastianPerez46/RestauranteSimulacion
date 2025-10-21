package com.mycompany.restaurantesimulacion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ClientMenuGUI extends JFrame {

    private final Menu menu;
    private final ColaPrioridad colaPedidos;
    private final ArrayList<Pedido> historialPedidos;
    private int nextPedidoId;

    private Cliente clienteActual;
    private Pedido pedidoActual;

    private JTextArea pedidoArea;
    private JTextArea menuArea;

    // constructor de la interfaz de cliente
    public ClientMenuGUI(Menu menu, ColaPrioridad colaPedidos, ArrayList<Pedido> historialPedidos, int idInicial) {
        this.menu = menu;
        this.colaPedidos = colaPedidos;
        this.historialPedidos = historialPedidos;
        this.nextPedidoId = idInicial;

        // 1. crear cliente y validar (corrección de doble pregunta)
        clienteActual = new Cliente();
        if (!promptClienteInfo()) {
            // si el cliente cancela la entrada de datos, no iniciamos la ventana y se cierra
            this.dispose(); 
            // Esto debería llamar a la ventana anterior o principal, asumo que está manejado externamente
            return;
        }

        // 2. inicializar pedido usando el cliente recién creado
        pedidoActual = new Pedido(this.nextPedidoId, clienteActual, clienteActual.isEsVIP());
        
        // textos de la gui con mayúsculas correctas
        setTitle("Menú de Cliente - " + clienteActual.getNombre() + (clienteActual.isEsVIP() ? " (VIP)" : ""));
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // panel principal para menú y pedido actual
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // --- lado izquierdo: menú disponible ---
        menuArea = new JTextArea(menu.mostrarMenuString());
        menuArea.setEditable(false);
        // corrección de alineación: fuente monoespaciada
        menuArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane menuScrollPane = new JScrollPane(menuArea);
        menuScrollPane.setBorder(BorderFactory.createTitledBorder("Menú Disponible"));
        mainPanel.add(menuScrollPane);

        // --- lado derecho: su pedido ---
        pedidoArea = new JTextArea("PEDIDO ACTUAL:");
        pedidoArea.setEditable(false);
        JScrollPane pedidoScrollPane = new JScrollPane(pedidoArea);
        pedidoScrollPane.setBorder(BorderFactory.createTitledBorder("Su Pedido"));
        mainPanel.add(pedidoScrollPane);

        // --- panel inferior de botones ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        
        // botones con mayúsculas correctas
        JButton addButton = createStyledButton("Añadir Producto", new Color(60, 179, 113));
        JButton viewQueueButton = createStyledButton("Ver Cola de Pedidos", new Color(70, 130, 180));
        JButton finishButton = createStyledButton("Finalizar Pedido", new Color(255, 140, 0));
        JButton cancelButton = createStyledButton("Cancelar Pedido", new Color(170, 0, 0));

        addButton.addActionListener(e -> addProductToOrder());
        viewQueueButton.addActionListener(e -> viewQueueStatus());
        finishButton.addActionListener(e -> finalizeOrder());
        cancelButton.addActionListener(e -> cancelOrder());

        buttonPanel.add(addButton);
        buttonPanel.add(viewQueueButton);
        buttonPanel.add(finishButton);
        buttonPanel.add(cancelButton);

        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        updatePedidoArea();
        setVisible(true);
    }

    // método que consolida la solicitud de información del cliente
    private boolean promptClienteInfo() {
        String nombre = JOptionPane.showInputDialog(this, "Ingrese su nombre (Cliente):");
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Operación cancelada. Regresando a la selección de usuario.");
            return false;
        }
        clienteActual.setNombre(nombre.trim());

        // selección VIP/Normal
        String[] options = {"VIP", "Normal"};
        int selection = JOptionPane.showOptionDialog(this, "¿Qué tipo de cliente es usted?", 
                                                     "Tipo de Cliente", JOptionPane.YES_NO_OPTION, 
                                                     JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
        
        clienteActual.setEsVIP(selection == 0); // vip si seleccionó la primera opción
        return true;
    }
    
    // lógica para añadir producto al pedido
    private void addProductToOrder() {
        try {
            String menuString = menu.mostrarMenuString();
            String idStr = JOptionPane.showInputDialog(this, "Ingrese el ID del producto que desea añadir:\n\n" + menuString);
            if (idStr == null || idStr.trim().isEmpty()) return;

            int idProducto = Integer.parseInt(idStr.trim());
            // asumo que menu.getProducto(int) existe
            Producto p = menu.getProducto(idProducto); 

            if (p != null) {
                if (p.getStock() > 0) {
                    pedidoActual.agregarProducto(p);
                    p.reducirStock(1); 
                    updatePedidoArea();
                    JOptionPane.showMessageDialog(this, "'" + p.getNombre() + "' añadido al pedido.");
                } else {
                    JOptionPane.showMessageDialog(this, "Producto agotado.", "Stock Agotado", JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "ID de producto no válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un ID numérico válido.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // abre la vista de la cola
    private void viewQueueStatus() {
        new QueueDisplayGUI(colaPedidos, historialPedidos); 
    }

    // finaliza el pedido y lo inserta en la cola
    private void finalizeOrder() {
        if (pedidoActual.getProductos().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El pedido está vacío. Añada productos antes de finalizar.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        colaPedidos.insertar(pedidoActual);
        JOptionPane.showMessageDialog(this, "Pedido #" + pedidoActual.id + " finalizado. Tipo: " + (pedidoActual.isEsVIP() ? "VIP" : "Normal"));
        
        // limpiar y prepararse para el siguiente cliente
        nextPedidoId++;
        this.dispose(); 
        new UserSelectionGUI(colaPedidos, historialPedidos, menu, nextPedidoId).setVisible(true);
    }
    
    // cancela el pedido y devuelve el stock
    private void cancelOrder() {
        // devolver stock al menú
        for (Producto p : pedidoActual.getProductos()) {
            // asumo que menu.getProducto(int) existe
            Producto productoMenu = menu.getProducto(p.getId());
            if (productoMenu != null) {
                // asumo que productoMenu.aumentarStock(int) existe
                productoMenu.aumentarStock(1); 
            }
        }
        
        JOptionPane.showMessageDialog(this, "Pedido cancelado. Regresando a la selección de usuario.");
        this.dispose();
        // asumo que UserSelectionGUI existe y tiene el constructor correcto
        new UserSelectionGUI(colaPedidos, historialPedidos, menu, nextPedidoId).setVisible(true);
    }

    // actualiza el área de texto del pedido
    private void updatePedidoArea() {
        StringBuilder sb = new StringBuilder("PEDIDO ACTUAL:\n\n");
        sb.append("Cliente: ").append(clienteActual.getNombre()).append("\n");
        sb.append("Tipo: ").append(clienteActual.isEsVIP() ? "VIP" : "Normal").append("\n");
        sb.append("-------------------------------\n");

        for (Producto p : pedidoActual.getProductos()) {
            sb.append("- ").append(p.getNombre()).append(" ($").append(String.format("%.2f", p.getPrecio())).append(")\n");
        }
        
        sb.append("-------------------------------\n");
        sb.append("Total: $").append(String.format("%.2f", pedidoActual.getTotal()));
        
        pedidoArea.setText(sb.toString());
    }

    // método para crear botones con estilo
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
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