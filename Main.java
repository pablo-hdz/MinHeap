/*
Autor: Pablo Daniel Hernández Meléndez
Fecha : 29/11/2026
 */
package Main;

import java.util.Scanner;

public class Main {
    private static final Scanner leer = new Scanner(System.in);
    private static final MinHeap heap = new MinHeap();

    public static void main(String[] args) {
        menu();
        leer.close();
    }

    /** Menú de consola para utilizar todas las funciones del montículo. */
    public static void menu() {
        int opcion;
        do {
            System.out.println("MONTÍCULO MÍNIMO");
            System.out.println("1. Insertar un valor");
            System.out.println("2. Eliminar el mínimo");
            System.out.println("3. Ver la cima (peek)");
            System.out.println("4. Crear montículo desde un arreglo (heapify)");
            System.out.println("5. Mostrar el montículo");
            System.out.println("6. Salir");
            opcion = leerEntero("Digite una opción: ");

            switch (opcion) {
                case 1:
                    int valor = leerEntero("Digite el valor a insertar: ");
                    heap.insertar(valor);
                    System.out.println("Montículo: " + heap);
                    break;
                case 2:
                    if (!heap.estaVacia()) {
                        System.out.println("Mínimo eliminado: " + heap.eliminarMin());
                        System.out.println("Montículo: " + heap);
                    } else {
                        System.out.println("El montículo está vacío.");
                    }
                    break;
                case 3:
                    if (!heap.estaVacia()) {
                        System.out.println("Cima: " + heap.peek());
                    } else {
                        System.out.println("El montículo está vacío.");
                    }
                    break;
                case 4:
                    ejecutarHeapify();
                    break;
                case 5:
                    System.out.println("Montículo: " + heap);
                    break;
                case 6:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo.");
            }
        } while (opcion != 6);
    }

    /** Lee los números separados por espacios y construye el montículo. */
    private static void ejecutarHeapify() {
        System.out.print("Digite los números separados por espacios: ");
        String linea = leer.nextLine().trim();
        if (linea.isEmpty()) {
            System.out.println("No se ingresaron números.");
            return;
        }
        String[] partes = linea.split("\\s+");
        int[] arreglo = new int[partes.length];
        try {
            for (int i = 0; i < partes.length; i++) {
                arreglo[i] = Integer.parseInt(partes[i]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida, solo se permiten números enteros.");
            return;
        }
        heap.heapify(arreglo);
        System.out.println("Montículo: " + heap);
    }

    /** Lee un entero validando la entrada. */
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(leer.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida, digite un número entero.");
            }
        }
    }
}
