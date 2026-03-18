package org.example.infrastructure;

import org.example.domain.interfaces.MetodoPago;

public class Tarjeta implements MetodoPago {
    @Override
    public boolean procesarPago(double cantidad) {

        System.out.println("Pago con Tarjeta aceptado, cantidad de: " + cantidad);

        return true;
    }
}
