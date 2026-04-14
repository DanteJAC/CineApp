package model;

public class Pelicula {
    private String titulo;
    private int duracion;

    public Pelicula(String titulo, int duracion) {
        this.titulo = titulo;
        this.duracion = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return String.format("Pelicula: %s (%d min)", titulo, duracion);
    }
}
