package Recorridos;

import EstructurasTP1.Arboles.ArbolGeneral;
import EstructurasTP1.ColaGenerica;
import EstructurasTP1.ListaGenerica;

public class RecorridosArbolGeneral {

    public void preOrden(ArbolGeneral<String> arbol){
        if(!arbol.esVacio()){
            ListaGenerica<ArbolGeneral<String>> hijos= arbol.getHijos();
            recorrerArbolPreOrden(hijos);
        }
    }

    private void recorrerArbolPreOrden(ListaGenerica<ArbolGeneral<String>> hijos) {
        if(!hijos.fin()){
            hijos.comenzar();
            while(!hijos.fin()){
                ArbolGeneral<String> dato= hijos.proximo();

            }
        }
    }
    public void recorridoPorNiveles(ArbolGeneral<String> arbol) {
        ColaGenerica<ArbolGeneral<String>> cola = new ColaGenerica<>();
        cola.encolar(arbol);

        while (cola.tope() != null) {
            ArbolGeneral<String> nodo = cola.desencolar();
            //operacion

            ListaGenerica<ArbolGeneral<String>> hijos = nodo.getHijos();
            hijos.comenzar();
            while (!hijos.fin()) {
                cola.encolar(hijos.proximo());
            }
        }
    }


}
