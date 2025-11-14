package EstructurasTP1.Arboles;

public class ArbolBinario<T> {
    private T dato;
    private ArbolBinario<T> hijoIzquierdo;
    private ArbolBinario<T> hijoDerecho;


    public ArbolBinario() {
        super();
    }

    public ArbolBinario(T dato) {
        this.dato = dato;
    }

    /*
     * getters y setters
     *
     */
    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    /**
     * Preguntar antes de invocar si tieneHijoIzquierdo()
     * @return
     */
    public ArbolBinario<T> getHijoIzquierdo() {
        return this.hijoIzquierdo;
    }

    public ArbolBinario<T> getHijoDerecho() {
        return this.hijoDerecho;
    }

    public void agregarHijoIzquierdo(ArbolBinario<T> hijo) {
        this.hijoIzquierdo = hijo;
    }

    public void agregarHijoDerecho(ArbolBinario<T> hijo) {
        this.hijoDerecho = hijo;
    }

    public void eliminarHijoIzquierdo() {
        this.hijoIzquierdo = null;
    }

    public void eliminarHijoDerecho() {
        this.hijoDerecho = null;
    }

    public boolean esVacio() {
        return this.getDato() == null && !this.tieneHijoIzquierdo() && !this.tieneHijoDerecho();
    }

    public boolean esHoja() {
        return (!this.tieneHijoIzquierdo() && !this.tieneHijoDerecho());

    }

    @Override
    public String toString() {
        return this.getDato().toString();
    }


    public boolean tieneHijoIzquierdo() {
        return this.hijoIzquierdo!=null;
    }


    public boolean tieneHijoDerecho() {
        return this.hijoDerecho!=null;
    }

    public int contarHojas() {
        return buscarHojas(this);
    }

    public int buscarHojas(ArbolBinario<T> nodo){
        int cant=0;
        if(!nodo.esVacio()){
            cant=cant +  buscarHojas(nodo.getHijoIzquierdo());
            if(nodo.esHoja()){
                cant++;
            }
            cant=cant + buscarHojas(nodo.getHijoDerecho());
        }
        return cant;
    }

    public ArbolBinario<T> espejo() {
        ArbolBinario<T> espejo= new ArbolBinario<>();
        if(this.esVacio()){
            return null;
        }
        ArbolBinario<T> arbolEspejo = new ArbolBinario<T>(this.getDato());

        if (this.getHijoIzquierdo() != null) {
            arbolEspejo.agregarHijoDerecho(this.getHijoIzquierdo().espejo());
        }
        if (this.getHijoDerecho() != null) {
            arbolEspejo.agregarHijoIzquierdo(this.getHijoDerecho().espejo());
        }

        return espejo;
    }

    public void entreNiveles(int n, int m){
        if(!this.esVacio()){
            mostrarEntreNiveles(n,m,0);
        }
    }

    private void mostrarEntreNiveles(int n, int m, int i) {
        if(!this.esVacio()){
            if(i>=n && i<=m){
                System.out.println("En el nivel:"+ i +"esta el dato: "+getDato());
            }
            this.getHijoIzquierdo().mostrarEntreNiveles(n,m,i+1);
            this.getHijoDerecho().mostrarEntreNiveles(n,m,i+1);
        }
    }

}
