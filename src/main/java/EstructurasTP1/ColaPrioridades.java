package EstructurasTP1;

public interface ColaPrioridades<T> {

    boolean esVacia();

    void eliminar();

    boolean agregar(T elem);

    void tope();
}
