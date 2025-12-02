import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * - Gestión de tareas (Pila, Cola, Lista, Tarea)
 * - Ordenamiento concurrente (6 algoritmos).
 *
 * Este archivo maneja tanto la parte estructural del proyecto
 * como el experimento de ordenamiento en hilos.
 */
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // Estructuras de tareas 
    private static Pila pila = new Pila();
    private static Cola cola = new Cola();
    private static Lista lista = new Lista();

    /**
     * Bases contiene las 4 colecciones que cada algoritmo debe ordenar cada ronda.
     * Se generan una sola vez antes de iniciar los hilos.
     *
     * 100 elementos random
     * 50,000 random
     * 100,000 random
     * 100,000 rango 1..5
     */
    public static int[][] BASES = new int[4][];

    public static void main(String[] args) {

        System.out.println("=== Avance del Proyecto - Gestión de Tareas ===");

        boolean salir = false;
        while (!salir) {
            menuPrincipal();
            String op = sc.nextLine().trim();

            switch (op) {
                case "1": administrarPila(); break;
                case "2": administrarCola(); break;
                case "3": administrarLista(); break;
                case "4": verTodasTareas(); break;
                case "5": ejecutarOrdenamientoConcurrente(); break; 
                case "0": salir = true; break;
                default: System.out.println("Opción inválida.");
            }
        }

        System.out.println("Saliendo. ¡Éxito con el proyecto!");
        sc.close();
    }

    private static void menuPrincipal() {
        System.out.println("\nMenu principal:");
        System.out.println("1) Pila (tareas urgentes)");
        System.out.println("2) Cola (tareas programadas FIFO)");
        System.out.println("3) Lista (tareas por departamento)");
        System.out.println("4) Ver todas las tareas");
        System.out.println("5) Ordenamiento concurrente (6 algoritmos)");
        System.out.println("0) Salir");
        System.out.print("Elige una opcion: ");
    }

    // =====================================================================
    // ====================== SECCIÓN DE TAREAS ============================
    // =====================================================================

    // ----------- Administración de Pila -----------
    private static void administrarPila() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Pila --");
            System.out.println("1) Agregar tarea (push)");
            System.out.println("2) Ver tope (peek)");
            System.out.println("3) Remover tope (pop)");
            System.out.println("4) Listar tareas en pila");
            System.out.println("0) Volver");
            System.out.print("Opción: ");

            String op = sc.nextLine().trim();
            switch (op) {
                case "1": {
                    Tarea t = leerTarea();
                    if (t != null) pila.push(t);
                } break;

                case "2":
                    // peek NO elimina, solo muestra
                    Tarea top = pila.peek();
                    System.out.println(top == null ? "Pila vacía." : top);
                    break;

                case "3":
                    // pop elimina y devuelve el elemento del tope
                    Tarea pop = pila.pop();
                    System.out.println(pop == null ? "Pila vacía." : "Removida: " + pop);
                    break;

                case "4":
                    listar(pila.toList());
                    break;

                case "0":
                    back = true;
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    // ----------- Administración de Cola -----------
    private static void administrarCola() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Cola --");
            System.out.println("1) Agregar (enqueue)");
            System.out.println("2) Ver frente (front)");
            System.out.println("3) Remover (dequeue)");
            System.out.println("4) Listar tareas");
            System.out.println("0) Volver");
            System.out.print("Opción: ");

            String op = sc.nextLine().trim();

            switch (op) {
                case "1": {
                    Tarea t = leerTarea();
                    if (t != null) cola.enqueue(t);
                } break;

                case "2":
                    // front NO elimina
                    Tarea f = cola.front();
                    System.out.println(f == null ? "Cola vacía." : f);
                    break;

                case "3":
                    // dequeue SÍ elimina el primero
                    Tarea dq = cola.dequeue();
                    System.out.println(dq == null ? "Cola vacía." : "Removida: " + dq);
                    break;

                case "4":
                    listar(cola.toList());
                    break;

                case "0":
                    back = true;
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    // ----------- Administración de Lista -----------
    private static void administrarLista() {
        boolean back = false;

        while (!back) {
            System.out.println("\n-- Lista --");
            System.out.println("1) Agregar tarea");
            System.out.println("2) Eliminar por id");
            System.out.println("3) Buscar por id");
            System.out.println("4) Listar todas");
            System.out.println("0) Volver");
            System.out.print("Opción: ");

            String op = sc.nextLine().trim();

            switch (op) {
                case "1": {
                    Tarea t = leerTarea();
                    if (t != null) lista.insert(t);
                } break;

                case "2":
                    System.out.print("Id a eliminar: ");
                    int idDel = leerInt();
                    boolean ok = lista.delete(idDel);
                    System.out.println(ok ? "Tarea eliminada." : "No encontrada.");
                    break;

                case "3":
                    System.out.print("Id a buscar: ");
                    int idFind = leerInt();
                    Tarea t = lista.find(idFind);
                    System.out.println(t == null ? "No encontrada." : t);
                    break;

                case "4":
                    listar(lista.toList());
                    break;

                case "0":
                    back = true;
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    // ----------- Unificación de todas las tareas -----------
    private static void verTodasTareas() {
        List<Tarea> todas = new ArrayList<>();

        // Se combinan todas las estructuras del proyecto original
        todas.addAll(pila.toList());
        todas.addAll(cola.toList());
        todas.addAll(lista.toList());

        if (todas.isEmpty()) {
            System.out.println("No hay tareas registradas.");
            return;
        }

        // Comparator implementado dentro de Tarea (Comparable)
        Collections.sort(todas);

        System.out.println("\nTodas las tareas (ordenadas por urgencia y departamento):");
        listar(todas);
    }

            // ========================================================
            // ============ ORDENAMIENTO CONCURRENTE ==================
            // ========================================================

    private static void ejecutarOrdenamientoConcurrente() {
        try {
            System.out.println("\n=== Ordenamiento Concurrente: 6 algoritmos ===");
            System.out.print("Ingresa tiempo total de ejecución en segundos: ");

            int segundos = Integer.parseInt(sc.nextLine().trim());
            if (segundos <= 0) {
                System.out.println("Ingresa un número mayor que cero.");
                return;
            }

            // -----------------------------------------------------------
            // Generación unica de las colecciones base
            // Estas mismas se copiarán en cada ronda para cada algoritmo
            // -----------------------------------------------------------
            System.out.println("Generando colecciones base...");

            BASES[0] = DataGenerator.generateRandomArray(100);
            BASES[1] = DataGenerator.generateRandomArray(50_000);
            BASES[2] = DataGenerator.generateRandomArray(100_000);
            BASES[3] = DataGenerator.generateBoundedArray(100_000, 1, 5);

            System.out.println("Colecciones generadas. Iniciando hilos...");

            long endTimeNs = System.nanoTime() + segundos * 1_000_000_000L;

            // -------------------------- TIMER --------------------------
            // Hilo separado que actualiza la cuenta regresiva
            TimerThread timer = new TimerThread(endTimeNs);
            timer.start();

            // ---------------------- CREAR LOS HILOS ---------------------
            List<SortTask> tasks = new ArrayList<>();
            tasks.add(new BubbleSortTask(endTimeNs));
            tasks.add(new SelectionSortTask(endTimeNs));
            tasks.add(new InsertionSortTask(endTimeNs));
            tasks.add(new MergeSortTask(endTimeNs));
            tasks.add(new QuickSortTask(endTimeNs));
            tasks.add(new HeapSortTask(endTimeNs));

            // Iniciar todos los hilos de los 6 algoritmos
            for (SortTask t : tasks) t.start();

            // ---------------------- ESPERAR EL TIEMPO -------------------
            // Mientras falte tiempo, esperar pequeños intervalos
            // para no bloquear ni saturar el CPU.
            long remaining;
            while ((remaining = endTimeNs - System.nanoTime()) > 0) {
                long sleepMs = Math.min(Math.max(remaining / 1_000_000L, 1), 200);
                Thread.sleep(sleepMs);
            }

            // Dar un margen final para que cierren solos
            for (SortTask t : tasks) t.join(2000);

            // Forzar interrupción si alguno sigue vivo
            for (SortTask t : tasks) {
                if (t.isAlive()) t.interrupt();
            }

            // ---------------------- RECOLECTAR RESULTADOS ----------------------
            List<Result> results = new ArrayList<>();
            for (SortTask t : tasks) {
                results.add(new Result(
                    t.nameAlg,
                    t.getTotalCollections(),
                    t.getTotalTimeNs(),
                    t.getRoundsCompleted()
                ));
            }

            // Ordenar resultados por eficiencia usando promedio (menor = mejor)
            results.sort(Comparator.comparingDouble(Result::avgMsOrLarge));

            // ============================ RESUMEN FINAL =============================

            System.out.println("\n=== Resumen Final ===");
            System.out.printf("%-12s %10s %12s %10s\n", "Algoritmo", "#sorted", "Avg(ms)", "Rondas");
            System.out.println("----------------------------------------------------------");

            for (Result r : results) {
                System.out.printf("%-12s %10d %12.4f %10d\n",
                        r.name, r.count, r.avgMs(), r.rounds);
            }

            // --------------------------- RANKING ---------------------------
            System.out.println("\nRanking (mejor -> peor):");
            for (int i = 0; i < results.size(); i++) {
                Result r = results.get(i);
                System.out.printf("%d) %s — avg ms: %.4f\n",
                        i + 1, r.name, r.avgMs());
            }

            // ------------------- QUIÉNES COMPLETARON RONDAS --------------
            System.out.println("\nAlgoritmos que completaron al menos 1 ronda:");
            for (Result r : results) {
                if (r.rounds >= 1)
                    System.out.println(" - " + r.name + " (rondas: " + r.rounds + ")");
            }

            System.out.println("\nExperimento finalizado.\n");

        } catch (NumberFormatException nfe) {
            System.out.println("Entrada no es un número válido.");

        } catch (OutOfMemoryError oom) {
            System.out.println("Falta memoria: reduce tamaños o el tiempo.");

        } catch (InterruptedException ie) {
            System.out.println("Ejecución interrumpida.");
        }
    }

    // =====================================================================
    // ========================== UTILIDADES ===============================
    // =====================================================================

    // Lectura de una tarea completa usando validaciones
    private static Tarea leerTarea() {
        try {
            System.out.print("Título: ");
            String titulo = sc.nextLine().trim();

            System.out.print("Descripción: ");
            String desc = sc.nextLine().trim();

            System.out.print("Urgencia: ");
            int urg = leerInt();

            System.out.print("Departamento: ");
            String dept = sc.nextLine().trim();

            System.out.print("Fecha (yyyy-MM-dd): ");
            LocalDate fecha = leerFecha();

            Tarea t = new Tarea(titulo, desc, urg, dept, fecha);
            System.out.println("Tarea creada: " + t);
            return t;

        } catch (Exception e) {
            System.out.println("Error leyendo tarea.");
            return null;
        }
    }

    private static int leerInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.print("Número inválido. Intenta nuevamente: ");
            }
        }
    }

    private static LocalDate leerFecha() {
        while (true) {
            try {
                return LocalDate.parse(sc.nextLine().trim(), fmt);
            } catch (DateTimeParseException ex) {
                System.out.print("Formato inválido. Usa yyyy-MM-dd: ");
            }
        }
    }

    private static void listar(List<Tarea> list) {
        if (list == null || list.isEmpty()) {
            System.out.println("(vacío)");
            return;
        }
        for (Tarea t : list) System.out.println(t);
    }

    // ------------------ Clase interna para resultados ------------------
    static class Result {
        String name;
        int count;
        long totalNs;
        int rounds;

        Result(String name, int count, long totalNs, int rounds) {
            this.name = name;
            this.count = count;
            this.totalNs = totalNs;
            this.rounds = rounds;
        }

        double avgMs() {
            return count == 0 ?
                   Double.POSITIVE_INFINITY :
                   (totalNs / 1_000_000.0) / count;
        }

        double avgMsOrLarge() { return avgMs(); }
    }
}