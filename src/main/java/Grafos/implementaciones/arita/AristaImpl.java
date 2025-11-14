package Grafos.implementaciones.arita;

import Grafos.interfaces.Arista;
import Grafos.interfaces.Vertice;

public class AristaImpl<T>implements Arista<T> {
    private Vertice<T> destino;
    private int peso; // si es ponderado peso puede ocupar cualquier valor numerico
    //sino peso simplemente indica el estado de la conexion

    public AristaImpl(Vertice<T> destino, int peso) {
        this.destino = destino;
        this.peso = peso;
    }

    @Override
    public Vertice<T> verticeDestino() {
        return this.destino;
    }

    @Override
    public int peso() {
        return this.peso;
    }
}

