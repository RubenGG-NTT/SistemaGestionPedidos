package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Pedido {

    List<Producto> productos = new ArrayList<>();

    public Pedido() {
        Producto p1 = new Producto("Manzana", 2.5);
        Producto p2 = new Producto("Naranjas", 1.6);
        Producto p3 = new Producto("Sandía", 3.2);

        productos.add(p1);
        productos.add(p2);
        productos.add(p3);
    }

    public void mostrarProductos() {
        for (Producto p : productos) {
            p.mostrarProducto();
        }
    }

    public void anadirProducto(Scanner scanner) {

        System.out.println("Introduce el nombre del producto: ");
        String nombre = scanner.nextLine();

        System.out.println("Introduce el precio del producto: ");
        double precio = Double.parseDouble(scanner.nextLine());

        Producto nuevoProducto = new Producto(nombre, precio);
        productos.add(nuevoProducto);

        System.out.println("Producto añadido correctamente.");

    }

    public void totalPedido() {

        double total = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();

        total = Math.round(total * 100.0) / 100.0;

        System.out.println("El precio total del pedido es de: " + total);

    }
}