public class Nodo<T> {
    T dato;
    Nodo<T> izquierdo;
    Nodo<T> derecho;

    public Nodo(T dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }

    public T getDato() { return dato; }
    public Nodo<T> getIzquierdo() { return izquierdo; }
    public Nodo<T> getDerecho() { return derecho; }
}