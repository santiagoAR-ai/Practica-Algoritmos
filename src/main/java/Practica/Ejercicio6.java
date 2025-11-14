package Practica;

import EstructurasTP1.ListaEnlazadaGenerica;
import EstructurasTP1.ListaGenerica;
import Grafos.implementaciones.vertices.VerticeImplMatrizAdy;
import Grafos.interfaces.Arista;
import Grafos.interfaces.Grafo;
import Grafos.interfaces.Vertice;
import EstructurasTP1.ColaGenerica;

public class Ejercicio6 {
    public ListaEnlazadaGenerica<String> aeropuertosAlternativos(Grafo<String> mapaAereo,
                                                                 String aeropuertoDestino) {

        ListaEnlazadaGenerica<String> lista = new ListaEnlazadaGenerica<>();

        // Validaciones iniciales
        if (mapaAereo.esVacio() ||
                !mapaAereo.listaDeVertices().incluye(new VerticeImplMatrizAdy<>(aeropuertoDestino))) {
            return lista;
        }

        int cantAeropuertos = mapaAereo.listaDeVertices().tamanio();
        int posAeropuertoDestino = localizarAeropuerto(mapaAereo, aeropuertoDestino, cantAeropuertos);

        if (posAeropuertoDestino == -1) {
            return lista;  // No existe el aeropuerto
        }

        // ✅ Usamos BFS por niveles
        // Elegís el nivel máximo que te interese (ej: 1 o 2)
        int nivelMax = 1;

        lista = aeropuertosPorNivel(mapaAereo, posAeropuertoDestino, nivelMax);

        return lista;
    }


    private int localizarAeropuerto(Grafo<String> mapaAereo, String aeropuertoDestino,int cantAeropuertos) {
        int pos=-1;
        for(int i=0; i< cantAeropuertos;i++){
            if(mapaAereo.listaDeVertices().elemento(i).dato().equals(aeropuertoDestino)){
                pos=i;
                break;
            }
        }
        return pos;
    }

    public ListaEnlazadaGenerica<String> aeropuertosPorNivel(Grafo<String> mapaAereo,
                                                     int posInicio,
                                                     int nivelMax) {

        boolean[] visitados = new boolean[mapaAereo.listaDeVertices().tamanio()];
        ListaEnlazadaGenerica<String> resultado = new ListaEnlazadaGenerica<>();

        ColaGenerica<Vertice<String>> colaVertices = new ColaGenerica<>();
        ColaGenerica<Integer> colaNiveles = new ColaGenerica<>();

        Vertice<String> inicial = mapaAereo.vetice(posInicio);

        visitados[posInicio] = true;
        colaVertices.encolar(inicial);
        colaNiveles.encolar(0);    // nivel inicial = 0

        while (!colaVertices.esVacia()) {

            Vertice<String> actual = colaVertices.desencolar();
            int nivelActual = colaNiveles.desencolar();

            // Si nos pasamos del nivel máximo → cortamos
            if (nivelActual > nivelMax) continue;

            // Agregamos si está dentro del rango permitido (no agregamos el de nivel 0)
            if (nivelActual > 0) {
                resultado.agregarFinal(actual.dato());
            }

            // Recorremos adyacentes
            ListaGenerica<Arista<String>> ady = mapaAereo.listaDeAdyacentes(actual);
            ady.comenzar();

            while (!ady.fin()) {
                Arista<String> ar = ady.proximo();
                Vertice<String> vecino = ar.verticeDestino();
                int posVecino = vecino.getPosicion();

                if (!visitados[posVecino]) {
                    visitados[posVecino] = true;
                    colaVertices.encolar(vecino);
                    colaNiveles.encolar(nivelActual + 1);
                }
            }
        }

        return resultado;
    }

}

