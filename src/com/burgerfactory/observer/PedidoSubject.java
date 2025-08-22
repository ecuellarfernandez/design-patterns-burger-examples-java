package com.burgerfactory.observer;

public interface PedidoSubject {
    void suscribir(PedidoObserver observer);
    void desuscribir(PedidoObserver observer);
    void notificar(Pedido pedido);
}
