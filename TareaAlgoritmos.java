import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class TareaAlgoritmos {

    private static int[][] matriz = new int[1000][1000];
    private static int[] arregloLineal; // Para facilitar ordenamiento y búsqueda
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        generarMatriz();
        int opcion;

        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Búsquedas (Secuencial, Binaria, Interpolación)");
            System.out.println("2. Ordenamientos (Bubble, Insertion, Merge, Shell, Counting, Radix)");
            System.out.println("3. Actividad 2: Problema Optimizado (Suma de Pares)");
            System.out.println("4. Características del Ordenador");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: menuBusquedas(); break;
                case 2: menuOrdenamientos(); break;
                case 3: actividad2Optimizado(); break;
                case 4: mostrarSpecs(); break;
            }
        } while (opcion != 0);
    }

    // --- GENERACIÓN DE DATOS ---
    private static void generarMatriz() {
        Random rd = new Random();
        arregloLineal = new int[1000000];
        int k = 0;
        for (int i = 0; i < 1000; i++) {
            for (int j = 0; j < 1000; j++) {
                matriz[i][j] = rd.nextInt(20001) - 10000; // Rango -10,000 a 10,000
                arregloLineal[k++] = matriz[i][j];
            }
        }
        System.out.println("Matriz 1000x1000 generada exitosamente.");
    }

    // --- ACTIVIDAD 1.A: BÚSQUEDAS ---
    private static void menuBusquedas() {
        System.out.print("Ingrese el número x a buscar (se buscará x y -x): ");
        int x = sc.nextInt();
        
        // Para binaria e interpolación necesitamos el arreglo ordenado
        int[] ordenado = arregloLineal.clone();
        Arrays.sort(ordenado);

        long inicio, fin;

        // 1. Secuencial
        inicio = System.nanoTime();
        busquedaSecuencial(arregloLineal, x);
        busquedaSecuencial(arregloLineal, -x);
        fin = System.nanoTime();
        System.out.println("Secuencial O(n): " + (fin - inicio) / 1e6 + " ms");

        // 2. Binaria
        inicio = System.nanoTime();
        Arrays.binarySearch(ordenado, x);
        Arrays.binarySearch(ordenado, -x);
        fin = System.nanoTime();
        System.out.println("Binaria O(log n): " + (fin - inicio) / 1e6 + " ms");

        // 3. Interpolación
        inicio = System.nanoTime();
        busquedaInterpolacion(ordenado, x);
        busquedaInterpolacion(ordenado, -x);
        fin = System.nanoTime();
        System.out.println("Interpolación O(log(log n)): " + (fin - inicio) / 1e6 + " ms");
        
        System.out.println("\nNota: La Interpolación es más rápida si los datos están uniformemente distribuidos.");
    }

    private static int busquedaSecuencial(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) if (arr[i] == target) return i;
        return -1;
    }

    private static int busquedaInterpolacion(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        while (low <= high && x >= arr[low] && x <= arr[high]) {
            if (low == high) return (arr[low] == x) ? low : -1;
            int pos = low + (((high - low) / (arr[high] - arr[low])) * (x - arr[low]));
            if (arr[pos] == x) return pos;
            if (arr[pos] < x) low = pos + 1;
            else high = pos - 1;
        }
        return -1;
    }

    // --- ACTIVIDAD 1.B: ORDENAMIENTOS ---
    private static void menuOrdenamientos() {
        System.out.println("Ejecutando ordenamientos...");
        
        // Muestra reducida para algoritmos O(n^2)
        int[] muestraPequeña = Arrays.copyOf(arregloLineal, 20000); 
        int[] muestraGrande = arregloLineal.clone();

        medirOrdenamiento("Bubble Sort (Muestra 20k) O(n^2)", () -> bubbleSort(muestraPequeña.clone()));
        medirOrdenamiento("Insertion Sort (Muestra 20k) O(n^2)", () -> insertionSort(muestraPequeña.clone()));
        medirOrdenamiento("Merge Sort (Muestra 1M) O(n log n)", () -> Arrays.sort(muestraGrande.clone()));
        medirOrdenamiento("Shell Sort (Muestra 1M) O(n^1.5)", () -> shellSort(muestraGrande.clone()));
        medirOrdenamiento("Counting Sort (Muestra 1M) O(n+k)", () -> countingSort(muestraGrande.clone()));
        medirOrdenamiento("Radix Sort (Muestra 1M) O(nk)", () -> radixSort(muestraGrande.clone()));
    }

    private static void medirOrdenamiento(String nombre, Runnable algoritmo) {
        long inicio = System.currentTimeMillis();
        algoritmo.run();
        long fin = System.currentTimeMillis();
        System.out.println(nombre + " tardó: " + (fin - inicio) + " ms");
    }

    // Implementaciones básicas de ordenamiento
    private static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length-1; i++)
            for (int j = 0; j < arr.length-i-1; j++)
                if (arr[j] > arr[j+1]) { int temp = arr[j]; arr[j] = arr[j+1]; arr[j+1] = temp; }
    }

    private static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; ++i) {
            int key = arr[i]; int j = i - 1;
            while (j >= 0 && arr[j] > key) { arr[j + 1] = arr[j]; j = j - 1; }
            arr[j + 1] = key;
        }
    }

    private static void shellSort(int[] arr) {
        for (int gap = arr.length/2; gap > 0; gap /= 2)
            for (int i = gap; i < arr.length; i++) {
                int temp = arr[i]; int j;
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) arr[j] = arr[j - gap];
                arr[j] = temp;
            }
    }

    private static void countingSort(int[] arr) {
        int max = Arrays.stream(arr).max().getAsInt();
        int min = Arrays.stream(arr).min().getAsInt();
        int range = max - min + 1;
        int[] count = new int[range];
        int[] output = new int[arr.length];
        for (int i = 0; i < arr.length; i++) count[arr[i] - min]++;
        for (int i = 1; i < count.length; i++) count[i] += count[i - 1];
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
        }
    }

    private static void radixSort(int[] arr) {
        // Implementación simplificada para números positivos (desplazados)
        int min = Arrays.stream(arr).min().getAsInt();
        for (int i = 0; i < arr.length; i++) arr[i] -= min; 
        int m = Arrays.stream(arr).max().getAsInt();
        for (int exp = 1; m / exp > 0; exp *= 10) countSortForRadix(arr, exp);
        for (int i = 0; i < arr.length; i++) arr[i] += min;
    }

    private static void countSortForRadix(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];
        for (int i = 0; i < n; i++) count[(arr[i] / exp) % 10]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }
        System.arraycopy(output, 0, arr, 0, n);
    }

    // --- ACTIVIDAD 2: OPTIMIZACIÓN (SUMA DE PARES / TWO SUM) ---
    /*
     * ENUNCIADO: Dado un arreglo de N números y un valor objetivo 'S', determinar
     * si existen dos números en el arreglo que sumen exactamente 'S'.
     */
    private static void actividad2Optimizado() {
        // 1. Aumentamos N para que el O(N^2) sufra de verdad
        int N = 100000; 
        int[] datos = new Random().ints(N, -1000, 1000).toArray();
        
        // 2. Usamos un target IMPOSIBLE (3000) para forzar que recorran todo el algoritmo
        // Como el rango es de -1000 a 1000, la suma máxima es 2000. 
        // Al buscar 3000, obligamos a ambos algoritmos a completar todos sus ciclos.
        int target = 3000; 

        System.out.println("\n--- Actividad 2: Suma de Pares (Peor Caso - Target: " + target + ") ---");

        // Solución Genérica O(N^2)
        long inicio = System.nanoTime();
        boolean res1 = solucionGenerica(datos, target);
        long fin = System.nanoTime();
        System.out.println("Solución Genérica O(N^2) - Tiempo: " + (fin - inicio) / 1e6 + " ms");

        // Solución Optimizada O(N log N)
        inicio = System.nanoTime();
        Arrays.sort(datos); // El ordenamiento es el que hace la magia
        boolean res2 = solucionOptimizada(datos, target); 
        fin = System.nanoTime();
        System.out.println("Solución Optimizada O(N log N) - Tiempo: " + (fin - inicio) / 1e6 + " ms");
    }

    private static boolean solucionGenerica(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) return true;
            }
        }
        return false;
    }

    private static boolean solucionOptimizada(int[] arr, int target) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            int suma = arr[i] + arr[j];
            if (suma == target) return true;
            if (suma < target) i++;
            else j--;
        }
        return false;
    }

    private static void mostrarSpecs() {
        System.out.println("\n--- Características del Ordenador ---");
        System.out.println("SO: " + System.getProperty("os.name"));
        System.out.println("Arquitectura: " + System.getProperty("os.arch"));
        System.out.println("Procesadores lógicos: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Memoria JVM libre: " + Runtime.getRuntime().freeMemory() / (1024 * 1024) + " MB");
    }
}