package com.burgerfactory.strategy;

public class BicentenarioStrategy implements DescuentoStrategy{
    private static final double DESCUENTO = 0.12;

    @Override
    public double aplicarDescuento(double precio) {
        double resultado = precio * (1 - DESCUENTO);
        return Math.round(resultado * 100.0) / 100.0;
    }
}
