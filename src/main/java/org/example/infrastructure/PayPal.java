package org.example.infrastructure;

import org.example.domain.interfaces.MetodoPago;

public class PayPal  implements MetodoPago {

    @Override
    public boolean procesarPago(double cantidad) {

        System.out.println("Pago con PayPal aceptado, cantidad de: " + cantidad);

        return true;
    }

}
