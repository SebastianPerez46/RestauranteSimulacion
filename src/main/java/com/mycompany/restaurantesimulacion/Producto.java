package com.mycompany.restaurantesimulacion;

/**
 - Clase Producto que representa un producto dentro del menú del restaurante.
 - Contiene información básica como nombre, precio, categoría y cantidad en stock.
 - Permite realizar operaciones sobre el inventario, como actualizar, reducir o aumentar el stock.
 */
public class Producto {

    // Atributos principales del producto
    public int id;
    public String nombre;
    public double precio;
    public String categoria;
    public int stock;

    /**
     - Constructor del producto.
     - Permite inicializar todos los datos del producto al crearlo.
     */
    public Producto(int id, String nombre, double precio, String categoria, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.stock = stock;
    }

    /**
     - Actualiza el stock del producto según la cantidad ingresada.
     - Si la cantidad resulta en un valor negativo, muestra una advertencia en consola.
     - "cantidad" puede ser positiva (aumentar) o negativa (reducir).
     */
    public void actualizarStock(int cantidad) {
        if (stock + cantidad < 0) {
            System.out.println("⚠ No hay suficiente stock para realizar esta operación en el producto: " + nombre);
        } else {
            stock += cantidad;
            System.out.println("📦 Stock actualizado. Nuevo stock de " + nombre + ": " + stock);
        }
    }

    /**
     - Muestra la información completa del producto en consola.
     */
    public void mostrarInfo() {
        System.out.println("🧾 Producto: " + nombre +
                           " | Precio: $" + precio +
                           " | Categoría: " + categoria +
                           " | Stock: " + stock);
    }

    // Getters

    /**
     - Obtiene el ID del producto.
     */
    public int getId() {
        return id;
    }

    /**
     - Obtiene el nombre del producto.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     - Obtiene el precio del producto.
     */
    public double getPrecio() {
        return precio;
    }

    /**
     - Obtiene la categoría del producto.
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     - Obtiene la cantidad disponible en stock del producto.
     */
    public int getStock() {
        return stock;
    }

    // Setters

    /**
     - Asigna un nuevo ID al producto.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     - Asigna un nuevo nombre al producto.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     - Asigna un nuevo precio al producto.
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     - Asigna una nueva categoría al producto.
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     - Asigna una nueva cantidad de stock al producto.
     */
    public void setStock(int stock) {
        this.stock = stock;
    }

    /**
     - Reduce el stock del producto según una cantidad específica.
     - Si no hay suficiente stock, muestra una advertencia.
     */
    public void reducirStock(int cantidad) {
        if (this.stock >= cantidad) {
            this.stock -= cantidad;
        } else {
            System.out.println("⚠ Stock insuficiente para el producto: " + nombre);
        }
    }

    /**
     - Aumenta el stock del producto según una cantidad específica.
     */
    public void aumentarStock(int cantidad) {
        this.stock += cantidad;
    }

    /**
     - Devuelve una representación en texto del producto,
       mostrando su nombre, categoría, precio y cantidad en stock.
     */
    @Override
    public String toString() {
        return nombre + " (" + categoria + ") - $" + precio + " | Stock: " + stock;
    }
}