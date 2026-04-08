import java.util.Comparator;
import java.util.*;

//clase nodo para el arbol
class Nodo<T> {
    T dato;
    Nodo<T> izq, der;

    Nodo(T d) {
        dato = d;
    }
}

public class BST<T> implements Arbol<T> {

    Nodo<T> raiz;
    Comparator<T> comp;
    int comparaciones = 0;

    public BST(Comparator<T> comp) {
        this.comp = comp;
    }

    @Override
    public void insertar(T dato) {
        raiz = insertarRec(raiz, dato);
    }

    private Nodo<T> insertarRec(Nodo<T> nodo, T dato) {
        if (nodo == null) return new Nodo<>(dato);

        comparaciones++;
        if (comp.compare(dato, nodo.dato) < 0)
            nodo.izq = insertarRec(nodo.izq, dato);
        else
            nodo.der = insertarRec(nodo.der, dato);

        return nodo;
    }

    public T buscarObjeto(T dato) {
        return buscarObjetoRec(raiz, dato);
    }

    private T buscarObjetoRec(Nodo<T> nodo, T dato) {
        if (nodo == null) return null;

        int c = comp.compare(dato, nodo.dato);

        if (c == 0) return nodo.dato;
        if (c < 0) return buscarObjetoRec(nodo.izq, dato);
        return buscarObjetoRec(nodo.der, dato);
    }

    @Override
    public boolean buscar(T dato) {
        return buscarRec(raiz, dato);
    }

    private boolean buscarRec(Nodo<T> nodo, T dato) {
        if (nodo == null) return false;

        comparaciones++;
        int c = comp.compare(dato, nodo.dato);

        if (c == 0) return true;
        if (c < 0) return buscarRec(nodo.izq, dato);
        return buscarRec(nodo.der, dato);
    }




    @Override
    public int altura() {
        if (raiz == null) return -1;

        Queue<Nodo<T>> queue = new LinkedList<>();
        queue.add(raiz);

        int altura = -1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            altura++;

            for (int i = 0; i < size; i++) {
                Nodo<T> actual = queue.poll();

                if (actual.izq != null) queue.add(actual.izq);
                if (actual.der != null) queue.add(actual.der);
            }
        }

        return altura;
    }

    public void eliminar(T dato) {
        raiz = eliminarRec(raiz, dato);
    }

    private Nodo<T> encontrarMin(Nodo<T> nodo) {
        while (nodo.izq != null) {
            nodo = nodo.izq;
        }
        return nodo;
    }

    private Nodo<T> eliminarRec(Nodo<T> nodo, T dato) {
        if (nodo == null)
            return null;

        comparaciones++;
        int c = comp.compare(dato, nodo.dato);

        if (c < 0) {
            nodo.izq = eliminarRec(nodo.izq, dato);
        } else if (c > 0) {
            nodo.der = eliminarRec(nodo.der, dato);
        } else {
            //sin hijos
            if (nodo.izq == null && nodo.der == null) {
                return null;
            }

            //un hijo
            if (nodo.izq == null) return nodo.der;
            if (nodo.der == null) return nodo.izq;

            //dos hijos
            Nodo<T> sucesor = encontrarMin(nodo.der);
            nodo.dato = sucesor.dato;
            nodo.der = eliminarRec(nodo.der, sucesor.dato);
        }

        return nodo;
    }

    @Override
    public int getComparaciones() {
        return comparaciones;
    }

    @Override
    public void resetMetricas() {
        comparaciones = 0;
    }
}