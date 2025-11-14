package Practica;

import EstructurasTP1.ListaEnlazadaGenerica;
import EstructurasTP1.ListaGenerica;
import Grafos.implementaciones.vertices.VerticeImplMatrizAdy;
import Grafos.interfaces.Arista;
import Grafos.interfaces.Grafo;
import Grafos.interfaces.Vertice;

public class Ejercicio1parcial {
    //Se quiere encontrar un camino desde una ciudad origen hasta una ciudad destino,
    //teniendo en cuenta que debido a que tenemos amigos conocidos, queremos pasar sí o sí
    //por cierta una ciudad específica pasada como parámetro. Para cada ciudad se conoce el
    //nombre.
    public ListaGenerica<String> buscarCamino(Grafo<String> ciudades,
                                         String origen, String destino, String pasandoPor){
        ListaGenerica<String> lista = new ListaEnlazadaGenerica();

        int posorigen=BuscarPosicion(ciudades,origen);
        int posdestino=BuscarPosicion(ciudades,destino);
        int pospasandopor=BuscarPosicion(ciudades,pasandoPor);
        if(posorigen==-1 || posdestino==-1 || pospasandopor==-1){
            return lista;
        }
        int cantVertices = ciudades.listaDeVertices().tamanio();
        boolean[] visitados = new boolean[cantVertices];
        dfs(ciudades,posorigen,posdestino,pospasandopor,lista,visitados);
        return lista;
    }

    private void dfs(Grafo<String> ciudades, int posActual, int posDestino,
                     int posPasandoPor, ListaGenerica<String> lista, boolean[] visitados
                     ) {
        if (!visitados[posActual]) {
            visitados[posActual] = true; // parte del esqueleto

            lista.agregarFinal(ciudades.vetice(posActual).dato());// operacion en el nodo actual

            Vertice<String> verticeActual = ciudades.vetice(posActual);// parte del esqueleto
            ListaGenerica<Arista<String>> ady = ciudades.listaDeAdyacentes(verticeActual);// parte del esqueleto
            ady.comenzar();
            while(!ady.fin()){// parte del esqueleto
                Arista<String> arista = ady.proximo();// parte del esqueleto
                Vertice<String> vecino = arista.verticeDestino();// parte del esqueleto
                int posVecino = vecino.getPosicion();// parte del esqueleto
                if (!visitados[posVecino]) {// parte del esqueleto
                    dfs(ciudades, posVecino, posDestino, posPasandoPor, lista, visitados);// parte del esqueleto

                    // Después de la llamada recursiva:
                    // Si el destino NO está al final de la lista o no se pasó por la ciudad obligatoria, hago backtracking
                    boolean pasoPorCiudad = lista.incluye(ciudades.vetice(posPasandoPor).dato());
                    boolean terminoEnDestino = lista.elemento(lista.tamanio() - 1).equals(ciudades.vetice(posDestino).dato());

                    if (!(pasoPorCiudad && terminoEnDestino)) {
                        lista.eliminarEn(lista.tamanio() - 1);
                    } else {
                        // Encontramos un camino válido → cortamos exploración
                        break;
                    }
                }
            }
        }
    }


    private int BuscarPosicion(Grafo<String> ciudades, String localizacion){
        int posicion=-1;
        for (int i = 0; i < ciudades.listaDeVertices().tamanio(); i++) {
            if (ciudades.vetice(i).dato().equals(localizacion)) {
                posicion = i;
            }
        }
        return posicion;
    }


}
