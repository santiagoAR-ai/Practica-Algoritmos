package Practica;

import EstructurasTP1.Arboles.ArbolGeneral;
import EstructurasTP1.ListaGenerica;

public class Ejercicio2Parcial {

    public void contarDescendientes(ArbolGeneral<String> arbolGenealogico){
        if(!arbolGenealogico.esVacio()){
            int cantidadHijos = arbolGenealogico.getHijos().tamanio();
            System.out.println(arbolGenealogico.getDato() + " (" + cantidadHijos + ")");
            ListaGenerica<ArbolGeneral<String>> hijos = arbolGenealogico.getHijos();
            hijos.comenzar();
            while (!hijos.fin()) {
                contarDescendientes(hijos.proximo());
            }
        }
    }

}
