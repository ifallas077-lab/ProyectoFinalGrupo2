package BaseDatos;

/**
 *
 * @author jeank
 */
public class ArbolPaquetes {

    private NodoArbol raiz;

    public boolean estaVacio() {
        return raiz == null;
    }

    public boolean insertar(Paquete dato) {
        if (dato == null || buscar(dato.getCodigo()) != null) {
            return false;
        }

        raiz = insertarRecu(raiz, dato);
        return true;

    }

    private NodoArbol insertarRecu(NodoArbol actual, Paquete dato) {
        if (actual == null) {
            return new NodoArbol(dato);

        }

        if (dato.getCodigo() < actual.getDato().getCodigo()) {
            actual.setIzquierdo(insertarRecu(actual.getIzquierdo(), dato));
        } else {
            actual.setDerecho(insertarRecu(actual.getDerecho(), dato));

        }

        return actual;
    }

    public Paquete buscar(int codigo) {
        return buscarRecu(raiz, codigo);

    }

    private Paquete buscarRecu(NodoArbol actual, int codigo) {
        if (actual == null) {
            return null;

        }

        int codigoActual = actual.getDato().getCodigo();
        if (codigo == codigoActual) {
            return actual.getDato();

        }
        if (codigo < codigoActual) {
            return buscarRecu(actual.getIzquierdo(), codigo);

        }
        return buscarRecu(actual.getDerecho(), codigo);

    }

    public void mostrarPostOrden() {
        postorden(raiz);

    }

    private void postorden(NodoArbol actual) {
        if (actual == null) {
            return;

        }
        postorden(actual.getIzquierdo());
        postorden(actual.getDerecho());
        System.out.println(actual.getDato());

    }

    public void mostrarInorden() {
        inorden(raiz);
    }

    private void inorden(NodoArbol actual) {
        if (actual == null) {
            return;
        }
        inorden(actual.getIzquierdo());
        System.out.println(actual.getDato());
        inorden(actual.getDerecho());
    }

    public void mostrarPreorden() {
        preorden(raiz);
    }

    private void preorden(NodoArbol actual) {
        if (actual == null) {
            return;

        }
        System.out.println(actual.getDato());
        preorden(actual.getIzquierdo());
        preorden(actual.getDerecho());
    }

    public int contarNodos() {
        return contarRecu(raiz);

    }

    private int contarRecu(NodoArbol actual) {
        if (actual == null) {
            return 0;

        }

        return 1 + contarRecu(actual.getIzquierdo()) + contarRecu(actual.getDerecho());

    }

    public int altura() {
        return alturaRecu(raiz);

    }

    private int alturaRecu(NodoArbol actual) {
        if (actual == null) {
            return 0;

        }

        return 1 + Math.max(alturaRecu(actual.getIzquierdo()),
                alturaRecu(actual.getDerecho()));
    }

    public int contarPorPrioridad(String prioridad) {
        return contarPrioridadRecu(raiz, prioridad);
    }

    private int contarPrioridadRecu(NodoArbol actual, String prioridad) {
        if (actual == null) {
            return 0;

        }

        int suma = actual.getDato().getPrioridad().equalsIgnoreCase(prioridad) ? 1 : 0;
        return suma + contarPrioridadRecu(actual.getIzquierdo(), prioridad) + contarPrioridadRecu(actual.getDerecho(), prioridad);

    }

    public double pesoTotal() {
        return pesoRecu(raiz);
    }

    private double pesoRecu(NodoArbol actual) {
        if (actual == null) {
            return 0;

        }

        return actual.getDato().getPeso()
                + pesoRecu(actual.getIzquierdo())
                + pesoRecu(actual.getDerecho());
    }

    public boolean eliminar(int codigo) {
        if (buscar(codigo) == null) {
            return false;

        }
        raiz = eliminarRecu(raiz, codigo);
        return true;
    }

    private NodoArbol eliminarRecu(NodoArbol actual, int codigo) {
        if (actual == null) {
            return null;

        }

        int codigoActual = actual.getDato().getCodigo();
        if (codigo < codigoActual) {
            actual.setIzquierdo(eliminarRecu(actual.getIzquierdo(), codigo));
        } else if (codigo > codigoActual) {
            actual.setDerecho(eliminarRecu(actual.getDerecho(), codigo));
        } else {

            if (actual.getIzquierdo() == null) {
                return actual.getDerecho();

            }
            if (actual.getDerecho() == null) {
                return actual.getIzquierdo();

            }

            NodoArbol sucesor = minimo(actual.getDerecho());
            actual.setDato(sucesor.getDato());
            actual.setDerecho(eliminarRecu(actual.getDerecho(), sucesor.getDato().getCodigo()));

        }
        return actual;

    }

    private NodoArbol minimo(NodoArbol actual) {
        if (actual.getIzquierdo() == null) {
            return actual;

        }
        return minimo(actual.getIzquierdo());
    }

}
