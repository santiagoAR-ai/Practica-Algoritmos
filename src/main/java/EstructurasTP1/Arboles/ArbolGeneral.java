package EstructurasTP1.Arboles;

import EstructurasTP1.ListaEnlazadaGenerica;
import EstructurasTP1.ListaGenerica;

import java.util.LinkedList;
import java.util.Queue;

public class ArbolGeneral<T> {

    private T dato;

    private ListaGenerica<ArbolGeneral<T>> hijos = new ListaEnlazadaGenerica<>();

    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    public void setHijos(ListaGenerica<ArbolGeneral<T>> hijos) {
        if (hijos == null)
            this.hijos = new ListaEnlazadaGenerica<ArbolGeneral<T>>();
        else
            this.hijos = hijos;
    }

    public ArbolGeneral(T dato) {
        this.dato = dato;
    }

    public ArbolGeneral(T dato, ListaGenerica<ArbolGeneral<T>> hijos) {
        this(dato);
        if (hijos == null)
            this.hijos = new ListaEnlazadaGenerica<ArbolGeneral<T>>();
        else
            this.hijos = hijos;
    }

    public ListaGenerica<ArbolGeneral<T>> getHijos() {
        return this.hijos;
    }

    public void agregarHijo(ArbolGeneral<T> unHijo) {
        this.getHijos().agregarFinal(unHijo);
    }

    public boolean esHoja() {

        return !this.tieneHijos();
    }

    public boolean tieneHijos() {
        return !this.hijos.esVacia();
    }

    public boolean esVacio() {

        return this.dato == null && !this.tieneHijos();
    }


    public void eliminarHijo(ArbolGeneral<T> hijo) {
        if (this.tieneHijos()) {
            ListaGenerica<ArbolGeneral<T>> hijos = this.getHijos();
            if (hijos.incluye(hijo))
                hijos.eliminar(hijo);
        }
    }

    public ListaEnlazadaGenerica<T> preOrden() {
        if (esVacio()) {
            return null;
        }
        ListaEnlazadaGenerica<T> lista = new ListaEnlazadaGenerica<>();
        recorrerPreOrden(lista);
        return lista;
    }// lo hice de esta forma porque pense de forma estricta que este metodo tenia que devolver una lista

    private void recorrerPreOrden(ListaEnlazadaGenerica<T> lista) {
        if (dato != null) {
            lista.agregarFinal(dato);
            hijos.comenzar();
            while (!hijos.fin()) {
                ArbolGeneral<T> hijo = hijos.proximo(); // voy al siguiente hijo
                hijo.recorrerPreOrden(lista);// llamo al metodo de recorrer PreOrden con el metodo del hijo del nodo actual
            }
        }

    }

    public Integer altura() {
        if (esVacio()) {
            return 0;
        }
        Integer maxaltura = 0;
        this.hijos.comenzar();
        while (!this.hijos.fin()) {
            ArbolGeneral<T> hijo = this.hijos.proximo();
            Integer h = hijo.altura();
            if (h > maxaltura) {
                maxaltura = h;
            }
        }
        return maxaltura + 1;
    }

    public Integer nivel(T dato) {
        if (esVacio()) {
            return 0;
        }
        return nivelRecursivo(dato, 0);
    }

    public Integer nivelRecursivo(T dato, int nivelActual) {
        if (this.esVacio()) {
            return -1; // no encontrado
        }

        if (this.getDato().equals(dato)) {
            return nivelActual;
        }

        this.hijos.comenzar();
        while (!this.hijos.fin()) {
            ArbolGeneral<T> hijo = this.hijos.proximo();
            int nivelEncontrado = hijo.nivelRecursivo(dato, nivelActual + 1);
            if (nivelEncontrado != -1) {
                return nivelEncontrado; // lo encontré en un subárbol
            }
        }
        return -1; // no está en este árbol
    }

    public Integer ancho() {
        if (this.esVacio()) {
            return 0;
        }
        int maxAncho = 0;
        Queue<ArbolGeneral<T>> cola = new LinkedList<>();
        cola.add(this);
        while (!cola.isEmpty()) {
            int nodosNivel = cola.size();
            if (nodosNivel > maxAncho) {
                maxAncho = nodosNivel;
            }
            for (int i = 0; i < nodosNivel; i++) {
                ArbolGeneral<T> nodo = cola.poll();
                ListaGenerica<ArbolGeneral<T>> hijos = nodo.getHijos();
                hijos.comenzar();
                while (!hijos.fin()) {
                    cola.add(hijos.proximo());
                }
            }
        }
        return maxAncho;
    }


}
