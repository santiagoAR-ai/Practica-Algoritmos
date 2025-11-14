package EstructurasTP1;

public class MaxHeap<T extends Comparable<T>> implements ColaPrioridades<T> {

    private T[] datos;
    private int cantelementos;

    public T[] getDatos(){
        return this.datos;
    }

    public int getCantelementos(){
        return this.cantelementos;
    }

    public MaxHeap() {
        datos = (T[]) new Comparable[100];
        cantelementos = 0;
    }

    public MaxHeap(ListaGenerica<T> lista) {
        datos = (T[]) new Comparable[100];
        for (int i = 0; i < lista.tamanio(); i++) {
            agregar(lista.elemento(i));
        }
    }

    public void imprimir() {
        for (int i = 0; i < cantelementos; i++) {
            System.out.print(datos[i] + " ");
        }
        System.out.println();
    }

    private void percolate_up() {
        int i = this.cantelementos - 1;
        T valor = datos[i];

        while (i > 0 && valor.compareTo(datos[(i - 1) / 2]) > 0) {
            datos[i] = datos[(i - 1) / 2];
            i = (i - 1) / 2;
        }
        datos[i] = valor;
    }

    private void percolate_down(int i) {
        T valor = datos[i];
        int hijo;

        while (2 * i + 1 < cantelementos) {   // tiene hijo izquierdo
            hijo = 2 * i + 1;

            // si hay hijo derecho y es mayor que el izquierdo → elegirlo
            if (hijo + 1 < cantelementos && datos[hijo + 1].compareTo(datos[hijo]) > 0) {
                hijo++;
            }

            if (datos[hijo].compareTo(valor) > 0) {
                datos[i] = datos[hijo];
                i = hijo;
            } else {
                break;
            }
        }
        datos[i] = valor;
    }

    @Override
    public boolean esVacia() {
        return cantelementos == 0;
    }

    @Override
    public void eliminar() {
        if (!esVacia()) {
            datos[0] = datos[cantelementos - 1];  // ✅ mover último a raíz
            cantelementos--;
            if (cantelementos > 0) percolate_down(0); // ✅ filtrar desde raíz
        }
    }

    @Override
    public boolean agregar(T elem) {
        if (cantelementos == datos.length) return false; // evitar overflow

        datos[cantelementos] = elem;
        cantelementos++;
        percolate_up();
        return true;
    }

    @Override
    public void tope() {
        if (!esVacia()) System.out.println(datos[0]);
    }
}


