package modelo;

import java.util.ArrayList;

public class Usuario {
    private int id;
    private String nombre;
    private ArrayList<Prestamo> prestamos;

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.prestamos = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public ArrayList<Prestamo> getPrestamos() { return prestamos; }

    public void agregarPrestamo(Prestamo prestamo) {
        prestamos.add(prestamo);
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Nombre: " + nombre;
    }
}