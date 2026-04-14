package model;

public class Entrada  {
    private Cliente cliente;
    private Funcion funcion;
    private int nroAsiento;

    public Entrada(Cliente cliente, Funcion funcion, int nroAsiento) {
        this.cliente = cliente;
        this.funcion = funcion;
        this.nroAsiento = nroAsiento;
    }

    public void mostrarResumen(){
        System.out.println("---- TICKET DE CINE ----");
        System.out.println("Cliente: " + cliente.getnombre());
        System.out.println("Pelicula: " + funcion.getPelicula().getTitulo());
        System.out.println("Horario: " + funcion.getHorario());
        System.out.println("Asiento: " + nroAsiento);
        System.out.println("-------------------------------");
    }
}
