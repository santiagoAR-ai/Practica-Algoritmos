package EstructurasTP1.Arboles;

import EstructurasTP1.ListaEnlazadaGenerica;
import EstructurasTP1.ListaGenerica;

public class ArbolBinarioDeBusqueda<T extends Comparable<T>> {
    private T dato;
    private ArbolBinarioDeBusqueda<T> hijoIzquierdo;
    private ArbolBinarioDeBusqueda<T> hijoDerecho;


    public ArbolBinarioDeBusqueda() {
        super();
    }

    public ArbolBinarioDeBusqueda(T dato) {
        this.dato = dato;
    }

    /*
     * getters y setters
     *
     */
    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    /**
     * Preguntar antes de invocar si tieneHijoIzquierdo()
     * @return
     */

    public ArbolBinarioDeBusqueda<T> getHijoIzquierdo() {
        return this.hijoIzquierdo;
    }

    public ArbolBinarioDeBusqueda<T> getHijoDerecho() {
        return this.hijoDerecho;

    }

    private void setHijoIzquierdo(ArbolBinarioDeBusqueda<T> hijo) {
        this.hijoIzquierdo = hijo;

    }


    private void setHijoDerecho(ArbolBinarioDeBusqueda<T> hijo) {
        this.hijoDerecho = hijo;
    }


    public boolean incluye (Comparable<T> dato){
        return this.buscar(dato, this) != null;
    }


    public ArbolBinarioDeBusqueda<T> buscar (Comparable<T> x, ArbolBinarioDeBusqueda<T> arbol){
        if (arbol != null) {
            if (x.compareTo(arbol.getDato()) < 0) {
                arbol = this.buscar(x, arbol.getHijoIzquierdo());
            } else if (x.compareTo(arbol.getDato()) > 0) {
                arbol = this.buscar(x, arbol.getHijoDerecho());
            } else
                ; // Se encontro el dato, asi que es arbol
            return arbol;
        } else {
            return null;
        }
    }

    public void agregar (T dato){
        if(this.esVacio()) {
            this.setDato(dato);
        }
        if (dato.compareTo(this.dato) < 0) {
            if (this.hijoIzquierdo == null) {
                this.hijoIzquierdo = new ArbolBinarioDeBusqueda<>(dato);
            } else {
                this.hijoIzquierdo.agregar(dato);
            }
        } else if (dato.compareTo(this.dato) > 0) {
            if (this.hijoDerecho == null) {
                this.hijoDerecho = new ArbolBinarioDeBusqueda<>(dato);
            } else {
                this.hijoDerecho.agregar(dato);
            }
        }
    }

    private void agregar (Comparable<T> dato, ArbolBinarioDeBusqueda<T> arbol){
        if(!arbol.esVacio()){
            if(dato.compareTo(arbol.getDato())<0){
                arbol.agregar(dato,arbol.getHijoIzquierdo());
            }else if (dato.compareTo(arbol.getDato()) > 0) {
                arbol.agregar(dato,arbol.getHijoDerecho());
            }
        }else arbol.setDato((T) dato);

    }

    public ArbolBinarioDeBusqueda<T> buscarMayorDeLosMenores (ArbolBinarioDeBusqueda<T> arbol) {
        if(arbol.esVacio() && !arbol.tieneHijoIzquierdo()){
            return null;
        }
        return buscarMayor(arbol.getHijoIzquierdo());
    }

    public ArbolBinarioDeBusqueda<T> buscarMayor (ArbolBinarioDeBusqueda<T> arbol) {
        if(arbol.esVacio()) {
            return null;
        }
        return arbol.buscarMayor(arbol.getHijoDerecho());
    }

    public ArbolBinarioDeBusqueda<T> buscarMenorDeLosMayores (ArbolBinarioDeBusqueda<T> arbol) {
        if(arbol.esVacio() && !arbol.tieneHijoDerecho()){
            return null;
        }
        return buscarMayor(arbol.getHijoDerecho());
    }

    public ArbolBinarioDeBusqueda<T> buscarMenor (ArbolBinarioDeBusqueda<T> arbol) {
        if(arbol.esVacio()) {
            return null;
        }
        return arbol.buscarMayor(arbol.getHijoIzquierdo());
    }

    @Override
    public String toString() {
        return this.getDato().toString();
    }

    public boolean esVacio() {
        return this.getDato() == null && !this.tieneHijoIzquierdo() && !this.tieneHijoDerecho();
    }

    public boolean tieneHijoDerecho() {
        return this.hijoDerecho!= null;
    }

    public boolean tieneHijoIzquierdo() {
        return this.hijoIzquierdo!= null;
    }

    public boolean esHoja() {
        return (!this.tieneHijoIzquierdo() && !this.tieneHijoDerecho());

    }

    public ListaGenerica<Integer> caminoRecorrido (ArbolBinarioDeBusqueda<Integer> arbol, int valor){
        if(arbol.esVacio()|| arbol.buscar(valor, arbol).esVacio()){
            return null;
        }
        ListaGenerica<Integer> lista= new ListaEnlazadaGenerica<>();
        lista.agregarFinal(arbol.getDato());
        buscarYGuardarEnLista(lista,arbol,valor);
        return lista;
    }

    private void buscarYGuardarEnLista(ListaGenerica<Integer> lista, ArbolBinarioDeBusqueda<Integer> arbol, int valor) {
        if(arbol.esVacio() || arbol.getDato().equals(valor)){
            return;
        }
        if (arbol.getDato() > valor) {
            if (arbol.getHijoIzquierdo() != null) {
                lista.agregarFinal(arbol.getHijoIzquierdo().getDato() * -1);
                buscarYGuardarEnLista(lista, arbol.getHijoIzquierdo(), valor);
            }
        } else {
            if (arbol.getHijoDerecho() != null) {
                lista.agregarFinal(arbol.getHijoDerecho().getDato());
                buscarYGuardarEnLista(lista, arbol.getHijoDerecho(), valor);
            }
        }
    }


}

