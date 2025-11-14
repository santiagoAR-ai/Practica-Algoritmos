package Practica;

import EstructurasTP1.Arboles.ArbolGeneral;
import EstructurasTP1.ColaGenerica;
import EstructurasTP1.ListaGenerica;

public class Ejercicio5parcial {

    public String generarFrase(ArbolGeneral<String> arbol) {
        if (arbol.esVacio()) {
            return null;
        }

        String frase = "";
        ColaGenerica<ArbolGeneral<String>> cola = new ColaGenerica<>();
        cola.encolar(arbol);

        while (!cola.tope().esVacio()) { // mientras haya elementos
            ArbolGeneral<String> nodo = cola.desencolar();
            String dato = nodo.getDato();

            if (!frase.isEmpty()) {
                frase += " ";
            }
            frase += dato;

            ListaGenerica<ArbolGeneral<String>> hijos = nodo.getHijos();
            hijos.comenzar();
            while (!hijos.fin()) {
                cola.encolar(hijos.proximo());
            }
        }

        return frase;
    }


}
