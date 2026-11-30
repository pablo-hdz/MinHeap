/*
Autor: Pablo Daniel Hernández Meléndez
Fecha : 29/11/2026
 */

package Main;

import java.util.ArrayList;

/**
 * Montículo mínimo (min-heap) implementado sobre un ArrayList.
 * La casilla 0 es la cima. Para un nodo en el índice i:
 * hijo izquierdo = 2i + 1, hijo derecho = 2i + 2, padre = (i - 1) / 2.
 * Se permiten llaves duplicadas.
 */
public class MinHeap {
    // Atributos
    private ArrayList<Integer> monticulo;

    // Constructor
    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    // Operaciones auxiliares
    public boolean estaVacia() {
        return monticulo.isEmpty();
    }

    public int getTamano() {
        return monticulo.size();
    }

    private int getPadre(int i) {
        return (i - 1) / 2;
    }

    private int getIzq(int i) {
        return (2 * i) + 1;
    }

    private int getDer(int i) {
        return (2 * i) + 2;
    }

    private void intercambiar(int i, int j) {
        int temp = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temp);
    }

    // Operaciones principales

    /** Inserta el nodo al final y lo sube hasta su lugar correcto. */
    public void insertar(int nodo) {
        if (nodo < 0) {
            System.out.println("Nodo negativo, no se permite.");
            return;
        }
        monticulo.add(nodo);
        upHeapify(monticulo.size() - 1);
    }

    /** Sube el nodo mientras sea menor que su padre (recursivo). */
    private void upHeapify(int i) {
        if (i <= 0) {
            return; // La cima no tiene padre
        }
        int padre = getPadre(i);
        if (monticulo.get(i) < monticulo.get(padre)) {
            intercambiar(i, padre);
            upHeapify(padre);
        }
    }

    /** Retorna la cima, colocando antes el último elemento en su lugar. */
    public int eliminarMin() {
        if (estaVacia()) {
            System.out.println("El montículo está vacío.");
            return -1;
        }
        int min = monticulo.get(0);
        int ultimo = monticulo.remove(monticulo.size() - 1);
        if (!estaVacia()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }
        return min;
    }

    /** Baja el nodo intercambiándolo con su hijo más pequeño (recursivo). */
    private void downHeapify(int i) {
        int izq = getIzq(i);
        int der = getDer(i);
        int menor = i;

        if (izq < monticulo.size() && monticulo.get(izq) < monticulo.get(menor)) {
            menor = izq;
        }
        if (der < monticulo.size() && monticulo.get(der) < monticulo.get(menor)) {
            menor = der;
        }
        if (menor != i) {
            intercambiar(i, menor);
            downHeapify(menor);
        }
    }

    /** Retorna la cima sin eliminarla. */
    public int peek() {
        if (estaVacia()) {
            System.out.println("El montículo está vacío.");
            return -1;
        }
        return monticulo.get(0);
    }

    /** Convierte un arreglo desordenado en un montículo válido. */
    public void heapify(int[] arreglo) {
        // Verificar que no existan números negativos
        for (int numero : arreglo) {
            if (numero < 0) {
                System.out.println("El arreglo contiene números negativos, no se permite.");
                return;
            }
        }
        // Reemplazar el contenido anterior
        monticulo.clear();
        for (int numero : arreglo) {
            monticulo.add(numero);
        }
        // Aplicar downHeapify desde el último nodo con hijos hasta la cima
        for (int i = getPadre(monticulo.size() - 1); i >= 0; i--) {
            downHeapify(i);
        }
    }

    @Override
    public String toString() {
        return monticulo.toString();
    }
}
