package Recorridos;

import EstructurasTP1.ColaPrioridades;
import EstructurasTP1.MaxHeap;
import EstructurasTP1.MinHeap;

public class RecorridosHeap {

    //esta es conocida por recorrer por niveles
    public void recorrerHeap(MaxHeap<String> heap){
        for (int i = 0; i < heap.getDatos().length; i++) {
            System.out.println(heap.getDatos()[i]);
        }
    }
    //Debido a que el heap ocupa un arreglo,ya sea un arrayList o un arreglo tipo[]
    //se puede recorrer como cualquier estructura tipo lista de forma tradicional

    //Sin embargo hay mas formas, por ejemplos recorrer por prioridad o ordenado
    public void prioridad(MinHeap<String> heap){
        MinHeap<String> aux=new MinHeap<>();
        for (int i = 0; i < heap.getDatos().length; i++) {
            aux.agregar(heap.getDatos()[i]);
        }
        while (!heap.esVacia()) {
            heap.tope();
            heap.eliminar();
        }
        //se usa una estrutctura auxiliar debido a que esta forma destruye el heap original
    }
    //tambien se puede recorrer estilo arbol
    private void preorder(int pos,MaxHeap<String> heap) {
        if (pos >= heap.getCantelementos()) return;

        System.out.print(heap.getDatos()[pos] + " ");

        preorder(2 * pos + 1,heap);  // hijo izquierdo
        preorder(2 * pos + 2,heap);  // hijo derecho
    }
    private void inorder(int pos,MaxHeap<String> heap) {
        if (pos >= heap.getCantelementos()) return;

        inorder(2 * pos + 1,heap);
        System.out.print(heap.getDatos()[pos] + " ");
        inorder(2 * pos + 2,heap);
    }

    private void postorder(int pos,MaxHeap<String> heap) {
        if (pos >= heap.getCantelementos()) return;

        postorder(2 * pos + 1,heap);
        postorder(2 * pos + 2,heap);
        System.out.print(heap.getDatos()[pos] + " ");
    }


}
