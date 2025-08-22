package com.burgerfactory.strategy;

public class PorTutoStrategy implements DescuentoStrategy {
    public static final double DESCUENTO = 0.24;

    @Override
    public double aplicarDescuento(double precio) {
        double resultado = precio * (1 - DESCUENTO);
        return Math.round(resultado * 100.0) / 100.0;
    }
}
