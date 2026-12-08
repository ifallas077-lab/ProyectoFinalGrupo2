/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

/**
 *
 * @author Andrea Calvo
 */
public class Operacion {
    
    // Describe el movimiento realizado y su paquete.
    private String tipo;
    private Paquete paquete;

    public Operacion(String tipo, Paquete paquete) {
        this.tipo = tipo;
        this.paquete = paquete;
    }

    public String getTipo() {
        return tipo;
    }

    public Paquete getPaquete() {
        return paquete;
    }

    // Muestra el tipo de operacion y el codigo del paquete.
    @Override
    public String toString() {
        return "Operacion: " + tipo
                + " | Codigo del paquete: " + paquete.getCodigo();
    
    
    
    }
    
}
