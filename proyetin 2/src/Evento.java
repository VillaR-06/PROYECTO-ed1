import java.time.LocalDateTime;

public class Evento implements Comparable<Evento> {

    //atributos
    private String tipo; //los tipos de eventos accidente, congestion, emergencia
    private int prioridad;  //M[as alto el numero, mayor la prioridad
    private LocalDateTime tiempo; //nos permite guardar el momento para luego ordenar por tiempo o hacer analisis
    private String idInterseccion;

    //Constructor para crear los atributos
    public Evento(String tipo, int prioridad, LocalDateTime tiempo, String idInterseccion) {
        this.tipo = tipo;
        this.prioridad = prioridad;
        this.tiempo = tiempo;
        this.idInterseccion = idInterseccion;
    }

    //Getters para acceder a los valores
    public String getTipo() {
        return tipo;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public LocalDateTime getTiempo() {
        return tiempo;
    }

    public String getIdInterseccion() {
        return idInterseccion;
    }

    //Setter (para cambiar la prioridad)

    public void setPrioridad(int prioridad) {

        this.prioridad = prioridad;
    }

    //Comparacion por prioridad (para heap)
    @Override
    public int compareTo(Evento otro) {

        return Integer.compare(otro.prioridad, this.prioridad);
    }

    @Override
    public String toString() {
        return "Evento{" +
                "tipo='" + tipo + '\'' +
                ", prioridad=" + prioridad +
                ", tiempo=" + tiempo +
                ", interseccion='" + idInterseccion + '\'' +
                '}';
    }
}

