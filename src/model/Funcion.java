package model;

public class Funcion {
    private Pelicula pelicula;
    private String horario;
    private int capacidad;
    private int asientosOcupados=0;

    public Funcion(Pelicula pelicula, String horario, int capacidad) {
        this.pelicula = pelicula;
        this.horario = horario;
        this.capacidad = capacidad;
        this.asientosOcupados=0;
    }
    public boolean hayEspacio(){
        return asientosOcupados < capacidad;
    }
    public int reservarAsiento(){
        asientosOcupados++;
        return asientosOcupados; //Retorna el numero de asientos asignado
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public String getHorario() {
        return horario;
    }

    public int getAsientosDisponibles() {
        return capacidad - asientosOcupados;
    }
}
