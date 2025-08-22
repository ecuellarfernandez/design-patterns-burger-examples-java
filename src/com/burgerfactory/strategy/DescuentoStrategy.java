package com.burgerfactory.strategy;

@FunctionalInterface
public interface DescuentoStrategy {
    double aplicarDescuento(double precio);
}
