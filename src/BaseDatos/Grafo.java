package BaseDatos;

/**
 *
 * @author Isaac Fallas
 */
public class Grafo {

    private final String[] centros;
    private final int[][] matriz;
    private int cantidadCentros;

    public Grafo(int maximo) {
        centros = new String[maximo];
        matriz = new int[maximo][maximo];
        cantidadCentros = 0;
    }

    public boolean agregarCentro(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("El nombre del centro no puede estar vacio.");
            return false;
        }
        if (indiceDe(nombre) != -1) {
            System.out.println("El centro " + nombre + " ya existe.");
            return false;
        }
        if (cantidadCentros == centros.length) {
            System.out.println("No hay espacio para mas centros.");
            return false;
        }
        centros[cantidadCentros] = nombre.trim();
        cantidadCentros++;
        return true;
    }

    public int indiceDe(String nombre) {
        if (nombre == null) {
            return -1;
        }
        for (int i = 0; i < cantidadCentros; i++) {
            if (centros[i].equalsIgnoreCase(nombre.trim())) {
                return i;
            }
        }
        return -1;
    }

    public int getCantidadCentros() {
        return cantidadCentros;
    }

    public String getNombreCentro(int indice) {
        if (indiceValido(indice)) {
            return centros[indice];
        }
        return null;
    }

    private boolean indiceValido(int indice) {
        return indice >= 0 && indice < cantidadCentros;
    }

    public boolean agregarRuta(String origen, String destino, int peso) {
        int i = indiceDe(origen);
        int j = indiceDe(destino);
        if (i == -1 || j == -1) {
            System.out.println("Uno de los centros no existe: " + origen + " / " + destino);
            return false;
        }
        if (i == j) {
            System.out.println("Una ruta no puede ir de un centro a si mismo.");
            return false;
        }
        if (peso <= 0) {
            System.out.println("El peso de la ruta debe ser mayor que cero.");
            return false;
        }
        matriz[i][j] = peso;
        matriz[j][i] = peso;
        return true;
    }

    public int obtenerPeso(int i, int j) {
        if (indiceValido(i) && indiceValido(j)) {
            return matriz[i][j];
        }
        return 0;
    }

    public int obtenerPeso(String origen, String destino) {
        return obtenerPeso(indiceDe(origen), indiceDe(destino));
    }

    public boolean existeRuta(int i, int j) {
        return obtenerPeso(i, j) > 0;
    }

    public void mostrarMatriz() {
        System.out.printf("%-12s", "");
        for (int j = 0; j < cantidadCentros; j++) {
            System.out.printf("%-12s", centros[j]);
        }
        System.out.println();
        for (int i = 0; i < cantidadCentros; i++) {
            System.out.printf("%-12s", centros[i]);
            for (int j = 0; j < cantidadCentros; j++) {
                System.out.printf("%-12d", matriz[i][j]);
            }
            System.out.println();
        }
    }

    public void mostrarRutas() {
        for (int i = 0; i < cantidadCentros; i++) {
            for (int j = i + 1; j < cantidadCentros; j++) {
                if (matriz[i][j] > 0) {
                    System.out.println(centros[i] + " - " + centros[j] + " : " + matriz[i][j] + " km");
                }
            }
        }
    }

    public String bfs(String inicio) {
        int origen = indiceDe(inicio);
        if (origen == -1) {
            return "El centro " + inicio + " no existe.";
        }

        boolean[] visitado = new boolean[cantidadCentros];
        int[] cola = new int[cantidadCentros];
        int frente = 0;
        int fin = 0;
        String recorrido = "";

        cola[fin++] = origen;
        visitado[origen] = true;

        while (frente < fin) {
            int actual = cola[frente++];
            recorrido += centros[actual] + " -> ";
            for (int v = 0; v < cantidadCentros; v++) {
                if (matriz[actual][v] > 0 && !visitado[v]) {
                    visitado[v] = true;
                    cola[fin++] = v;
                }
            }
        }
        return limpiarFlecha(recorrido);
    }

    public String dfs(String inicio) {
        int origen = indiceDe(inicio);
        if (origen == -1) {
            return "El centro " + inicio + " no existe.";
        }

        boolean[] visitado = new boolean[cantidadCentros];

        int[] pila = new int[cantidadCentros * cantidadCentros + 1];
        int tope = 0;
        String recorrido = "";

        pila[tope++] = origen;

        while (tope > 0) {
            int actual = pila[--tope];
            if (visitado[actual]) {
                continue;
            }
            visitado[actual] = true;
            recorrido += centros[actual] + " -> ";
            for (int v = cantidadCentros - 1; v >= 0; v--) {
                if (matriz[actual][v] > 0 && !visitado[v]) {
                    pila[tope++] = v;
                }
            }
        }
        return limpiarFlecha(recorrido);
    }

    // Prim: arbol de expansion minima partiendo de un centro.
    public String prim(String inicio) {
        int origen = indiceDe(inicio);
        if (origen == -1) {
            return "El centro " + inicio + " no existe.";
        }

        boolean[] enArbol = new boolean[cantidadCentros];
        int[] costo = new int[cantidadCentros];   // menor costo conocido para unir cada centro
        int[] padre = new int[cantidadCentros];   // centro del arbol al que se conecta
        for (int i = 0; i < cantidadCentros; i++) {
            costo[i] = Integer.MAX_VALUE;
            padre[i] = -1;
        }
        costo[origen] = 0;

        String aristas = "";
        int total = 0;
        int unidos = 0;

        for (int k = 0; k < cantidadCentros; k++) {
            // Elige el centro fuera del arbol con menor costo de conexion.
            int actual = -1;
            for (int v = 0; v < cantidadCentros; v++) {
                if (!enArbol[v] && costo[v] != Integer.MAX_VALUE
                        && (actual == -1 || costo[v] < costo[actual])) {
                    actual = v;
                }
            }
            if (actual == -1) {
                break; // los centros restantes no son alcanzables
            }

            enArbol[actual] = true;
            unidos++;
            if (padre[actual] != -1) {
                aristas += centros[padre[actual]] + " - " + centros[actual]
                        + " : " + costo[actual] + " km\n";
                total += costo[actual];
            }

            // Actualiza el costo de los vecinos que aun no estan en el arbol.
            for (int v = 0; v < cantidadCentros; v++) {
                if (matriz[actual][v] > 0 && !enArbol[v] && matriz[actual][v] < costo[v]) {
                    costo[v] = matriz[actual][v];
                    padre[v] = actual;
                }
            }
        }

        String resultado = aristas + "Costo total de la red: " + total + " km";
        if (unidos < cantidadCentros) {
            resultado += "\nAviso: el grafo no es conexo, solo se conectaron "
                    + unidos + " de " + cantidadCentros + " centros.";
        }
        return resultado;
    }

    private String limpiarFlecha(String texto) {
        if (texto.endsWith(" -> ")) {
            return texto.substring(0, texto.length() - 4);
        }
        return texto;
    }

    public static void demoGrafo() {
        Grafo grafo = DatosPrueba.crearGrafo();

        System.out.println("=== GRAFO DE CENTROS DE DISTRIBUCION ===");
        System.out.println("Centros registrados: " + grafo.getCantidadCentros());

        System.out.println("\n--- Rutas (peso en km) ---");
        grafo.mostrarRutas();

        System.out.println("\n--- Matriz de adyacencia ---");
        grafo.mostrarMatriz();

        System.out.println("\n--- Lectura de pesos ---");
        System.out.println("Peso San Jose - Heredia: " + grafo.obtenerPeso("San Jose", "Heredia") + " km");
        System.out.println("Peso Heredia - Limon (sin ruta directa): " + grafo.obtenerPeso("Heredia", "Limon"));

        System.out.println("\n--- BFS desde San Jose (usa cola) ---");
        System.out.println(grafo.bfs("San Jose"));

        System.out.println("\n--- DFS desde San Jose (usa pila) ---");
        System.out.println(grafo.dfs("San Jose"));
        
        System.out.println("\n--- Arbol de expansion minima (Prim desde San Jose) ---");
        System.out.println(grafo.prim("San Jose"));

        System.out.println("\n--- Validaciones ---");
        grafo.agregarCentro("Heredia");
        grafo.agregarRuta("San Jose", "Guanacaste", 50);
        grafo.agregarRuta("San Jose", "Cartago", -3);
        System.out.println(grafo.bfs("Guanacaste"));
    }
}
