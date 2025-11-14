package Practica;

import EstructurasTP1.Arboles.ArbolBinarioDeBusqueda;

public class Ejercicio3parcial {

    public void imprimirEstudiantes(ArbolBinarioDeBusqueda<Estudiante> estudiantes){
        if(!estudiantes.esVacio()){
            imprimirEstudiantes(estudiantes.getHijoDerecho());
            System.out.println("Nombre: "+estudiantes.getDato().getNombre()+
                    "Apellido: "+estudiantes.getDato().getApellido()+
            "DNI: "+estudiantes.getDato().getDNI());
            imprimirEstudiantes(estudiantes.getHijoIzquierdo());
        }
    }
}
