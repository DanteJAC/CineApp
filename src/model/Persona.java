package model;

public abstract class Persona {

    private String nombre;


    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public String getnombre() {
        return nombre;
    }
}
