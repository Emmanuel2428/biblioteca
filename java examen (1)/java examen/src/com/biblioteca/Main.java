package main;

import servicio.Biblioteca;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nMenú Biblioteca");
            System.out.println("1. Inventario");
            System.out.println("2. Préstamo");
            System.out.println("3. Devolución");
            System.out.println("4. Multas");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    biblioteca.mostrarInventario();
                    break;
                case 2:
                    biblioteca.realizarPrestamo(scanner);
                    break;
                case 3:
                    biblioteca.realizarDevolucion(scanner);
                    break;
                case 4:
                    biblioteca.mostrarMultas(scanner);
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);

        scanner.close();
    }
}