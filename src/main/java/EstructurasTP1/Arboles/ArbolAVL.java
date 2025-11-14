package EstructurasTP1.Arboles;

import java.util.LinkedList;
import java.util.Queue;

public class ArbolAVL<T extends Comparable<T>> {

    private NodoAVL<T> raiz;

    public ArbolAVL(){
        this.raiz = null;
    }

    public ArbolAVL(T dato){
        this.raiz = new NodoAVL<>(dato);
    }

    public boolean esVacio(){
        return raiz == null;
    }

    public T getDatoRaiz(){
        return esVacio() ? null : raiz.getDato();
    }

    public ArbolAVL<T> getHijoIzquierdo(){
        if(esVacio()) return null;
        ArbolAVL<T> izq = new ArbolAVL<>();
        izq.raiz = raiz.getHijoIzquierdo();
        return izq;
    }

    public ArbolAVL<T> getHijoDerecho(){
        if(esVacio()) return null;
        ArbolAVL<T> der = new ArbolAVL<>();
        der.raiz = raiz.getHijoDerecho();
        return der;
    }

    // -------------------------------------------------
    // Insertar un elemento
    // -------------------------------------------------
    public void insertar(T elem){
        raiz = insertarRec(raiz, elem);
    }

    private NodoAVL<T> insertarRec(NodoAVL<T> nodo, T elem){
        if(nodo == null)
            return new NodoAVL<>(elem);

        int cmp = elem.compareTo(nodo.getDato());

        if(cmp < 0){
            nodo.setHijoIzquierdo(insertarRec(nodo.getHijoIzquierdo(), elem));
        } else if(cmp > 0){
            nodo.setHijoDerecho(insertarRec(nodo.getHijoDerecho(), elem));
        } else {
            // elemento repetido, ignoramos o podés manejarlo distinto
            return nodo;
        }

        // actualizamos altura
        actualizarAltura(nodo);

        // balanceamos
        return balancear(nodo);
    }

    // -------------------------------------------------
    // includes / buscar
    // -------------------------------------------------
    public boolean incluye(T elem){
        return buscarRec(raiz, elem) != null;
    }

    private NodoAVL<T> buscarRec(NodoAVL<T> nodo, T elem){
        if(nodo == null) return null;

        int cmp = elem.compareTo(nodo.getDato());

        if(cmp == 0) return nodo;
        if(cmp < 0) return buscarRec(nodo.getHijoIzquierdo(), elem);
        return buscarRec(nodo.getHijoDerecho(), elem);
    }

    public void buscar(T elem){
        // No hace nada útil en la firma actual, pero lo dejo así
        NodoAVL<T> res = buscarRec(raiz, elem);
        if(res == null){
            System.out.println("No encontrado");
        } else {
            System.out.println("Encontrado: " + res.getDato());
        }
    }

    // -------------------------------------------------
    // Alturas y factores
    // -------------------------------------------------
    private int altura(NodoAVL<T> nodo){
        return nodo == null ? 0 : nodo.getAltura();
    }

    private void actualizarAltura(NodoAVL<T> nodo){
        int h = Math.max(altura(nodo.getHijoIzquierdo()), altura(nodo.getHijoDerecho())) + 1;
        nodo.setAltura(h);
    }

    private int factorBalance(NodoAVL<T> nodo){
        return nodo == null ? 0 :
                altura(nodo.getHijoIzquierdo()) - altura(nodo.getHijoDerecho());
    }

    // -------------------------------------------------
    // Balanceo
    // -------------------------------------------------
    private NodoAVL<T> balancear(NodoAVL<T> nodo){
        int fb = factorBalance(nodo);

        // caso Left-Left
        if(fb > 1 && factorBalance(nodo.getHijoIzquierdo()) >= 0){
            return rotacionSimpleDerecha(nodo);
        }

        // caso Left-Right
        if(fb > 1 && factorBalance(nodo.getHijoIzquierdo()) < 0){
            nodo.setHijoIzquierdo(rotacionSimpleIzquierda(nodo.getHijoIzquierdo()));
            return rotacionSimpleDerecha(nodo);
        }

        // caso Right-Right
        if(fb < -1 && factorBalance(nodo.getHijoDerecho()) <= 0){
            return rotacionSimpleIzquierda(nodo);
        }

        // caso Right-Left
        if(fb < -1 && factorBalance(nodo.getHijoDerecho()) > 0){
            nodo.setHijoDerecho(rotacionSimpleDerecha(nodo.getHijoDerecho()));
            return rotacionSimpleIzquierda(nodo);
        }

        return nodo;
    }

    // -------------------------------------------------
    // Rotaciones
    // -------------------------------------------------
    private NodoAVL<T> rotacionSimpleIzquierda(NodoAVL<T> x){
        NodoAVL<T> y = x.getHijoDerecho();
        NodoAVL<T> T2 = y.getHijoIzquierdo();

        y.setHijoIzquierdo(x);
        x.setHijoDerecho(T2);

        actualizarAltura(x);
        actualizarAltura(y);

        return y;
    }

    private NodoAVL<T> rotacionSimpleDerecha(NodoAVL<T> y){
        NodoAVL<T> x = y.getHijoIzquierdo();
        NodoAVL<T> T2 = x.getHijoDerecho();

        x.setHijoDerecho(y);
        y.setHijoIzquierdo(T2);

        actualizarAltura(y);
        actualizarAltura(x);

        return x;
    }

    //Los recorridos son los mismos que en cualquier otro arbol
    public void porNiveles(){
        if(raiz == null) return;

        Queue<NodoAVL<T>> cola = new LinkedList<>();
        cola.add(raiz);

        while(!cola.isEmpty()){
            NodoAVL<T> act = cola.poll();
            System.out.print(act.getDato() + " ");

            if(act.getHijoIzquierdo() != null)
                cola.add(act.getHijoIzquierdo());

            if(act.getHijoDerecho() != null)
                cola.add(act.getHijoDerecho());
        }
    }
    public void preOrden(NodoAVL<T> nodo){
        if(nodo == null) return;
        System.out.print(nodo.getDato() + " ");
        preOrden(nodo.getHijoIzquierdo());
        preOrden(nodo.getHijoDerecho());
    }
    public void inOrden(NodoAVL<T> nodo){
        if(nodo == null) return;
        inOrden(nodo.getHijoIzquierdo());
        System.out.print(nodo.getDato() + " ");
        inOrden(nodo.getHijoDerecho());
    }
    public void postOrden(NodoAVL<T> nodo){
        if(nodo == null) return;
        postOrden(nodo.getHijoIzquierdo());
        postOrden(nodo.getHijoDerecho());
        System.out.print(nodo.getDato() + " ");
    }


}

