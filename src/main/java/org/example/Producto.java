package org.example;

import java.io.IOException;

public class Producto {

    private Integer id;
    private static Integer contador = 1;
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.id = contador++;
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarProducto () {

        try {
            if (precio < 0) {
                throw new IllegalArgumentException("El precio no puede ser negativo. Producto id: " + id);
            }

            System.out.println("Id: " + id + " - Nombre: " + nombre + " - Precio: " + precio + "€");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public static Integer getContador() {
        return contador;
    }

    public static void setContador(Integer contador) {
        Producto.contador = contador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
