package EstructurasTP1;

public class ColaGenerica<T> extends ListaGenerica<T> {
    private NodoGenerico<T> inicio;
    private NodoGenerico<T> fin;
    private NodoGenerico<T> actual;
    private int tamanio = 0;

    @Override
    public void comenzar() {
        actual= inicio;
    }
    @Override
    public T proximo() {
        T elem = this.actual.getDato();
        this.actual = this.actual.getSiguiente();
        return elem;
    }

    @Override
    public boolean fin() {
        return (this.actual == null);
    }

    @Override
    public T elemento(int pos) {
        if (pos < 1 || pos > tamanio) return null;
        NodoGenerico<T> aux = inicio;
        for (int i = 1; i < pos; i++) aux = aux.getSiguiente();
        return aux.getDato();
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
        encolar(elem);
        return true;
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
        NodoGenerico<T> aux = inicio;
        while (aux != null) {
            if (aux.getDato().equals(elem)) return true;
            aux = aux.getSiguiente();
        }
        return false;
    }

    @Override
    public boolean esVacia() {
        return this.tamanio() == 0;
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
        ColaGenerica<T> nueva = new ColaGenerica<>();
        NodoGenerico<T> aux = inicio;
        while (aux != null) {
            nueva.encolar(aux.getDato());
            aux = aux.getSiguiente();
        }
        return nueva;
    }

    public void encolar(T elem){
        NodoGenerico<T> aux = new NodoGenerico<T>();
        aux.setDato(elem);
        if (this.inicio == null) {
            this.inicio = aux;
            this.actual = aux;
        } else {
            fin.setSiguiente(aux);
        }
        this.fin = aux;
    }

    public T desencolar() {
        if (this.inicio == null) {
            return null;
        }
        T dato = this.inicio.getDato();
        this.inicio = this.inicio.getSiguiente();
        if (this.inicio == null) {
            this.fin = null;
        }
        return dato;
    }

    public T tope() {
        if (this.inicio == null) {
            return null;
        }
        return this.inicio.getDato();
    }

}
