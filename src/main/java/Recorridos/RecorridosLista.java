package Recorridos;

import EstructurasTP1.ListaEnlazadaGenerica;
import EstructurasTP1.ListaGenerica;

import java.util.ArrayList;

public class RecorridosLista {


    //antes de llamar a este metodo se asume que ya se ejecuto lista.comenzar();
    public void recorrerListaRecursion(ListaGenerica<String> lista,ArrayList<String> arreglo) {
        if(!lista.fin()){
            arreglo.add(lista.proximo());
            recorrerListaRecursion(lista,arreglo);
        }
    }

    //recordar que el proximo() lo que hace es devolver el dato actual y moverse al siguiente

    public void recorrerListaEnlazada(ListaEnlazadaGenerica<String> lista){
        lista.comenzar();
        while(!lista.fin()){
            System.out.println(lista.proximo());
        }
    }


}
