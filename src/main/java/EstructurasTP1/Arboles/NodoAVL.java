package EstructurasTP1.Arboles;

public class NodoAVL<T> {
    private T dato;
    private int altura;
    private NodoAVL<T> hijoIzquierdo;
    private NodoAVL<T> hijoDerecho;

    public NodoAVL(T dato) {
        this.dato = dato;
        this.altura = 1;   // un nodo recién creado tiene altura 1
    }

    public T getDato() {
        return dato;
    }
    public void setDato(T dato){
        this.dato = dato;
    }

    public int getAltura() {
        return altura;
    }
    public void setAltura(int h){
        this.altura = h;
    }

    public NodoAVL<T> getHijoIzquierdo(){
        return hijoIzquierdo;
    }
    public void setHijoIzquierdo(NodoAVL<T> nuevoHijo){
        this.hijoIzquierdo = nuevoHijo;
    }

    public NodoAVL<T> getHijoDerecho(){
        return hijoDerecho;
    }
    public void setHijoDerecho(NodoAVL<T> nuevoHijo){
        this.hijoDerecho = nuevoHijo;
    }
}

