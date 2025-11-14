package Practica;

import EstructurasTP1.ListaEnlazadaGenerica;
import EstructurasTP1.ListaGenerica;
import Grafos.interfaces.Arista;
import Grafos.interfaces.Grafo;
import Grafos.interfaces.Vertice;

public class Ejercicio4parcial {

    public boolean recorridoMaratonValido(Grafo<String> posibleRecorrido, String largada){
        int posLargada=buscarCalle(posibleRecorrido,largada);
        if(posLargada==-1){
            return false;
        }
        int cantVertices = posibleRecorrido.listaDeVertices().tamanio();
        boolean[] visitados = new boolean[cantVertices];
        visitados[posLargada]=true;
        return dfsBuscaCiclo(posibleRecorrido, posLargada, posLargada, visitados, 0);
    }

    private boolean dfsBuscaCiclo(Grafo<String> g, int posActual, int posLargada,
                                  boolean[] inPath, int depth) {
        Vertice<String> verticeActual = g.vetice(posActual);
        ListaGenerica<Arista<String>> ady = g.listaDeAdyacentes(verticeActual);

        if (ady != null) {
            ady.comenzar();
            while (!ady.fin()) {
                Arista<String> ar = ady.proximo();
                Vertice<String> vecino = ar.verticeDestino();
                int posVecino = vecino.getPosicion();

                // si encontramos la largada y ya avanzamos al menos 1 arista -> ciclo valido
                if (posVecino == posLargada && depth >= 1) {
                    return true;
                }

                // si no está en el camino actual, lo exploramos
                if (!inPath[posVecino]) {
                    inPath[posVecino] = true;
                    if (dfsBuscaCiclo(g, posVecino, posLargada, inPath, depth + 1)) {
                        return true;
                    }
                    // backtrack: lo sacamos del camino para probar otras rutas
                    inPath[posVecino] = false;
                }
                // si está en el camino pero no es la largada, no lo volvemos a usar (evita repetir vertices)
            }
        }
        return false;
    }

    private int buscarCalle(Grafo<String> posibleRecorrido, String largada) {
        int posicion=-1;
        for (int i = 0; i < posibleRecorrido.listaDeVertices().tamanio(); i++) {
            if(posibleRecorrido.vetice(i).dato().equals(largada)){
                posicion=i;
            }
        }
        return posicion;
    }

}
