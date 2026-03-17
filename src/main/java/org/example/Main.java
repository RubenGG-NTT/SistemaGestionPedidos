package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Pedido pedidos = new Pedido();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== Sistema de Gestión de Pedido ===");
            System.out.println("1. Mostrar todos los productos");
            System.out.println("2. Añadir nuevo producto");
            System.out.println("3. Precio total del pedido");
            System.out.println("4. Realizar pago");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer


            switch (opcion) {
                case 1:
                    pedidos.mostrarProductos();
                    break;
                case 2:
                    pedidos.anadirProducto(scanner);
                    break;

                case 3:
                    pedidos.totalPedido();
                    break;
                case 4:
                    pedidos.realizarPago(scanner);
                    break;
                case 5:
                    System.out.println("Gracias por usar el sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida, por favor intente de nuevo.");
            }
        } while (opcion != 5);


        scanner.close();
    }
}