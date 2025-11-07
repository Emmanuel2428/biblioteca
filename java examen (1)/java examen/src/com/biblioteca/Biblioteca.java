package servicio;

import modelo.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {
    private ArrayList<MaterialBibliografico> inventario;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Prestamo> prestamos;

    public Biblioteca() {
        this.inventario = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamos = new ArrayList<>();
        // Inicializar con algunos datos de ejemplo
        inventario.add(new Libro(1, "El Quijote", "Cervantes", "123456"));
        inventario.add(new Libro(2, "1984", "Orwell", "789012"));
        inventario.add(new Libro(3, "Asi habló Zaratustra", "Nietzsche", "9780140441185"));
        inventario.add(new Libro(4, "Más allá del bien y del mal", "Nietzsche", "9788420676623"));
        inventario.add(new Libro(5, "Los crímenes de la calle Morgue", "Poe", "9789588956145"));
        inventario.add(new Libro(6, "Fahrenheit_451", "Bradbury", "9789584287120"));
        inventario.add(new Libro(7, "El_hombre_de_tiza", "Tudor", "9789506444709"));
        inventario.add(new Libro(8, "Un mundo feliz", "Huxley", "789012456258"));
        inventario.add(new Libro(9, "El_mito_de_Sísifo", "Camus", "9788420674209"));
        inventario.add(new Libro(10, "El_arte_de_la_guerra", "Tzu", "9789584234957"));
        usuarios.add(new Usuario(1000856825, "Jonhnny Alexander Narvaez"));
        usuarios.add(new Usuario(1021669432, "Emmanuel Leonardo Luna"));
        usuarios.add(new Usuario(1118166456, "Sergio David Peralta"));
    }

    public void mostrarInventario() {
        System.out.println("Inventario de Material Bibliográfico:");
        for (MaterialBibliografico mat : inventario) {
            System.out.println(mat);
        }
    }

    public void realizarPrestamo(Scanner scanner) {
        System.out.print("Ingrese ID del usuario: ");
        int idUsuario = scanner.nextInt();
        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.print("Ingrese ID del material: ");
        int idMaterial = scanner.nextInt();
        MaterialBibliografico material = buscarMaterial(idMaterial);
        if (material == null || !material.isDisponible()) {
            System.out.println("Material no encontrado o no disponible.");
            return;
        }

        Prestamo prestamo = new Prestamo(usuario, material);
        prestamos.add(prestamo);
        usuario.agregarPrestamo(prestamo);
        material.setDisponible(false);
        System.out.println("Préstamo realizado exitosamente.");
    }

    public void realizarDevolucion(Scanner scanner) {
        System.out.print("Ingrese ID del usuario: ");
        int idUsuario = scanner.nextInt();
        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.println("Préstamos pendientes del usuario:");
        for (Prestamo p : usuario.getPrestamos()) {
            if (p.getFechaDevolucionReal() == null) {
                System.out.println(p);
            }
        }

        System.out.print("Ingrese ID del material a devolver: ");
        int idMaterial = scanner.nextInt();
        for (Prestamo p : prestamos) {
            if (p.getUsuario().getId() == idUsuario && p.getMaterial().getId() == idMaterial && p.getFechaDevolucionReal() == null) {
                p.devolver();
                System.out.println("Devolución realizada. Multa: " + p.getMulta());
                return;
            }
        }
        System.out.println("Préstamo no encontrado.");
    }

    public void mostrarMultas (Scanner scanner) {
        System.out.print("Ingrese ID del usuario: ");
        int idUsuario = scanner.nextInt();

        Usuario usuario = buscarUsuario(idUsuario);
        if (usuario == null) {
            System.out.print ("Usuario no encontrado.");
            return;
        }
    
    System.out.println("Multas pendientes de: " + usuario.getNombre());
    boolean tieneMultas = false;

    for (Prestamo  p : usuario.getPrestamos()){
        if (p.getMulta()>0){
            tieneMultas = true;
        }
    }

    if (!tieneMultas){
        System.out.println("El usuario no tiene multas pendientes");
    }
}

    private Usuario buscarUsuario(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    private MaterialBibliografico buscarMaterial(int id) {
        for (MaterialBibliografico m : inventario) {
            if (m.getId() == id) return m;
        }
        return null;
    }
}
