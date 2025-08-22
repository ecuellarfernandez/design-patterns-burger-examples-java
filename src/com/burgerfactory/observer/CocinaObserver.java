package com.burgerfactory.observer;

public class CocinaObserver implements PedidoObserver {
    @Override
    public void actualizar(Pedido pedido) {
        System.out.println("[Cocina] Nuevo pedido #" + pedido.getId()
                + " -> " + pedido.getBurger().getDescripcion()
                + " | Total: $" + pedido.getTotal());
    }
}