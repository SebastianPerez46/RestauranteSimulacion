package com.mycompany.restaurantesimulacion;

import javax.swing.JOptionPane;

// Clase que representa una estructura de tipo Cola (FIFO: primero en entrar, primero en salir)
public class Cola {
    private Nodo inicioCola, finalCola;  
    String Cola = ""; // Variable para almacenar los datos de la cola como texto
    
    // Constructor que inicializa la cola vacía
    public Cola(){
        inicioCola = null;
        finalCola = null;
    }
    
    // Método que verifica si la cola está vacía
    public boolean ColaVacia(){
        if(inicioCola == null){
            return true;
        } else {
            return false;
        }
    }
    
    // Método para insertar un nuevo elemento al final de la cola
    public void Insertar(int informacion){
        Nodo nuevo_nodo = new Nodo(informacion); // Se crea un nuevo nodo con la información dada
        nuevo_nodo.informacion = informacion;
        nuevo_nodo.siguiente = null;
        
        // Si la cola está vacía, el nuevo nodo será el primero y el último
        if (ColaVacia()) {
            inicioCola = nuevo_nodo;
            finalCola = nuevo_nodo;
        } else {
            // Si no está vacía, se agrega el nuevo nodo al final de la cola
            finalCola.siguiente = nuevo_nodo;
            finalCola = nuevo_nodo;
        }
    }
    
    // Método para extraer (eliminar) el primer elemento de la cola
    public int Extraer(){
        if (!ColaVacia()){
            int informacion = inicioCola.informacion; // Se guarda el valor del nodo que se va a eliminar
            
            // Si solo hay un elemento, se vacía completamente la cola
            if (inicioCola == finalCola) {
                inicioCola = null;
                finalCola = null;
            } else {
                // Si hay más elementos, se avanza al siguiente nodo
                inicioCola = inicioCola.siguiente;
            }
            
            return informacion; // Se devuelve el valor extraído
        } else {
            // Si la cola está vacía, se retorna un valor grande para indicar error
            return Integer.MAX_VALUE;
        }
    }
    
    // Método que muestra el contenido de la cola en orden inverso
    public void MostrarContenido(){
        Nodo recorrido = inicioCola;
        String ColaInvertida = "";
        
        // Se recorre la cola concatenando los valores de cada nodo
        while(recorrido != null){
            Cola += recorrido.informacion + " ";
            recorrido = recorrido.siguiente;
        }
        
        // Se separan los valores en un arreglo
        String cadena [] = Cola.split(" ");
        
        // Este ciclo invierte el orden de los elementos, 
        // aunque la condición "i >= 10" es incorrecta y debería ser "i >= 0"
        for (int i = cadena.length - 1; i >= 10; i--) {
            ColaInvertida += " " + cadena[i];
        }
        
        // Se muestra la cola invertida en un cuadro de diálogo
        JOptionPane.showMessageDialog(null, ColaInvertida);
        Cola = ""; // Se limpia la cadena para reutilizarla
    }
    
    // Método que devuelve el contenido de la cola como un texto en orden inverso
    public String obtenerContenido() {
        Nodo recorrido = inicioCola;
        String ColaInvertida = "";
        String Cola = "";
        
        // Se recorre la cola y se concatenan los valores en una cadena
        while (recorrido != null) {
            Cola += recorrido.informacion + " ";
            recorrido = recorrido.siguiente;
        }
        
        // Se separa la cadena en un arreglo y se invierte su orden
        String cadena[] = Cola.split(" ");
        for (int i = cadena.length - 1; i >= 0; i--) {
            ColaInvertida += " " + cadena[i];
        }
        
        // Se devuelve la cadena invertida sin espacios adicionales
        return ColaInvertida.trim();
    } 
}