package org.example.infrastructure;

import org.example.domain.interfaces.MetodoPago;

public class Transferencia implements MetodoPago {

    @Override
    public boolean procesarPago(double cantidad) {

        System.out.println("Pago con Transferencia aceptado, cantidad de: " + cantidad);

        return true;
    }

}
