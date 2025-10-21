package com.mycompany.restaurantesimulacion;

import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 - Clase Menu que gestiona la lista de productos disponibles en el restaurante.
 - Permite agregar, eliminar, buscar y mostrar productos de forma textual o gráfica.
 - También genera un formato visual para el menú utilizando JOptionPane.
 */
public class Menu {

    // Lista de productos que componen el menú del restaurante
    private ArrayList<Producto> productos;

    // Contador para asignar IDs únicos a cada producto agregado
    private int contadorId = 1;

    /**
     - Constructor que inicializa el menú vacío.
     */
    public Menu() {
        this.productos = new ArrayList<>();
    }

    /**
     - Agrega un nuevo producto al menú.
     - Se asigna automáticamente un ID incremental al producto.
     - "p" es el producto que se agregará.
     */
    public void agregarProducto(Producto p) {
        p.setId(contadorId++);
        productos.add(p);
        System.out.println("Producto agregado al menú: " + p.getNombre() + " (ID: " + p.getId() + ")");
    }

    /**
     - Elimina un producto del menú por su nombre.
     - Si el producto existe, se elimina de la lista; si no, muestra un mensaje indicando que no se encontró.
     - "nombre" es el nombre del producto a eliminar.
     */
    public void eliminarProducto(String nombre) {
        for (Producto prod : productos) {
            if (prod.getNombre().equalsIgnoreCase(nombre)) {
                productos.remove(prod);
                System.out.println("Producto eliminado del menú: " + nombre);
                return;
            }
        }
        System.out.println("Producto no encontrado en el menú: " + nombre);
    }

    /**
     - Muestra el menú en una ventana emergente con formato legible.
     - Se usa JTextArea y JScrollPane para mostrar el contenido con fuente monoespaciada.
     */
    public void mostrarMenu() {
        JTextArea textArea = new JTextArea(mostrarMenuString());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(450, 300));

        JOptionPane.showMessageDialog(null, scrollPane, "Menú de Productos", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     - Busca y devuelve un producto por su ID.
     - Retorna el producto si existe; en caso contrario, retorna null.
     - "id" es el número identificador del producto.
     */
    public Producto getProducto(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    /**
     - Busca un producto dentro del menú utilizando su ID.
     - Funcionalmente similar a getProducto().
     */
    public Producto buscarPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    /**
     - Genera una representación en texto del menú, con columnas alineadas.
     - Muestra ID, nombre del producto, precio y stock disponible.
     - Se usa StringBuilder para mejorar el rendimiento de concatenación de cadenas.
     */
    public String mostrarMenuString() {
        StringBuilder sb = new StringBuilder();

        sb.append("ID\tPRODUCTO\t\tPRECIO\t\tSTOCK\n");
        sb.append("---------------------------------------------------\n");

        for (Producto p : productos) {
            sb.append(p.getId()).append(". \t");
            sb.append(p.getNombre());

            // Alinea columnas según la longitud del nombre
            if (p.getNombre().length() < 8) {
                sb.append("\t\t");
            } else {
                sb.append("\t");
            }

            // Muestra precio con formato y stock disponible
            sb.append("$").append(String.format("%,.2f", p.getPrecio()))
              .append("\t\t").append(p.getStock()).append("\n");
        }
        return sb.toString();
    }
}