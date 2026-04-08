import java.util.Comparator;

//Clase que nos permite definir los criterios de comparaci[on
public class Comparadores {

    static Comparator<Interseccion> porId =
            (a, b) -> Integer.compare(a.id, b.id);

    static Comparator<Interseccion> porCongestion =
            (a, b) -> Integer.compare(a.congestion, b.congestion);

    static Comparator<Interseccion> porTiempo =
            (a, b) -> Integer.compare(a.tiempo, b.tiempo);

    static Comparator<Interseccion> porRiesgo =
            (a, b) -> Integer.compare(a.riesgo, b.riesgo);
}