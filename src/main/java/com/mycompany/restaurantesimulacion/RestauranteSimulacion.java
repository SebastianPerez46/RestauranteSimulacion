package com.mycompany.restaurantesimulacion;

import java.util.ArrayList;
import javax.swing.SwingUtilities; // Necesario para la Interfaz Gráfica de Usuario (GUI)

public class RestauranteSimulacion {


    private static ColaPrioridad colaPedidos = new ColaPrioridad();
    // private static Pila pila = new Pila(); // Se mantiene por si se necesita después, pero no se usa en la GUI de inicio
    private static Menu menu = new Menu();
    private static ArrayList<Pedido> historialPedidos = new ArrayList<>();
    private static int idGeneral = 1; 

    public static void main(String[] args) {
        
        // Carga inicial de productos en el menú
        menu.agregarProducto(new Producto(idGeneral++, "Colombiana", 2500, "Bebida", 32));
        menu.agregarProducto(new Producto(idGeneral++, "Galletas", 1000, "Snack", 44));
        menu.agregarProducto(new Producto(idGeneral++, "Vive100", 3000, "Snack", 23));
        menu.agregarProducto(new Producto(idGeneral++, "Sprite", 2500, "Bebida", 52));
        menu.agregarProducto(new Producto(idGeneral++, "Chocorramo", 2500, "Snack", 62));
        menu.agregarProducto(new Producto(idGeneral++, "Choclitos", 2000, "Snack", 16));
        
 
        int idPedidoInicial = 100; 
        
        SwingUtilities.invokeLater(() -> {

            new UserSelectionGUI(colaPedidos, historialPedidos, menu, idPedidoInicial);
        });
        

    }


    public static int getNextPedidoId() {
        return idGeneral++;
    }
}