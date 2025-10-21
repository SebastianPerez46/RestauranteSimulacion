package com.mycompany.restaurantesimulacion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class QueueDisplayGUI extends JFrame {

    private final ColaPrioridad colaPedidos;
    private final ArrayList<Pedido> historialPedidos;
    private Timer timer;

    private QueuePanel vipPanel;
    private QueuePanel normalPanel;

    // constructor de la visualización de la cola
    public QueueDisplayGUI(ColaPrioridad colaPedidos, ArrayList<Pedido> historialPedidos) {
        this.colaPedidos = colaPedidos;
        this.historialPedidos = historialPedidos;

        setTitle("Gestión de Pedidos - Cola de Prioridad");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // usamos un jsplitpane para dividir la vista entre vip y normal
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setResizeWeight(0.5); // divide a la mitad por defecto

        // panel para pedidos vip
        vipPanel = new QueuePanel(colaPedidos, true);
        JScrollPane vipScrollPane = new JScrollPane(vipPanel);
        vipScrollPane.setBorder(BorderFactory.createTitledBorder("COLA VIP (Alta Prioridad)"));

        // panel para pedidos normales
        normalPanel = new QueuePanel(colaPedidos, false);
        JScrollPane normalScrollPane = new JScrollPane(normalPanel);
        normalScrollPane.setBorder(BorderFactory.createTitledBorder("COLA NORMAL"));

        splitPane.setLeftComponent(vipScrollPane);
        splitPane.setRightComponent(normalScrollPane);

        add(splitPane, BorderLayout.CENTER);

        // botón para procesar el pedido de mayor prioridad
        JButton processButton = new JButton("Procesar Siguiente Pedido");
        processButton.addActionListener(e -> processNextOrder());
        
        // panel inferior
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(processButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // temporizador para actualizar la vista cada segundo
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // obtenemos la lista y actualizamos ambos paneles
                List<Pedido> todosPedidos = colaPedidos.getPedidosEnCola();
                vipPanel.updateQueue(todosPedidos);
                normalPanel.updateQueue(todosPedidos);
                
                // forzar repintado
                vipPanel.revalidate();
                vipPanel.repaint();
                normalPanel.revalidate();
                normalPanel.repaint();
            }
        });
        timer.start();

        setVisible(true);
    }
    
    // detiene el timer cuando se cierra la ventana
    @Override
    public void dispose() {
        timer.stop();
        super.dispose();
    }

    // extrae y procesa el pedido de mayor prioridad
    private void processNextOrder() {
        Pedido pedido = colaPedidos.extraer();
        if (pedido != null) {
            historialPedidos.add(pedido);
            JOptionPane.showMessageDialog(this, "Pedido #" + pedido.id + " procesado y enviado al historial.", 
                                          "Pedido Procesado", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No hay pedidos pendientes en la cola.", 
                                          "Cola Vacía", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // clase interna para dibujar la cola
    private class QueuePanel extends JPanel {
        // atributos de la clase interna
        private final boolean isVIPFilter;
        private List<Pedido> currentQueue;

        public QueuePanel(ColaPrioridad colaPedidos, boolean isVIPFilter) {
            this.isVIPFilter = isVIPFilter;
            this.currentQueue = new ArrayList<>();
            // aseguramos que el panel tenga suficiente altura
            setPreferredSize(new Dimension(380, 5000));
            setBackground(Color.WHITE);
        }
        
        // método para filtrar y actualizar la lista de pedidos
        public void updateQueue(List<Pedido> allQueue) {
            this.currentQueue = allQueue.stream()
                                        .filter(p -> p.isEsVIP() == isVIPFilter)
                                        .collect(Collectors.toList());
        }

        @Override
        // método de dibujo
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int y = 20;
            int x = 20;
            int height = 80;
            int width = getWidth() - 40;
            int spacing = 10;

            Color bgColor = isVIPFilter ? new Color(255, 230, 230) : new Color(230, 240, 255); // rojo suave vs azul suave
            Color borderColor = isVIPFilter ? new Color(200, 50, 50) : new Color(50, 50, 200);

            g2d.setFont(new Font("SansSerif", Font.BOLD, 14));

            if (currentQueue.isEmpty()) {
                g2d.setColor(Color.GRAY);
                g2d.drawString("La cola está vacía.", x, y);
                return;
            }

            for (int i = 0; i < currentQueue.size(); i++) {
                Pedido p = currentQueue.get(i);
                
                // 1. dibujar fondo y borde
                g2d.setColor(bgColor);
                g2d.fillRoundRect(x, y, width, height, 15, 15);
                g2d.setColor(borderColor);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(x, y, width, height, 15, 15);
                
                // 2. dibujar texto
                g2d.setColor(Color.BLACK);
                
                String tipo = isVIPFilter ? "VIP" : "Normal";
                String textId = String.format("#%d [%s] - Cliente: %s", p.getId(), tipo, p.getCliente().getNombre());
                String textTotal = String.format("Total: $%.2f", p.getTotal());
                String textItems = String.format("Items: %d", p.getProductos().size());

                g2d.drawString(textId, x + 15, y + 25);
                g2d.drawString(textTotal, x + 15, y + 50);
                g2d.drawString(textItems, x + 15, y + 75);
                
                // 3. índice de posición
                g2d.setColor(borderColor.darker());
                g2d.drawString(String.valueOf(i + 1), x + width - 30, y + 50);
                
                y += height + spacing;
            }
        }
    }
}