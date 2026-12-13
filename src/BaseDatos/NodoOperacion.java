/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

/**
 *
 * @author Andrea Calvo
 */
public class NodoOperacion {
    
    // Operacion almacenada y enlace al siguiente nodo.
    private Operacion dato;
    private NodoOperacion siguiente;

    public NodoOperacion(Operacion dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Operacion getDato() {
        return dato;
    }

    public NodoOperacion getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoOperacion siguiente) {
        this.siguiente = siguiente;
    
    
    }
    
}
