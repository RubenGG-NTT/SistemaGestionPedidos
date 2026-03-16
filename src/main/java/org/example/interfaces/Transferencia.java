package org.example.interfaces;

public class Transferencia implements MetodoPago{

    @Override
    public boolean procesarPago(double cantidad) {

        System.out.println("Pago con Transferencia aceptado, cantidad de: " + cantidad);

        return true;
    }

}
