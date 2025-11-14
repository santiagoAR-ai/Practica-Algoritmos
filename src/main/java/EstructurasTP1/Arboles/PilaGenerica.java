package EstructurasTP1.Arboles;

import EstructurasTP1.ListaGenerica;
import EstructurasTP1.NodoGenerico;

public class PilaGenerica<T> extends ListaGenerica<T> {
    private NodoGenerico<T> cabeza;
    private NodoGenerico<T> fin;
    private NodoGenerico<T> actual;
    @Override
    public void comenzar() {
        actual = cabeza;
    }

    @Override
    public T proximo() {
        if(actual == null){
            return null;
        }
        T dato = actual.getDato();
        actual = actual.getSiguiente();
        return dato;
    }

    @Override
    public boolean fin() {
        return actual == null;
    }

    @Override
    public T elemento(int pos) {
        return null;
    }

    @Override
    public boolean agregarEn(T elem, int pos) {
        return false;
    }

    @Override
    public boolean agregarInicio(T elem) {
        return false;
    }

    @Override
    public boolean agregarFinal(T elem) {
        return false;
    }

    @Override
    public boolean eliminar(T elem) {
        return false;
    }

    @Override
    public boolean eliminarEn(int pos) {
        return false;
    }

    @Override
    public boolean incluye(T elem) {
        return false;
    }

    @Override
    public boolean esVacia() {
        return false;
    }

    @Override
    public int tamanio() {
        return 0;
    }

    @Override
    public boolean reemplazarEn(T elem, int pos) {
        return false;
    }

    @Override
    public ListaGenerica<T> clonar() {
        return null;
    }

    public void apilar(T elem){
        NodoGenerico<T> nuevo = new NodoGenerico<>();
        nuevo.setDato(elem);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
    }
    public T desapilar(){
        if(cabeza==null){
            return null;
        }
        T dato= cabeza.getDato();
        cabeza= cabeza.getSiguiente();
        return dato;
    }
    public T tope(){
        if(cabeza==null){
            return null;
        }
        var elem= cabeza.getDato();
        return elem;
    }

}

