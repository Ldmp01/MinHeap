package ordenamiento;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class MinHeap {

    // Atributos
    private ArrayList<Integer> monticulo;

    // Constructor
    public MinHeap() {
        monticulo = new ArrayList<>();
    }

    // Operaciones
    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    private int getIzq(int i) {
        return (2 * i) + 1;
    }

    private int getDer(int i) {
        return (2 * i) + 2;
    }

    private int getPadre(int i) {
        return (i - 1) / 2;
    }

    public void insertar(int dato) {
        monticulo.add(dato);
        upHeapify(monticulo.size() - 1);
    }

    private void upHeapify(int indice) {
        if (indice == 0) {
            return;
        }
        int padre = getPadre(indice);
        if (monticulo.get(indice) < monticulo.get(padre)) {
            intercambiar(indice, padre);
            upHeapify(padre);
        }
    }

    public int eliminarMin() {
        if (estaVacio()) {
            throw new NoSuchElementException("El montículo esta vacío.\n");
        }

        int min = monticulo.get(0);
        int ultimo = monticulo.remove(monticulo.size() - 1);

        if (!monticulo.isEmpty()) {
            monticulo.set(0, ultimo);
            downHeapify(0);
        }

        return min;
    }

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

    public int peek() {
        if (estaVacio()) {
            throw new NoSuchElementException("El montículo esta vacío.\n");
        }
        return monticulo.get(0);
    }

    public void heapify(ArrayList<Integer> datos) {
        this.monticulo = new ArrayList<>(datos);
        for (int i = (monticulo.size() / 2) - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    private void intercambiar(int i, int j) {
        int temp = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temp);
    }

    public String toString() {
        return "MinHeap{" +
                "monticulo=" + monticulo +
                '}';
    }
}