package com.mycompany.restaurantesimulacion;

import java.util.ArrayList;

/**
 - Clase Admin que representa al administrador del sistema.
 - Se hereda de Persona, por lo que tiene nombre, numero de identificación y correo.
 - El admin puede gestionar el menú, modificar pedidos y generar reportes.
 */
public class Admin extends Persona {
    
    // Atributo que indica si el usuario es administrador (por defecto, true)
    public boolean esAdmin = true;

    /**
     - Constructor de Admin.
     */
    public Admin(String nombre, int numero_Identificacion, String correo) {
        super(nombre, numero_Identificacion, correo);
    }
    /** 
     - Método para obtener si el usuario es administrador.
     */
    public boolean getEsAdmin() {
        return esAdmin;
    }

    /**
     -Registra una acción realizada por el administrador.
     -Ideal para mostrar en consola o guardar en un log.
     -Descripción de la acción (ejemplo: "Agregó un producto")
     */
    public void registrarAccion(String accion) {
        System.out.println("[ADMIN] " + getNombre() + ": " + accion);
    }

    /**
     - Agrega un nuevo producto al menú.
     - "menu" es Objeto del menú en el cual se agrega el producto
     - "p" es el producto que se va a agregar
     */
    public void agregarProducto(Menu menu, Producto p) {
        menu.agregarProducto(p);  
        registrarAccion("Agregó un producto al menú");
    }

    /**
     - Elimina un producto del menú por su nombre.
     - "menu" es el Menú de productos actual
     - "nombre" es el Nombre del producto a eliminar
     */
    public void eliminarProducto(Menu menu, String nombre) {
        menu.eliminarProducto(nombre);  
        registrarAccion("Eliminó un producto del menú");
    }

    /**
     - Modifica el total de un pedido (por ejemplo, aplicando descuentos o correcciones).
     - "pedido" es el Pedido que se va a modificar
     - "nuevoTotal" es el Nuevo valor total del pedido
     */
    public void modificarPedido(Pedido pedido, double nuevoTotal) {
        pedido.setTotal(nuevoTotal);
        System.out.println("Pedido modificado. Nuevo total: $" + nuevoTotal);
        registrarAccion("Modificó un pedido existente");
    }

    /**
     - Genera un reporte de ventas a partir de una lista de pedidos.
     - Muestra cada pedido con su total y calcula el total general.
     - "pedidos" es la lista de pedidos realizados
     */
    public void generarReporte(ArrayList<Pedido> pedidos) {
        System.out.println("Reporte de ventas:");
        double total = 0;

        for (Pedido ped : pedidos) {
            System.out.println("Pedido " + ped.getId() + " - Total: $" + ped.getTotal());
            total += ped.getTotal();
        }

        System.out.println("Total vendido: $" + total);
        registrarAccion("Generó un reporte de ventas");
    }
}