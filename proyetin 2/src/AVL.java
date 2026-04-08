import java.util.Comparator;

class NodoAVL<T> {
    T dato;
    NodoAVL<T> izq, der;
    int altura;

    NodoAVL(T d) {
        dato = d;
        altura = 1;
    }
}

public class AVL<T> implements Arbol<T> {

    NodoAVL<T> raiz;
    Comparator<T> comp;
    int comparaciones = 0;
    int rotaciones = 0;

    public AVL(Comparator<T> comp) {
        this.comp = comp;
    }

    private int altura(NodoAVL<T> n) {
        return n == null ? 0 : n.altura;
    }

    private int balance(NodoAVL<T> n) {
        return (n == null) ? 0 : altura(n.izq) - altura(n.der);
    }

    // Rotación derecha
    private NodoAVL<T> rotDer(NodoAVL<T> y) {
        if (y == null || y.izq == null) return y; //protección

        rotaciones++;

        NodoAVL<T> x = y.izq;
        NodoAVL<T> T2 = x.der;

        x.der = y;
        y.izq = T2;

        y.altura = 1 + Math.max(altura(y.izq), altura(y.der));
        x.altura = 1 + Math.max(altura(x.izq), altura(x.der));

        return x;
    }

    // Rotación izquierda
    private NodoAVL<T> rotIzq(NodoAVL<T> x) {
        if (x == null || x.der == null) return x; //protección

        rotaciones++;

        NodoAVL<T> y = x.der;
        NodoAVL<T> T2 = y.izq;

        y.izq = x;
        x.der = T2;

        x.altura = 1 + Math.max(altura(x.izq), altura(x.der));
        y.altura = 1 + Math.max(altura(y.izq), altura(y.der));

        return y;
    }

    @Override
    public void insertar(T dato) {
        raiz = insertarRec(raiz, dato);
    }

    private NodoAVL<T> insertarRec(NodoAVL<T> n, T dato) {
        if (n == null) return new NodoAVL<>(dato);

        comparaciones++;

        if (comp.compare(dato, n.dato) < 0)
            n.izq = insertarRec(n.izq, dato);
        else
            n.der = insertarRec(n.der, dato);

        // actualizar altura
        n.altura = 1 + Math.max(altura(n.izq), altura(n.der));

        int balance = balance(n);

        // CASOS AVL (con validaciones)
        // Izquierda - Izquierda
        if (balance > 1 && n.izq != null &&
                comp.compare(dato, n.izq.dato) < 0)
            return rotDer(n);

        // Derecha - Derecha
        if (balance < -1 && n.der != null &&
                comp.compare(dato, n.der.dato) > 0)
            return rotIzq(n);

        // Izquierda - Derecha
        if (balance > 1 && n.izq != null &&
                comp.compare(dato, n.izq.dato) > 0) {
            n.izq = rotIzq(n.izq);
            return rotDer(n);
        }

        // Derecha - Izquierda
        if (balance < -1 && n.der != null &&
                comp.compare(dato, n.der.dato) < 0) {
            n.der = rotDer(n.der);
            return rotIzq(n);
        }

        return n;
    }

    @Override
    public boolean buscar(T dato) {
        return buscarRec(raiz, dato);
    }

    private boolean buscarRec(NodoAVL<T> nodo, T dato) {
        if (nodo == null) return false;

        comparaciones++;

        int c = comp.compare(dato, nodo.dato);

        if (c == 0) return true;
        if (c < 0) return buscarRec(nodo.izq, dato);
        return buscarRec(nodo.der, dato);
    }

    public T buscarObjeto(T dato) {
        return buscarObjetoRec(raiz, dato);
    }

    private T buscarObjetoRec(NodoAVL<T> nodo, T dato) {
        if (nodo == null) return null;

        int c = comp.compare(dato, nodo.dato);

        if (c == 0) return nodo.dato;
        if (c < 0) return buscarObjetoRec(nodo.izq, dato);
        return buscarObjetoRec(nodo.der, dato);
    }

    @Override
    public int altura() {
        return altura(raiz);
    }

    @Override
    public int getComparaciones() {
        return comparaciones;
    }

    public int getRotaciones() {
        return rotaciones;
    }

    @Override
    public void resetMetricas() {
        comparaciones = 0;
        rotaciones = 0;
    }
}