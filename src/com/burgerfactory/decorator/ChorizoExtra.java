package com.burgerfactory.decorator;

public class ChorizoExtra extends ExtraDecorator{
    private static final double PRECIO_EXTRA = 0.69;

    public ChorizoExtra(ComponenteBurger base) {
        super(base);
    }

    @Override
    public double getPrecio() {
        double precioConExtra = base.getPrecio() + PRECIO_EXTRA;
        return redondearPrecio(precioConExtra);
    }

    @Override
    public String getDescripcion() {
        return base.getDescripcion() + ", con chorizo extra por " + PRECIO_EXTRA + "€";
    }
}
