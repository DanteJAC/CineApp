package service;

import model.Cliente;
import model.Funcion;
import model.Pelicula;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CineService {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Funcion> funciones = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public CineService(){
        //Datos iniciales de prueba
        funciones.add(new Funcion(new Pelicula("Batman", 175), "18:00", 5));
        funciones.add(new Funcion(new Pelicula("Inception", 148), "21:00", 2));
    }


}
