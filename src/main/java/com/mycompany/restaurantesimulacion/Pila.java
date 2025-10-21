package com.mycompany.restaurantesimulacion;

import javax.swing.JOptionPane; // Importa la clase JOptionPane para mostrar diálogos

// Clase que representa una estructura de tipo Pila (LIFO: último en entrar, primero en salir)
public class Pila {

    // Referencia al nodo superior o el último valor que se ingresó a la Pila
    private Nodo UltimoValorIngresado;
    // Variable para llevar el conteo de la cantidad de elementos en la Pila
    int tamano = 0;
    // Variable auxiliar para almacenar el contenido de la pila como texto
    String Lista = "";

    // Constructor que inicializa la Pila vacía
    public Pila() {
        UltimoValorIngresado = null; // La referencia al último nodo es nula
        tamano = 0; // El tamaño es cero
    }

    // Método que verifica si la Pila está vacía
    public boolean PilaVacia(){
        // Devuelve true si el puntero al último valor es null
        return UltimoValorIngresado == null;
    }

    // Método para ingresar o 'apilar' (push) un nuevo elemento en la parte superior de la Pila
    public void IngresarNodo(int nodo){
        Nodo nuevo_nodo = new Nodo(nodo); // Crea un nuevo nodo con la información dada
        // El puntero 'siguiente' del nuevo nodo apunta al nodo que era el último antes de la inserción
        nuevo_nodo.siguiente = UltimoValorIngresado;
        // El nuevo nodo se convierte en el 'UltimoValorIngresado' (tope de la Pila)
        UltimoValorIngresado = nuevo_nodo;
        tamano++; // Incrementa el tamaño de la Pila
    }

    // Método para extraer o 'desapilar' (pop) el elemento de la parte superior de la Pila
    public int EliminarNodo() {
        // Guarda la información del nodo que está en el tope de la Pila
        int auxiliar = UltimoValorIngresado.informacion;
        // Mueve el puntero del tope al siguiente nodo (efectivamente eliminando el nodo anterior)
        UltimoValorIngresado = UltimoValorIngresado.siguiente;
        tamano--; // Decrementa el tamaño de la Pila
        return auxiliar; // Devuelve el valor del nodo eliminado
    }

    // Método que devuelve la información del nodo que está en el tope de la Pila sin eliminarlo (peek)
    public int MostrarUltimoValor() {
        return UltimoValorIngresado.informacion; // Retorna el valor del tope
    }

    // Método que devuelve el número de elementos en la Pila
    public int MostrarTamano() {
        return tamano; // Retorna el tamaño actual de la Pila
    }

    // Método para vaciar completamente la Pila
    public void VaciarPila() {
        while(!PilaVacia()) { // Mientras la Pila no esté vacía
            EliminarNodo(); // Elimina repetidamente el nodo superior
        }
    }

    // Método que recorre la Pila y muestra su contenido en un cuadro de diálogo
    public void MostrarContenido() {
        Nodo recorrido = UltimoValorIngresado; // Comienza el recorrido desde el tope
        
        while (recorrido != null) { // Mientras haya nodos por recorrer
            Lista += recorrido.informacion + "\n"; // Concatena la información del nodo y un salto de línea
            recorrido = recorrido.siguiente; // Avanza al siguiente nodo
        }
        // Muestra el contenido acumulado en un cuadro de diálogo de Swing
        JOptionPane.showInternalMessageDialog(null, Lista);
        Lista = ""; // Limpia la cadena 'Lista' para futuras visualizaciones
    }

}