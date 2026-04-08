//Interfaz gen[erica
public interface Arbol<T> {
    void insertar(T dato);
    boolean buscar(T dato);
    int altura();
    int getComparaciones();
    void resetMetricas();
}