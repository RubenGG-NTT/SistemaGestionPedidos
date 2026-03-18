package org.example;

import org.example.domain.Producto;
import org.example.domain.exception.TotalInvalidoException;
import org.example.infrastructure.PayPal;
import org.example.infrastructure.Tarjeta;
import org.example.infrastructure.Transferencia;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Pedido {

    List<Producto> productos = new ArrayList<>();

    public void anadirProducto(Scanner scanner) {

        System.out.println("Introduce el nombre del producto: ");
        String nombre = scanner.nextLine();

        System.out.println("Introduce el precio del producto: ");
        double precio = Double.parseDouble(scanner.nextLine());

        try {

            Producto nuevoProducto = new Producto(nombre, precio);
            productos.add(nuevoProducto);
            System.out.println("Producto añadido correctamente.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    public void mostrarProductos() {

        if (productos.isEmpty()) {
            System.out.println("No hay productos a mostrar");
        } else {
            System.out.println("\n=== Lista de Productos ===");
            for (Producto p : productos) {
                p.mostrarProducto();
            }
        }
    }

    public double totalPedido() {

        double total = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();

        return Math.round(total * 100.0) / 100.0;

    }

    public void mostrarTotalPedido() {

        double total = totalPedido();

        System.out.println("El precio total del pedido es de: " + total);

    }

    public void realizarPago(Scanner scanner) throws TotalInvalidoException {

        double total = totalPedido();

        if (total == 0) {
            throw new TotalInvalidoException("El total del pedido es 0.");
        }

        int opcion;

        opcion = mostrarMenuPago(scanner);
        ejecutarPago(opcion, total);

    }

    private int mostrarMenuPago(Scanner scanner) {

        System.out.println("\n=== Realizar Pago ===");
        System.out.println("1. Tarjeta");
        System.out.println("2. PayPal");
        System.out.println("3. Transferencia");
        int opcion = scanner.nextInt();
        scanner.nextLine();

        return opcion;

    }

    private void ejecutarPago(int opcion, double total) {
        if (opcion == 1) {
            new Tarjeta().procesarPago(total);
        } else if (opcion == 2) {
            new PayPal().procesarPago(total);
        } else if (opcion == 3) {
            new Transferencia().procesarPago(total);
        } else {
            System.out.println("Opción no válida, inténtelo de nuevo.");
        }
    }

}