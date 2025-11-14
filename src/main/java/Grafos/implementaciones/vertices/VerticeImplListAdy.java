package Grafos.implementaciones.vertices;

import EstructurasTP1.ListaEnlazadaGenerica;
import EstructurasTP1.ListaGenerica;
import Grafos.implementaciones.arita.AristaImpl;
import Grafos.interfaces.Arista;
import Grafos.interfaces.Vertice;

public class VerticeImplListAdy<T> implements Vertice<T> {
    private T dato;
    private int posicion;
    private ListaGenerica<Arista<T>> adyacentes;

    public VerticeImplListAdy(T dato, int posicion){
        this.dato=dato;
        this.posicion=posicion;
        this.adyacentes= new ListaEnlazadaGenerica<>();
    }

    @Override
    public T dato() {
        return this.dato;
    }

    @Override
    public void setDato(T dato) {
        this.dato=dato;
    }

    @Override
    public int getPosicion() {
        return this.posicion;
    }

    public void setPosicion(int posicion){
        this.posicion=posicion;
    }

    public void conectar(Vertice<T> v){
        Arista<T> arista = new AristaImpl<T>(v, 1);
        adyacentes.agregarFinal(arista);
    }
    public void conectar(Vertice<T> v,int pos){
        Arista<T> arista = new AristaImpl<T>(v, 1);
        adyacentes.agregarEn(arista,pos);
    }
    public void desconectar(Vertice<T> v){
        this.adyacentes.comenzar();
        while (!this.adyacentes.fin()) {
            Arista<T> a = this.adyacentes.proximo();
            if (a.verticeDestino().equals(v)) {
                this.adyacentes.eliminar(a);
                break;
            }
        }
    }

    public ListaGenerica<Arista<T>> obtenerAdyacentes() {
        return adyacentes;
    }

    public boolean esAdyacente(Vertice<T>v){
        this.adyacentes.comenzar();
        while (!this.adyacentes.fin()) {
            Arista<T> a = this.adyacentes.proximo();
            if (a.verticeDestino().equals(v)) {
                return true;
            }
        }
        return false;
    }

    public int peso(Vertice<T> v){
        for(int i = 0; i < adyacentes.tamanio(); i++){
            Arista<T> arista = adyacentes.elemento(i);
            if(arista.verticeDestino().equals(v)){
                return arista.peso();
            }
        }
        return -1;
    }
    public Arista<T> obtenerArista(Vertice<T> v){
        for (int i = 0; i < adyacentes.tamanio(); i++) {
            Arista<T> arista= adyacentes.elemento(i);
            if(arista.verticeDestino().equals(v)){
                return arista;
            }
        }
        return null;
    }

}

