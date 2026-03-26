public class ArbolBusqueda<T extends Comparable<T>> {

    private Nodo<T> raiz;
    private int size;

    public ArbolBusqueda() {
        this.raiz = null;
        this.size = 0;
    }

    public int size() {
        return size;
    }

    public void insertar(T dato) {
        raiz = insertar(raiz, dato);
        size++;
    }

    private Nodo<T> insertar(Nodo<T> nodo, T dato) {
        if (nodo == null) {
            return new Nodo<>(dato);
        }

        if (dato.compareTo(nodo.dato) < 0) {
            nodo.izquierdo = insertar(nodo.izquierdo, dato);
        } else if (dato.compareTo(nodo.dato) > 0) {
            nodo.derecho = insertar(nodo.derecho, dato);
        }

        return nodo;
    }

    public boolean buscar(T dato) {
        return buscar(raiz, dato);
    }

    private boolean buscar(Nodo<T> nodo, T dato) {
        if (nodo == null) {
            return false;
        }

        if (dato.compareTo(nodo.dato) == 0) {
            return true;
        } else if (dato.compareTo(nodo.dato) < 0) {
            return buscar(nodo.izquierdo, dato);
        } else {
            return buscar(nodo.derecho, dato);
        }
    }

    public T minimo() {
        if (raiz == null) return null;
        Nodo<T> actual = raiz;
        while (actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual.dato;
    }

    public T maximo() {
        if (raiz == null) return null;
        Nodo<T> actual = raiz;
        while (actual.derecho != null) {
            actual = actual.derecho;
        }
        return actual.dato;
    }

    public boolean eliminar(T dato) {
        if (!buscar(dato)) {
            return false;
        }
        raiz = eliminar(raiz, dato);
        size--;
        return true;
    }

    private Nodo<T> eliminar(Nodo<T> nodo, T dato) {
        if (nodo == null) return null;

        if (dato.compareTo(nodo.dato) < 0) {
            nodo.izquierdo = eliminar(nodo.izquierdo, dato);
        } else if (dato.compareTo(nodo.dato) > 0) {
            nodo.derecho = eliminar(nodo.derecho, dato);
        } else {
            if (nodo.izquierdo == null && nodo.derecho == null) {
                return null;
            }
            if (nodo.izquierdo == null) {
                return nodo.derecho;
            }
            if (nodo.derecho == null) {
                return nodo.izquierdo;
            }

            Nodo<T> sucesor = nodo.derecho;
            while (sucesor.izquierdo != null) {
                sucesor = sucesor.izquierdo;
            }
            nodo.dato = sucesor.dato;
            nodo.derecho = eliminar(nodo.derecho, sucesor.dato);
        }

        return nodo;
    }

    public void recorridoInorden() {
        System.out.print("Recorrido Inorden: ");
        recorridoInorden(raiz);
        System.out.println();
    }

    private void recorridoInorden(Nodo<T> nodo) {
        if (nodo != null) {
            recorridoInorden(nodo.izquierdo);
            System.out.print(nodo.dato + " ");
            recorridoInorden(nodo.derecho);
        }
    }
}