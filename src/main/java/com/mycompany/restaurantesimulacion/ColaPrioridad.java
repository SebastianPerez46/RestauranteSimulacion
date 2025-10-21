package com.mycompany.restaurantesimulacion;

import java.util.PriorityQueue; // Importa la clase PriorityQueue de Java para la cola con prioridad
import java.util.ArrayList; // Importa la clase ArrayList para manejar listas dinámicas
import java.util.List; // Importa la interfaz List

// Clase que representa una estructura de tipo Cola con Prioridad
public class ColaPrioridad {

    // Se declara un objeto PriorityQueue para almacenar los pedidos.
    // La prioridad se define internamente en la clase Pedido (asumiendo que implementa Comparable o se usa un Comparator).
    private PriorityQueue<Pedido> cola;

    // Constructor que inicializa la cola de prioridad
    public ColaPrioridad() {
        cola = new PriorityQueue<>(); // Crea una nueva instancia de PriorityQueue vacía
    }

    // Método para insertar un nuevo Pedido en la cola.
    // El método 'offer' de PriorityQueue se encarga de colocar el pedido según su prioridad.
    public void insertar(Pedido pedido) {
        cola.offer(pedido);
    }

    // Método para extraer (eliminar) el elemento de más alta prioridad de la cola.
    // El método 'poll' de PriorityQueue devuelve y remueve el elemento con la prioridad más alta.
    public Pedido extraer() {
        return cola.poll();
    }

    // Método que verifica si la cola de prioridad está vacía
    public boolean estaVacia() {
        return cola.isEmpty(); // Devuelve true si la cola no contiene elementos
    }

    // Método para obtener una copia de los pedidos actualmente en la cola.
    // Esto permite visualizar los pedidos sin alterar el orden de la cola original.
    public List<Pedido> getPedidosEnCola() {
        // Se crea un nuevo ArrayList a partir de la cola de prioridad, manteniendo el orden de prioridad actual
        return new ArrayList<>(cola);
    }
}