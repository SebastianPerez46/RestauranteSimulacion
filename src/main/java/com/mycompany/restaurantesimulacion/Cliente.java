package com.mycompany.restaurantesimulacion;

import java.util.ArrayList;

/**
 - Clase Cliente que representa a un cliente del restaurante.
 - Hereda de Persona, por lo que tiene nombre, número de identificación y correo.
 - El cliente puede realizar pedidos, ver su historial y convertirse en VIP.
 */
public class Cliente extends Persona {

    // Indica si el cliente tiene prioridad en los pedidos (VIP)
    public boolean esVIP;

    // Lista que almacena todos los pedidos realizados por el cliente
    public ArrayList<Pedido> historialPedidos;

    // Método de pago preferido del cliente (ejemplo: efectivo, tarjeta)
    public String metodoPago;

    /**
     - Constructor por defecto del cliente.
     - Inicializa un cliente sin datos, no VIP y con historial vacío.
     */
    public Cliente() {
        super("", 0, "");
        this.esVIP = false;
        this.historialPedidos = new ArrayList<>();
        this.metodoPago = "";
    }

    /**
     - Permite al cliente realizar un pedido.
     - Agrega el pedido al historial y muestra un mensaje en consola.
     - "p" es el pedido que el cliente está realizando.
     */
    public void realizarPedido(Pedido p) {
        historialPedidos.add(p);
        System.out.println("Pedido realizado por " + getNombre() + ". Total: $" + p.getTotal());
    }

    /**
     - Muestra en consola el historial de pedidos del cliente.
     - Si no tiene pedidos registrados, se indica con un mensaje.
     */
    public void verHistorial() {
        System.out.println("\nHistorial de pedidos de " + getNombre() + ":");
        if (historialPedidos.isEmpty()) {
            System.out.println("No tienes pedidos registrados.");
            return;
        }
        for (Pedido p : historialPedidos) {
            System.out.println("Pedido " + p.getId() + " - Total: $" + p.getTotal());
        }
    }

    /**
     - Convierte al cliente en VIP.
     - Esto puede otorgarle prioridad en la cola de pedidos.
     */
    public void convertirseEnVIP() {
        this.esVIP = true;
        System.out.println(getNombre() + " ahora es cliente VIP.");
    }

    // --------- Setters ---------

    public void setHistorialPedidos(ArrayList<Pedido> historialPedidos) {
        this.historialPedidos = historialPedidos;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public void setEsVIP(boolean esVIP) {
        this.esVIP = esVIP;
    }

    // --------- Getters ---------

    public ArrayList<Pedido> getHistorialPedidos() {
        return historialPedidos;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public boolean isEsVIP() {
        return esVIP;
    }

    /**
     - Representa al cliente como texto, mostrando si es VIP.
     */
    @Override
    public String toString() {
        return nombre + (esVIP ? " (VIP)" : "");
    }
}