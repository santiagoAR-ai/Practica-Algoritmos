package Recorridos;

import EstructurasTP1.ColaGenerica;

public class RecorridosCola {

    // se asume que antes de usar este metodo se uso antes cola.comenzar()
    public void recursion(ColaGenerica<String> cola){
        if(!cola.fin()){
            System.out.println(cola.desencolar());
            recursion(cola);
        }
    }
    //desencolar si bien tiene la misma funcion que proximo()
    //proximo() no cumple con lo que seria la cola en si, trata al objeto como lista en vez de cola
    //en cambio  desencolar() si lo hace

}
