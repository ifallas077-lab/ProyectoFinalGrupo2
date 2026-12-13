package BaseDatos;

/**
 *
 * @author jeank
 */
public class NodoArbol {

    private Paquete dato;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    public NodoArbol(Paquete dato) {

        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;

    }

    public Paquete getDato() {
        return dato;
    }

    public void setDato(Paquete dato) {
        this.dato = dato;
    }

    public NodoArbol getIzquierdo() {
        return izquierdo;
    }

    public void setIzquierdo(NodoArbol izquierdo) {
        this.izquierdo = izquierdo;
    }

    public NodoArbol getDerecho() {
        return derecho;
    }

    public void setDerecho(NodoArbol derecho) {
        this.derecho = derecho;
    }

}
