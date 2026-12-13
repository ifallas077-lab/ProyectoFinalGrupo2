/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BaseDatos;

/**
 *
 * @author KEYLO
 */
public class OrdenamientoBusquedas {

   
    public int bubbleSortPorCodigo(Paquete[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        int pasos = 0;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean huboCambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                pasos++;
                if (arr[j].getCodigo() > arr[j + 1].getCodigo()) {
                    Paquete temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    huboCambio = true;
                    pasos++;
                }
            }
            if (!huboCambio) {
                break;
            }
        }
        return pasos;
    }

   
    public int mergeSortPorCodigo(Paquete[] arr) {
        if (arr == null || arr.length <= 1) {
            return 0;
        }
        Paquete[] aux = new Paquete[arr.length];
        return mergeSortRecursivo(arr, aux, 0, arr.length - 1);
    }

    private int mergeSortRecursivo(Paquete[] arr, Paquete[] aux, int izq, int der) {
        if (izq >= der) {
            return 0;
        }
        int mid = izq + (der - izq) / 2;
        int pasos = 0;
        pasos += mergeSortRecursivo(arr, aux, izq, mid);
        pasos += mergeSortRecursivo(arr, aux, mid + 1, der);
        pasos += merge(arr, aux, izq, mid, der);
        return pasos;
    }

    private int merge(Paquete[] arr, Paquete[] aux, int izq, int mid, int der) {
        for (int k = izq; k <= der; k++) {
            aux[k] = arr[k];
        }
        int i = izq;
        int j = mid + 1;
        int k = izq;
        int pasos = 0;

        while (i <= mid && j <= der) {
            pasos++;
            if (aux[i].getCodigo() <= aux[j].getCodigo()) {
                arr[k++] = aux[i++];
            } else {
                arr[k++] = aux[j++];
            }
            pasos++;
        }
        while (i <= mid) {
            arr[k++] = aux[i++];
            pasos++;
        }
        while (j <= der) {
            arr[k++] = aux[j++];
            pasos++;
        }
        return pasos;
    }

   
    public int[] busquedaSecuencial(Paquete[] arr, int codigoBuscado) {
        int pasos = 0;
        for (int i = 0; i < arr.length; i++) {
            pasos++;
            if (arr[i].getCodigo() == codigoBuscado) {
                return new int[]{i, pasos};
            }
        }
        return new int[]{-1, pasos};
    }

   
    public int[] busquedaBinaria(Paquete[] arr, int codigoBuscado) {
        int izq = 0;
        int der = arr.length - 1;
        int pasos = 0;

        while (izq <= der) {
            int mid = izq + (der - izq) / 2;
            pasos++;
            if (arr[mid].getCodigo() == codigoBuscado) {
                return new int[]{mid, pasos};
            } else if (arr[mid].getCodigo() < codigoBuscado) {
                izq = mid + 1;
            } else {
                der = mid - 1;
            }
        }
        return new int[]{-1, pasos};
    }

    
    public void demoOrdenamiento() {
        Paquete[] base = DatosPrueba.crearPaquetes();

        Paquete[] copiaBubble = base.clone();
        System.out.println("=== ORDENAMIENTO BÁSICO (BUBBLE SORT POR CÓDIGO) ===");
        System.out.println("Antes:");
        imprimirArreglo(copiaBubble);
        int pasosBubble = bubbleSortPorCodigo(copiaBubble);
        System.out.println("Después:");
        imprimirArreglo(copiaBubble);
        System.out.println("Pasos/operaciones Bubble Sort: " + pasosBubble + "\n");

        Paquete[] copiaMerge = base.clone();
        System.out.println("=== ORDENAMIENTO EFICIENTE (MERGE SORT POR CÓDIGO) ===");
        System.out.println("Antes:");
        imprimirArreglo(copiaMerge);
        int pasosMerge = mergeSortPorCodigo(copiaMerge);
        System.out.println("Después:");
        imprimirArreglo(copiaMerge);
        System.out.println("Pasos/operaciones Merge Sort: " + pasosMerge + "\n");

        System.out.println("Comparación ordenamiento -> Bubble: " + pasosBubble + " pasos | Merge: " + pasosMerge + " pasos");
    }

    
    public void demoBusquedas() {
        Paquete[] datos = DatosPrueba.crearPaquetes();
        int codigoBuscado = datos.length > 0 ? datos[datos.length - 1].getCodigo() : 1;

        System.out.println("=== BÚSQUEDA SECUENCIAL (DATOS DE PRUEBA) ===");
        imprimirArreglo(datos);
        int[] resSec = busquedaSecuencial(datos, codigoBuscado);
        System.out.println("Buscando código=" + codigoBuscado + " -> Índice: " + resSec[0] + ", Pasos: " + resSec[1] + "\n");

        Paquete[] ordenados = datos.clone();
        mergeSortPorCodigo(ordenados);
        System.out.println("=== BÚSQUEDA BINARIA (DATOS ORDENADOS POR CÓDIGO) ===");
        imprimirArreglo(ordenados);
        int[] resBin = busquedaBinaria(ordenados, codigoBuscado);
        System.out.println("Buscando código=" + codigoBuscado + " -> Índice: " + resBin[0] + ", Pasos: " + resBin[1] + "\n");

        System.out.println("Comparación búsquedas -> Secuencial: " + resSec[1] + " pasos | Binaria: " + resBin[1] + " pasos");
    }

    private void imprimirArreglo(Paquete[] arr) {
        for (Paquete item : arr) {
            System.out.println("  " + item);
        }
    }

    
    public static void main(String[] args) {
        OrdenamientoBusquedas ob = new OrdenamientoBusquedas();
        ob.demoOrdenamiento();
        System.out.println();
        ob.demoBusquedas();
    }
}