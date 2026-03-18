package org.example.adapter;

import org.example.Pedido;
import org.example.domain.exception.TotalInvalidoException;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Pedido pedidos = new Pedido();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            opcion = mostrarMenu(scanner);
            ejecutarOpcion(opcion, pedidos, scanner);
        } while (opcion != 5);

        scanner.close();
    }

    private static int mostrarMenu(Scanner scanner) {
        System.out.println("\n=== Sistema de Gestión de Pedido ===");
        System.out.println("1. Añadir nuevo producto");
        System.out.println("2. Mostrar todos los productos");
        System.out.println("3. Precio total del pedido");
        System.out.println("4. Realizar pago");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");

        int opcion = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        return opcion;
    }

    private static void ejecutarOpcion(int opcion, Pedido pedidos, Scanner scanner) {

        switch (opcion) {
            case 1:
                pedidos.anadirProducto(scanner);
                break;
            case 2:
                pedidos.mostrarProductos();
                break;
            case 3:
                pedidos.mostrarTotalPedido();
                break;
            case 4:
                try {
                    pedidos.realizarPago(scanner);
                } catch (TotalInvalidoException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;
            case 5:
                System.out.println("Gracias por usar el sistema. ¡Hasta luego!");
                break;
            default:
                System.out.println("Opción no válida, por favor intente de nuevo.");
        }
    }
}