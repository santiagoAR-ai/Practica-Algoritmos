package Grafos.implementaciones.grafos;

import EstructurasTP1.ListaEnlazadaGenerica;
import EstructurasTP1.ListaGenerica;
import Grafos.implementaciones.arita.AristaImpl;
import Grafos.implementaciones.vertices.VerticeImplMatrizAdy;
import Grafos.interfaces.Arista;
import Grafos.interfaces.Grafo;
import Grafos.interfaces.Vertice;

public class GrafoImplMatrizAdy<T> implements Grafo<T> {
    public int maxVertices;
    public ListaGenerica<Vertice<T>> vertices;
    public int [][] matrizAdy;

    public GrafoImplMatrizAdy(int x){
        this.maxVertices=x;
        this.vertices= new ListaEnlazadaGenerica<>();
        this.matrizAdy= new int[x][x];
    }

    public VerticeImplMatrizAdy<T> buscarVertice(Vertice<T> vertice){
        this.vertices.comenzar();
        while (!this.vertices.fin()) {
            VerticeImplMatrizAdy<T> v = (VerticeImplMatrizAdy<T>) this.vertices.proximo();
            if (v.equals(vertice)) {
                return v;
            }
        }
        return null;
    }

    @Override
    public void agregarVertice(Vertice<T> v) {
        if (this.vertices.tamanio() < this.maxVertices && !this.vertices.incluye(v)) {
            VerticeImplMatrizAdy<T> nuevo = (VerticeImplMatrizAdy<T>) v;
            nuevo.setPosicion(this.vertices.tamanio());
            this.vertices.agregarFinal(nuevo);
        }
    }

    @Override
    public void eliminarVertice(Vertice<T> v) {

    }

    @Override
    public void conectar(Vertice<T> origen, Vertice<T> destino) {
        conectar(origen,destino,1);
    }

    @Override
    public void conectar(Vertice<T> origen, Vertice<T> destino, int peso) {
        if(this.vertices.incluye(origen) && this.vertices.incluye(destino)){
            this.matrizAdy[origen.getPosicion()][destino.getPosicion()]= peso;
        }
    }

    @Override
    public void desConectar(Vertice<T> origen, Vertice<T> destino) {
        if(this.vertices.incluye(origen) && this.vertices.incluye(destino)){
            this.matrizAdy[origen.getPosicion()][destino.getPosicion()]= 0;
        }
    }

    @Override
    public boolean esAdyacente(Vertice<T> origen, Vertice<T> destino) {
        if(this.vertices.incluye(origen) && this.vertices.incluye(destino)){
            return this.matrizAdy[origen.getPosicion()][destino.getPosicion()] != 0;
        }
        return false;
    }

    @Override
    public int peso(Vertice<T> origen, Vertice<T> destino) {
        return this.matrizAdy[origen.getPosicion()][destino.getPosicion()];
    }

    @Override
    public boolean esVacio() {
        return this.vertices.esVacia();
    }

    @Override
    public ListaGenerica<Vertice<T>> listaDeVertices() {
        return this.vertices;
    }

    @Override
    public ListaGenerica<Arista<T>> listaDeAdyacentes(Vertice<T> v) {
        ListaGenerica<Arista<T>> aristas = new ListaEnlazadaGenerica<>();
        if(this.vertices.incluye(v)){
            for (int i = 0; i < this.matrizAdy.length; i++) {
                if(this.matrizAdy[v.getPosicion()][i]!=0){
                    aristas.agregarFinal(new AristaImpl(this.vertices.elemento(i),this.matrizAdy[v.getPosicion()][i]));
                }
            }
        }
        return aristas;
    }

    @Override
    public Vertice<T> vetice(int posicion) {
        return this.vertices.elemento(posicion);
    }
}

