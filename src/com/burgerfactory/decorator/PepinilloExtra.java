package com.burgerfactory.decorator;

public class PepinilloExtra extends ExtraDecorator {
    private static final double PRECIO_EXTRA = 0.49;

    public PepinilloExtra(ComponenteBurger base) {
        super(base);
    }

    @Override
    public double getPrecio() {
        double precioConExtra = base.getPrecio() + PRECIO_EXTRA;
        return redondearPrecio(precioConExtra);
    }

    @Override
    public String getDescripcion() {
        return base.getDescripcion() + ", con pepinillos extra por " + PRECIO_EXTRA + "€";
    }
}
