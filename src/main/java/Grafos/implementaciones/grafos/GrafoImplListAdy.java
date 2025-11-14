package Grafos.implementaciones.grafos;

import EstructurasTP1.ListaEnlazadaGenerica;
import EstructurasTP1.ListaGenerica;
import Grafos.implementaciones.arita.AristaImpl;
import Grafos.implementaciones.vertices.VerticeImplListAdy;
import Grafos.interfaces.Arista;
import Grafos.interfaces.Grafo;
import Grafos.interfaces.Vertice;

public class GrafoImplListAdy<T> implements Grafo<T> {
    private ListaGenerica<Vertice<T>> lista;
    public GrafoImplListAdy(){
        lista= new ListaEnlazadaGenerica<>();
    }

    @Override
    public void agregarVertice(Vertice<T> v) {
        if(!lista.incluye(v)){
            VerticeImplListAdy<T> nuevoVertice=
                    new VerticeImplListAdy<>(v.dato(),lista.tamanio());
            lista.agregarFinal(nuevoVertice);
        }
    }

    @Override
    public void eliminarVertice(Vertice<T> v) {
        if (lista.incluye(v)) {
            for (int i = 0; i < lista.tamanio(); i++) {
                VerticeImplListAdy<T> actual = (VerticeImplListAdy<T>) lista.elemento(i);
                if (!actual.equals(v)) {
                    actual.desconectar(v);
                }
            }
            lista.eliminar(v);
        }
    }


    @Override
    public void conectar(Vertice<T> origen, Vertice<T> destino) {
        conectar(origen,destino,1);
    }

    @Override
    public void conectar(Vertice<T> origen, Vertice<T> destino, int peso) {
        if (lista.incluye(origen) && lista.incluye(destino)) {
            VerticeImplListAdy<T> vOrigen = (VerticeImplListAdy<T>) origen;
            if (vOrigen.obtenerArista(destino) == null) {
                Arista<T> arista = new AristaImpl<>(destino, peso);
                vOrigen.obtenerAdyacentes().agregarFinal(arista);
            }
        }
    }

    @Override
    public void desConectar(Vertice<T> origen, Vertice<T> destino) {
        if(lista.incluye(origen)){
            ((VerticeImplListAdy<T>) origen).desconectar(destino);
        }
    }

    @Override
    public boolean esAdyacente(Vertice<T> origen, Vertice<T> destino) {
        if(lista.incluye(origen) && lista.incluye(destino)){
            VerticeImplListAdy<T> vOrigen = (VerticeImplListAdy<T>) origen;
            return vOrigen.esAdyacente(destino);
        }
        return false;
    }

    @Override
    public int peso(Vertice<T> origen, Vertice<T> destino) {
        if (lista.incluye(origen) && lista.incluye(destino)) {
            VerticeImplListAdy<T> vOrigen = (VerticeImplListAdy<T>) origen;
            return vOrigen.peso(destino);
        }
        return -1;
    }

    @Override
    public boolean esVacio() {
        return lista.esVacia();
    }

    @Override
    public ListaGenerica<Vertice<T>> listaDeVertices() {
        return this.lista;
    }

    @Override
    public ListaGenerica<Arista<T>> listaDeAdyacentes(Vertice<T> v) {
        if(lista.incluye(v)){
            VerticeImplListAdy<T> vert = (VerticeImplListAdy<T>) v;
            return vert.obtenerAdyacentes();
        }
        return null;
    }

    @Override
    public Vertice<T> vetice(int posicion) {
        return lista.elemento(posicion);
    }
}
