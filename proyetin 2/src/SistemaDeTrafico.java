import java.io.*;
import java.util.*;

public class SistemaDeTrafico {

    private Heap<Evento> heap;
    private Simulador simulator;
    private MTree<String> city;


    private Arbol<Interseccion> indice;

    private Interseccion obtenerInterseccion(Evento e) {

        int id = Integer.parseInt(
                e.getIdInterseccion().replace("INT-", "")
        );

        Interseccion temp = new Interseccion(id, 0, 0, 0);

        if (indice instanceof BST) {
            return ((BST<Interseccion>) indice).buscarObjeto(temp);
        } else {
            return ((AVL<Interseccion>) indice).buscarObjeto(temp);
        }
    }

    public void cambiarCriterioHeap(int opcion) {

        Comparator<Evento> nuevo;

        switch (opcion) {

            case 1: // prioridad
                nuevo = (e1, e2) ->
                        Integer.compare(e1.getPrioridad(), e2.getPrioridad());
                break;

            case 2: // ID
                nuevo = (e1, e2) -> {
                    int id1 = Integer.parseInt(e1.getIdInterseccion().replace("INT-", ""));
                    int id2 = Integer.parseInt(e2.getIdInterseccion().replace("INT-", ""));
                    return Integer.compare(id1, id2);
                };
                break;

            case 3: // tiempo
                nuevo = (e1, e2) ->
                        e1.getTiempo().compareTo(e2.getTiempo());
                break;

            case 4: //congestion
                nuevo = (e1, e2) -> {
                    Interseccion i1 = obtenerInterseccion(e1);
                    Interseccion i2 = obtenerInterseccion(e2);

                    if (i1 == null || i2 == null) return 0; // 🔥 protección

                    return Integer.compare(i1.congestion, i2.congestion);
                };
                break;

            case 5: //riesgo
                nuevo = (e1, e2) -> {
                    Interseccion i1 = obtenerInterseccion(e1);
                    Interseccion i2 = obtenerInterseccion(e2);

                    if (i1 == null || i2 == null) return 0; // 🔥 protección

                    return Integer.compare(i1.riesgo, i2.riesgo);
                };
                break;

            default:
                System.out.println("Opción inválida");
                return;
        }

        heap.getComparador(nuevo);
        System.out.println("Criterio actualizado");
    }

    public void mostrarHeap() {

        System.out.println("\nEVENTOS EN EL HEAP");

        Heap<Evento> copia = new Heap<>(heap.getComparator());

        // Copiar elementos
        while (!heap.isEmpty()) {
            Evento e = heap.extract();
            System.out.println(e);
            copia.insert(e);
        }

        // Restaurar heap
        while (!copia.isEmpty()) {
            heap.insert(copia.extract());
        }
    }

    public SistemaDeTrafico(String tipoEstructura){


        heap = new Heap<>(
                (e1, e2) -> Integer.compare(e1.getPrioridad(), e2.getPrioridad())
        );

        simulator = new Simulador(heap);
        city = new MTree<>("Ciudad", 3);

        //SELECCIÓN DINÁMICA
        if (tipoEstructura.equalsIgnoreCase("BST")) {
            indice = new BST<>(Comparadores.porId);
            System.out.println("Usando BST");
        } else {
            indice = new AVL<>(Comparadores.porId);
            System.out.println("Usando AVL");
        }

        inicializarCiudad();
        cargarIntersecciones();;
    }

    public void cargarInterseccionesDesdeArchivo(String ruta) {

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] partes = linea.split(",");

                int id = Integer.parseInt(partes[0]);
                int congestion = Integer.parseInt(partes[1]);
                int tiempo = Integer.parseInt(partes[2]);
                int riesgo = Integer.parseInt(partes[3]);

                Interseccion inter = new Interseccion(id, congestion, tiempo, riesgo);
                indice.insertar(inter);
            }

            System.out.println("Intersecciones cargadas desde archivo");

        } catch (IOException e) {
            System.out.println("Error al leer archivo");
            e.printStackTrace();
        }
    }

    // 🔹 Crear la ciudad
    public void inicializarCiudad() {
        var root = city.getRoot();

        city.addChild(root, "Distrito 1");
        city.addChild(root, "Distrito 2");
    }

    //cargar datos de intersecciones
    public void cargarIntersecciones() {
        for (int i = 0; i < 1000; i++) {
            indice.insertar(new Interseccion(i, 0, 0, 0));
        }

        System.out.println("Intersecciones cargadas");
    }

    public void cargarInterseccionesPersonalizado(int tipo) {

        indice.resetMetricas();

        if (tipo == 1) {
            for (int i = 0; i < 1000; i++) {
                indice.insertar(new Interseccion(i, 0, 0, 0));
            }
            System.out.println("Carga ordenada (peor caso)");
        } else {
            Random rand = new Random();
            for (int i = 0; i < 1000; i++) {
                indice.insertar(new Interseccion(rand.nextInt(10000), 0, 0, 0));
            }
            System.out.println("Carga aleatoria (caso promedio)");
        }
    }

    //Generar eventos
    public void generarEventos(int cantidad) {
        simulator.generarEventos(cantidad);
        System.out.println("Eventos generados: " + cantidad);
    }

    // 🔹 Procesar eventos
    public void procesarEventos(int cantidad) {

        int procesados = 0;

        for (int i = 0; i < cantidad && !heap.isEmpty(); i++) {

            Evento e = heap.extract();


            // Se usa ID del evento
            String idStr = e.getIdInterseccion().replace("INT-", "");
            int id = Integer.parseInt(idStr);

            Interseccion temp = new Interseccion(id, 0, 0, 0);

            procesados++;
        }

        System.out.println("Total procesados: " + procesados);
    }

    // 🔹 Mostrar la ciudad
    public void mostrarCiudad() {
        System.out.println("\nEstructura de la ciudad:");
        city.levelOrderTraversal();
    }

    public void mostrarInfoEstructura() {

        System.out.println("\n--- INFO ESTRUCTURA ---");
        System.out.println("Altura: " + indice.altura());
        System.out.println("Comparaciones: " + indice.getComparaciones());

        //Solo si es AVL
        if (indice instanceof AVL) {
            AVL<Interseccion> avl = (AVL<Interseccion>) indice;
            System.out.println("Rotaciones: " + avl.getRotaciones());
        }
    }

    public void mostrarEstadisticasCiudad() {

        System.out.println("\n--- ESTADÍSTICAS DE LA CIUDAD ---");

        System.out.println("Profundidad máxima: " + city.maxDepth());
        System.out.println("Hojas: " + city.countLeaves());
        System.out.println("Nodos internos: " + city.countInternalNodes());

        System.out.println("Factor de ramificación promedio: "
                + city.averageBranchingFactor());
    }

    // METODO PRINCIPAL DEL SISTEMA
    public void ejecutar(int cantidad) {

        System.out.println("\n=== INICIANDO SISTEMA ===");

        mostrarCiudad();

        System.out.println("\nGenerando eventos...");
        generarEventos(cantidad);

        // 🔥 AGREGAR AQUÍ
        System.out.println("\nEventos generados (antes de procesar):");
        mostrarHeap();

        procesarEventos(cantidad);

        mostrarInfoEstructura();
        mostrarEstadisticasCiudad();

        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}