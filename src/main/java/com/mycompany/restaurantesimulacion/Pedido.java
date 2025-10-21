package com.mycompany.restaurantesimulacion;

import java.util.ArrayList;
import java.util.List;

/**
 - Clase Pedido que representa una orden realizada por un cliente.
 - Contiene información del cliente, productos solicitados, total a pagar y prioridad del pedido.
 - Implementa la interfaz Comparable para poder ordenarse según la prioridad (VIP o normal).
 */
public class Pedido implements Comparable<Pedido> {

    // Identificador único del pedido
    public int id;

    // Cliente que realiza el pedido
    public Cliente cliente;

    // Lista de productos incluidos en el pedido
    public List<Producto> productos;

    // Monto total del pedido
    public double total;

    // Indica si el pedido tiene prioridad (VIP)
    public boolean prioridad;

    /**
     - Método para verificar si el pedido pertenece a un cliente VIP.
     */
    public boolean isEsVIP() {
        return prioridad; 
    }

    /**
     - Constructor del pedido.
     - Asigna el ID, el cliente y la prioridad (VIP o normal).
     - Inicializa la lista de productos y el total en 0.
     */
    public Pedido(int id, Cliente cliente, boolean esVIP) {
        this.id = id;
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.total = 0.0;
        this.prioridad = esVIP;
    }

    /**
     - Agrega un producto al pedido y actualiza el total automáticamente.
     - "p" es el producto a agregar.
     */
    public void agregarProducto(Producto p) {
        productos.add(p);
        total += p.getPrecio();
    }

    /**
     - Calcula o actualiza el total del pedido sumando los precios de todos los productos.
     - Retorna el nuevo total.
     */
    public double calculartotal() {
        total = 0;
        for (Producto p : productos) {
            total += p.getPrecio();
        }
        return total;
    }

    /**
     - Elimina un producto del pedido por su nombre.
     - Si se encuentra, se descuenta su precio del total.
     - Si no existe, muestra un mensaje indicándolo.
     - "nombreProducto" es el nombre del producto a eliminar.
     */
    public void eliminarProducto(String nombreProducto) {
        boolean encontrado = false;
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            if (p.getNombre().equalsIgnoreCase(nombreProducto)) {
                total -= p.getPrecio();
                productos.remove(i);
                encontrado = true;
                System.out.println("Producto '" + nombreProducto + "' eliminado del pedido.");
                break;
            }
        }
        if (!encontrado) {
            System.out.println("El producto '" + nombreProducto + "' no se encontró en el pedido.");
        }
    }

    // -------------------- Getters --------------------
    
    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public double getTotal() {
        return total;
    }

    public boolean getPrioridad() {
        return prioridad;
    }

    // -------------------- Setters --------------------

    public void setId(int id) {
        this.id = id;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void setPrioridad(boolean prioridad) {
        this.prioridad = prioridad;
    }

    /**
     - Permite comparar pedidos según su prioridad.
     - Los pedidos VIP (true) tienen prioridad sobre los normales (false).
     - Si ambos tienen la misma prioridad, se ordenan por su ID.
     */
    @Override
    public int compareTo(Pedido otro) {
        if (this.prioridad && !otro.prioridad) {
            return -1; // Este pedido va primero
        } else if (!this.prioridad && otro.prioridad) {
            return 1;  // El otro pedido va primero
        } else {
            return Integer.compare(this.id, otro.id); // Orden por ID si tienen misma prioridad
        }
    }

    /**
     - Representación en texto del pedido.
     - Incluye ID, tipo (VIP o Normal), cliente y total.
     */
    @Override
    public String toString() {
        String tipo = this.prioridad ? "VIP" : "Normal";
        String nombreCliente = (this.cliente != null) ? this.cliente.getNombre() : "Desconocido"; 
        return "Pedido #" + id + " [" + tipo + "] - Cliente: " + nombreCliente + " - Total: $" + String.format("%.2f", total);
    }
}