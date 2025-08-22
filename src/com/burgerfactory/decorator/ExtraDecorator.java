package com.burgerfactory.decorator;

import java.util.Objects;

public abstract class ExtraDecorator implements ComponenteBurger {
    protected final ComponenteBurger base;

    protected ExtraDecorator(ComponenteBurger base) {
        this.base = Objects.requireNonNull(base, "base");
    }

    @Override
    public double getPrecio() {
        return base.getPrecio();
    }

    @Override
    public String getDescripcion() {
        return base.getDescripcion();
    }

    protected static double redondearPrecio(double precio) {
        return Math.round(precio * 100.0) / 100.0;
    }
}
