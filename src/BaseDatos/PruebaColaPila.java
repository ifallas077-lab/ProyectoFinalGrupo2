/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

/**
 *
 * @author Andrea Calvo
 */
public class PruebaColaPila {
    
    public static void main(String[] args) {

        ColaDespacho cola = new ColaDespacho();
        // Guarda el historial de los despachos.
        PilaOperaciones pila = new PilaOperaciones();

        Paquete paquete1 = new Paquete(1, "Ana Lopez", "San Jose",
                "Heredia", 2.5, "Alta", "Pendiente");

        Paquete paquete2 = new Paquete(2, "Luis Mora", "Cartago",
                "Alajuela", 4.0, "Media", "Pendiente");

        Paquete paquete3 = new Paquete(3, "Maria Rojas", "Heredia",
                "Cartago", 1.2, "Baja", "Pendiente");

        // Los paquetes ingresan en el orden 1, 2 y 3.
        cola.encolar(paquete1);
        cola.encolar(paquete2);
        cola.encolar(paquete3);

        // Consultar el frente no retira el paquete.
        System.out.println("=== FRENTE DE LA COLA ===");
        System.out.println(cola.frente());

        // Deben salir en el mismo orden: 1, 2 y 3.
        System.out.println("\n=== DESPACHO FIFO ===");
        while (!cola.estaVacia()) {
            Paquete despachado = cola.desencolar();
            despachado.setEstado("Despachado");
            // Registra cada despacho en la pila.
            Operacion operacion = new Operacion("Despacho", despachado);
            pila.push(operacion);
            System.out.println(despachado);
        }

        System.out.println("\nCola vacia: " + cola.estaVacia());
        
        // Comprueba las operaciones cuando la cola ya esta vacia.
        System.out.println("\n=== PRUEBA DE COLA VACIA ===");
        System.out.println("Frente: " + cola.frente());
        System.out.println("Desencolar: " + cola.desencolar());
    
        
        
        // Consulta la ultima operacion sin retirarla.
        System.out.println("\n=== CIMA DE LA PILA ===");
        System.out.println(pila.peek());

        // Deben salir los despachos en orden inverso: 3, 2 y 1.
        System.out.println("\n=== HISTORIAL LIFO ===");
        while (!pila.estaVacia()) {
            System.out.println(pila.pop());
        }

        System.out.println("\nPila vacia: " + pila.estaVacia());

        // Comprueba las operaciones con la pila vacia.
        System.out.println("\n=== PRUEBA DE PILA VACIA ===");
        System.out.println("Peek: " + pila.peek());
        System.out.println("Pop: " + pila.pop());
}
    
    
    
    
    
}
