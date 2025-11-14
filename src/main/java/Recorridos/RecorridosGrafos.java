package Recorridos;

import EstructurasTP1.ColaGenerica;
import EstructurasTP1.ListaGenerica;
import Grafos.interfaces.Arista;
import Grafos.interfaces.Grafo;
import Grafos.interfaces.Vertice;

public class RecorridosGrafos<T> {

    public void recorridosDFS(Grafo<String> grafo){
        if(!grafo.esVacio()){
            int cantVertices= grafo.listaDeVertices().tamanio();
            boolean[] visitados=new boolean[cantVertices];
            ListaGenerica<Vertice<String>> vertices= grafo.listaDeVertices();
            vertices.comenzar();
            while(!vertices.fin()){
                Vertice<String> siguiente= vertices.proximo();
                if(!visitados[siguiente.getPosicion()]){
                    dfs(grafo,siguiente,visitados);
                }
            }
            // este es un metodo en el caso de que no me den un camino a elegir o partir desde algun punto
            // lo que hace es empezar desde el primer elemento e ir siguiendo desde ahi
        }

    }

    private void dfs(Grafo<String> grafo, Vertice<String> siguiente, boolean[] visitados) {
        visitados[siguiente.getPosicion()]=true;

        // operacion cualquiera, puede ser mostrar o incluir un dato en alguna lista en la posicion actual

        ListaGenerica<Arista<String>> ady= grafo.listaDeAdyacentes(siguiente);
        while(!ady.fin()){
            Arista<String> arista= ady.proximo();
            Vertice<String> vecino= arista.verticeDestino();

            if(!visitados[vecino.getPosicion()]){
                dfs(grafo,vecino,visitados);
                //en el caso de que pide verificar si se visito x lugar se marca aca ya sea con algun booleano o usando un if
                // si se pide devolver alguna lista con algun camino en especifico , se comprueba si llego a dicho camino revisando la lista
                //sino esta se elimina el camino el ultimo elemento
                // tambien puede darse el caso de que haya que modificar varias cosas que ocurran
                //al usar dfs se recorre en profundidad como en un arbol por lo que primero vamos bien hasta el fondo
                //y luego de eso realizamos las operaciones que nos pidan
            }
            //el rol de visitados impide repetir caminos por los que ya fuimos, sino no terminaria mas el bucle
            //todas las operaciones que se quieran hacer se hacen despues del dfs(grafo,vecino,visitados);
            //debido a la naturaleza del recorrido
        }
    }


    public void bfsGeneral(Grafo<String> grafo) {
        boolean[] visitados = new boolean[grafo.listaDeVertices().tamanio()];

        for (int i = 0; i < visitados.length; i++) {
            if (!visitados[i]) {
                bfsDesde(grafo, i, visitados);
            }
        }
    }

    private void bfsDesde(Grafo<String> grafo, int origen, boolean[] visitados) {
        ColaGenerica<Vertice<String>> cola = new ColaGenerica<>();
        Vertice<String> verticeInicial = grafo.vetice(origen);

        visitados[origen] = true;
        cola.encolar(verticeInicial);

        while (!cola.esVacia()) {
            Vertice<String> actual = cola.desencolar();
            // 🟩 (1) --- ACCIÓN AL VISITAR EL VÉRTICE ---
            // Acá va todo lo que quieras hacer al procesar el nodo:
            // - Mostrar el vértice
            // - Agregarlo a una lista
            // - Marcarlo visualmente (pintar, etc.)
            // - Acumular valores
            System.out.println(actual.dato());
            // -------------------------------------------
            ListaGenerica<Arista<String>> ady = grafo.listaDeAdyacentes(actual);
            ady.comenzar();

            while (!ady.fin()) {
                Arista<String> arista = ady.proximo();
                Vertice<String> vecino = arista.verticeDestino();
                int posVecino = vecino.getPosicion();
                // 🟨 (2) --- ACCIÓN AL VERIFICAR UN VECINO ---
                // Acá podés hacer algo con la arista o el vecino ANTES de encolarlo.
                // Por ejemplo:
                // - Mostrar la conexión actual
                // - Comprobar condiciones para decidir si encolar o no
                System.out.println("Revisando vecino: " + vecino.dato());
                // --------------------------------------------------

                if (!visitados[posVecino]) {
                    visitados[posVecino] = true;
                    cola.encolar(vecino);
                    // 🟦 (3) --- ACCIÓN AL ENCOLAR ---
                    // Ideal si querés registrar qué vértices quedan pendientes,
                    // marcar en un grafo visual, o guardar el orden de descubrimiento.
                    System.out.println("Encolando: " + vecino.dato());
                    // --------------------------------
                }
            }
            // 🟥 (4) --- ACCIÓN AL FINALIZAR UN NIVEL ---
            // No siempre se usa, pero podés medir o marcar la frontera
            // entre niveles (por ejemplo, para calcular distancia mínima).
            // Podrías controlar con el tamaño actual de la cola.
        }
    }



    public void bfs(Grafo<String> grafo, int origen) {
        boolean[] visitados = new boolean[grafo.listaDeVertices().tamanio()];

        ColaGenerica<Vertice<String>> cola = new ColaGenerica<>();
        Vertice<String> verticeInicial = grafo.vetice(origen);

        visitados[origen] = true;
        cola.encolar(verticeInicial);

        while (!cola.esVacia()) {
            Vertice<String> actual = cola.desencolar();
            System.out.println(actual.dato()); // acción con el vértice visitado

            ListaGenerica<Arista<String>> ady = grafo.listaDeAdyacentes(actual);
            ady.comenzar();

            while (!ady.fin()) {
                Arista<String> arista = ady.proximo();
                Vertice<String> vecino = arista.verticeDestino();
                int posVecino = vecino.getPosicion();

                if (!visitados[posVecino]) {
                    visitados[posVecino] = true;
                    cola.encolar(vecino);
                    //accion que se quiera realizar con los vecinos, como guardar el camino o demas
                }
            }
        }
    }

    private void recorrerbfs(Grafo<T> grafo, int posActual, boolean[] visitados){
        visitados[posActual]=true;
        Vertice<T> v =grafo.vetice(posActual);
        ColaGenerica<Vertice<T>> cola= new ColaGenerica<>();
        cola.encolar(v);
        while(!cola.esVacia()){
            Vertice<T> actual= cola.desencolar();
            System.out.println(actual.dato());
            ListaGenerica<Arista<T>> ady= grafo.listaDeAdyacentes(actual);
            ady.comenzar();
            while(!ady.fin()){
                Arista<T> arista= ady.proximo();
                Vertice<T> vecino= arista.verticeDestino();
                int posVecino= vecino.getPosicion();
                if(!visitados[posVecino]){
                    visitados[posVecino]=true;
                    cola.encolar(vecino);
                }
            }
        }
    }


}
