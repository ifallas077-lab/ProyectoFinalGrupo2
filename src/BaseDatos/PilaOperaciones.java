/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

/**
 *
 * @author Andrea Calvo
 */
public class PilaOperaciones {
    
    // Apunta a la ultima operacion registrada.
    private NodoOperacion cima;

    // La pila comienza vacia.
    public PilaOperaciones() {
        cima = null;
    }

    // Indica si la pila no contiene operaciones.
    public boolean estaVacia() {
        return cima == null;
    
   
   
      
}
    
        // Agrega una operacion en la cima de la pila.
    public void push(Operacion operacion) {
        if (operacion == null) {
            System.out.println("No se puede apilar una operacion nula.");
            return;
        }

        NodoOperacion nuevo = new NodoOperacion(operacion);
        nuevo.setSiguiente(cima);
        cima = nuevo;
    }
    
        // Retira y devuelve la ultima operacion registrada.
    public Operacion pop() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia.");
            return null;
        }

        Operacion operacion = cima.getDato();
        cima = cima.getSiguiente();

        return operacion;
    }
    
        // Consulta la ultima operacion sin retirarla de la pila.
    public Operacion peek() {
        if (estaVacia()) {
            System.out.println("La pila esta vacia.");
            return null;
        }

        return cima.getDato();
    }

}