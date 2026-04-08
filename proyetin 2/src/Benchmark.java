import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Benchmark {


    // 🔹 Ejecuta una prueba y devuelve resultados
    private double[] ejecutar(int cantidad) {

        Heap<Evento> heap = new Heap<>(
                (e1, e2) -> Integer.compare(e1.getPrioridad(), e2.getPrioridad())
        );

        Simulador simulator = new Simulador(heap);

        long startInsert = System.nanoTime();
        simulator.generarEventos(cantidad);
        long endInsert = System.nanoTime();

        long startProcess = System.nanoTime();
        simulator.procesarEventos(cantidad);
        long endProcess = System.nanoTime();

        double insercionMs = (endInsert - startInsert) / 1_000_000.0;
        double procesamientoMs = (endProcess - startProcess) / 1_000_000.0;

        return new double[]{insercionMs, procesamientoMs};
    }

    private String clasificarCaso(double tiempo, int n) {
        double log = Math.log(n);

        if (tiempo < log) return "MEJOR";
        if (tiempo < n) return "PROMEDIO";
        return "PEOR";
    }

    // 🔹 Mostrar en consola (opcional)
    public void ejecutarPrueba(int cantidad) {

        double[] resultados = ejecutar(cantidad);

        System.out.println("\n--- PRUEBA CON " + cantidad + " EVENTOS ---");
        System.out.println("Inserción (ms): " + resultados[0]);
        System.out.println("Procesamiento (ms): " + resultados[1]);
    }

    // 🔹 Exportar CSV (REQUERIDO)
    public void exportarCSV() {

        int[] pruebas = {1000, 10000, 50000};

        try (FileWriter writer = new FileWriter("resultados.csv")) {

            writer.write("N," +
                    "AlturaBST,AlturaAVL," +
                    "ComparacionesBST,ComparacionesAVL," +
                    "RotacionesAVL," +
                    "InsercionBST(ms),InsercionAVL(ms)," +
                    "BusquedaBST(ms),BusquedaAVL(ms)," +
                    "ProcesamientoHeap(ms)\n");

            for (int n : pruebas) {

                Comparator<Interseccion> comp = Comparadores.porId;

                BST<Interseccion> bst = new BST<>(comp);
                AVL<Interseccion> avl = new AVL<>(comp);

                // RESET IMPORTANTE
                bst.resetMetricas();
                avl.resetMetricas();

                ArrayList<Interseccion> datos = new ArrayList<>();
                Random rand = new Random();

                // Generar datos aleatorios
                for (int i = 0; i < n; i++) {
                    datos.add(new Interseccion(rand.nextInt(100000), 0, 0, 0));
                }

                // INSERCIÓN
                long t1 = System.nanoTime();
                for (Interseccion d : datos) bst.insertar(d);
                long t2 = System.nanoTime();

                long t3 = System.nanoTime();
                for (Interseccion d : datos) avl.insertar(d);
                long t4 = System.nanoTime();

                double insercionBST = (t2 - t1) / 1_000_000.0;
                double insercionAVL = (t4 - t3) / 1_000_000.0;

                // BÚSQUEDA
                long t5 = System.nanoTime();
                for (Interseccion d : datos) bst.buscar(d);
                long t6 = System.nanoTime();

                long t7 = System.nanoTime();
                for (Interseccion d : datos) avl.buscar(d);
                long t8 = System.nanoTime();

                double busquedaBST = (t6 - t5) / 1_000_000.0;
                double busquedaAVL = (t8 - t7) / 1_000_000.0;

                // HEAP
                Heap<Evento> heap = new Heap<>(
                        (e1, e2) -> Integer.compare(e1.getPrioridad(), e2.getPrioridad())
                );

                Simulador sim = new Simulador(heap);

                long t9 = System.nanoTime();
                sim.generarEventos(10000);
                sim.procesarEventos(10000);
                long t10 = System.nanoTime();

                double tiempoHeap = (t10 - t9) / 1_000_000.0;

                // ESTADÍSTICAS
                int alturaBST = bst.altura();
                int alturaAVL = avl.altura();

                int compBST = bst.getComparaciones();
                int compAVL = avl.getComparaciones();

                int rotaciones = avl.getRotaciones();

                // 🔹 CSV
                writer.write(n + "," +
                        alturaBST + "," + alturaAVL + "," +
                        compBST + "," + compAVL + "," +
                        rotaciones + "," +
                        insercionBST + "," + insercionAVL + "," +
                        busquedaBST + "," + busquedaAVL + "," +
                        tiempoHeap + "\n");
            }

            System.out.println("CSV COMPLETO generado ✅");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}