import java.util.*;

public class Main {

    public static void benchmarkBSTvsAVLOrdenadoVsAleatorio(int n) {

        System.out.println("\nBENCHMARK ORDENADO vs ALEATORIO");

        Comparator<Interseccion> comp = Comparadores.porId;

        // ORDENADO
        Arbol<Interseccion> bstOrdenado = new BST<>(comp);
        Arbol<Interseccion> avlOrdenado = new AVL<>(comp);

        ArrayList<Interseccion> ordenados = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ordenados.add(new Interseccion(i, 0, 0, 0));
        }

        long t1 = System.nanoTime();
        for (Interseccion d : ordenados) bstOrdenado.insertar(d);
        long t2 = System.nanoTime();

        long t3 = System.nanoTime();
        for (Interseccion d : ordenados) avlOrdenado.insertar(d);
        long t4 = System.nanoTime();

        System.out.println("\nORDENADO");
        System.out.println("BST altura: " + bstOrdenado.altura());
        System.out.println("AVL altura: " + avlOrdenado.altura());
        System.out.println("BST tiempo (ms): " + (t2 - t1) / 1_000_000.0);
        System.out.println("AVL tiempo (ms): " + (t4 - t3) / 1_000_000.0);

        // ALEATORIO
        Arbol<Interseccion> bstRandom = new BST<>(comp);
        Arbol<Interseccion> avlRandom = new AVL<>(comp);

        Random rand = new Random();
        ArrayList<Interseccion> randoms = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            randoms.add(new Interseccion(rand.nextInt(100000), 0, 0, 0));
        }

        long t5 = System.nanoTime();
        for (Interseccion d : randoms) bstRandom.insertar(d);
        long t6 = System.nanoTime();

        long t7 = System.nanoTime();
        for (Interseccion d : randoms) avlRandom.insertar(d);
        long t8 = System.nanoTime();

        System.out.println("\nALEATORIO");
        System.out.println("BST altura: " + bstRandom.altura());
        System.out.println("AVL altura: " + avlRandom.altura());
        System.out.println("BST tiempo (ms): " + (t6 - t5) / 1_000_000.0);
        System.out.println("AVL tiempo (ms): " + (t8 - t7) / 1_000_000.0);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaDeTrafico sistema = null;
        Benchmark benchmark = new Benchmark(); // 🔥 NUEVO

        while (true) {

            System.out.println("\nSISTEMA DE TRÁFICO");
            System.out.println("1. Elegir estructura (BST / AVL)");
            System.out.println("2. Ejecutar simulación");
            System.out.println("3. Benchmark BST vs AVL");
            System.out.println("4. Benchmark Heap");
            System.out.println("5. Cambiar criterio");
            System.out.println("6. Cargar intersecciones desde archivo");
            System.out.println("7. Exportar CSV");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");

            int opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese tipo (BST / AVL): ");
                    String tipo = sc.next();
                    sistema = new SistemaDeTrafico(tipo);
                    break;

                case 2:
                    if (sistema == null) {
                        System.out.println("Primero elija estructura");
                        break;
                    }

                    System.out.print("Cantidad de eventos: ");
                    int cantidad = sc.nextInt();
                    sistema.ejecutar(cantidad);
                    break;

                case 3:
                    System.out.print("Cantidad de datos: ");
                    int n = sc.nextInt();
                    benchmarkBSTvsAVLOrdenadoVsAleatorio(n);
                    break;

                case 4:
                    System.out.println("\nBENCHMARK HEAP");

                    int[] pruebas = {1000, 10000, 50000, 100000};

                    for (int p : pruebas) {
                        benchmark.ejecutarPrueba(p);
                    }
                    break;

                case 5:
                    if (sistema == null) {
                        System.out.println("Elija su estructura");
                        break;
                    }

                    System.out.println("\nCAMBIO DE CRITERIO");
                    System.out.println("1. Prioridad");
                    System.out.println("2. ID");
                    System.out.println("3. Tiempo");
                    System.out.println("4. Congestión");
                    System.out.println("5. Riesgo");

                    int op = sc.nextInt();

                    sistema.cambiarCriterioHeap(op);
                    break;

                case 7:
                    benchmark.exportarCSV();
                    break;

                case 6:
                    if (sistema == null) {
                        System.out.println("Primero elija estructura, recuerde debe ser un archivo .txt, " +
                                "con los datos en este orden (id,congestion,tiempo,riesgo) siempre separado por comas sin espacio");
                        break;
                    }

                    System.out.print("Ingrese ruta del archivo: ");
                    String ruta = sc.next();

                    sistema.cargarInterseccionesDesdeArchivo(ruta);
                    break;



                case 0:
                    System.out.println("Saliendo del sistema...");
                    return;

                default:

                    System.out.println("Opción inválida");
            }
        }
    }
}