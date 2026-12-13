/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

/**
 *
 * @author Andrea Calvo
 */
public class ColaDespacho {
    
     // Primer nodo: contiene el proximo paquete que saldra.
    private Nodo inicio;

    // Ultimo nodo: permite agregar paquetes al final.
    private Nodo fin;

    // La cola comienza vacia.
    public ColaDespacho() {
        inicio = null;
        fin = null;
    }

    // Indica si la cola no tiene paquetes.
    public boolean estaVacia() {
        
        return inicio == null;
        
    }
    
        // Agrega un paquete al final de la cola.
    public void encolar(Paquete paquete) {
        if (paquete == null) {
            System.out.println("No se puede encolar un paquete nulo.");
            return;
        }

        Nodo nuevo = new Nodo(paquete);

        if (estaVacia()) {
            inicio = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
    }
    
    
        // Retira y devuelve el primer paquete de la cola.
    public Paquete desencolar() {
        if (estaVacia()) {
            System.out.println("La cola esta vacia.");
            return null;
        }

        Paquete paquete = inicio.getDato();
        inicio = inicio.getSiguiente();

        // Si salio el ultimo paquete, ambas referencias quedan vacias.
        if (inicio == null) {
            fin = null;
        }

        return paquete;
    }
    
    // Consulta el primer paquete sin retirarlo de la cola.
    public Paquete frente() {
        if (estaVacia()) {
            System.out.println("La cola esta vacia.");
            return null;
        }

        return inicio.getDato();
    }
    
    
    
    
    
    
    
    
    
    
    }






