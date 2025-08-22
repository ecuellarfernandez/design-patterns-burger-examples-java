package com.burgerfactory.observer;

import com.burgerfactory.decorator.ComponenteBurger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class GestorPedidos implements PedidoSubject {
    private final List<PedidoObserver> observers = new ArrayList<>();
    private final AtomicInteger secuencia = new AtomicInteger(1);

    @Override
    public void suscribir(PedidoObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void desuscribir(PedidoObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notificar(Pedido pedido) {
        for (PedidoObserver o : observers) {
            o.actualizar(pedido);
        }
    }

    public Pedido crearPedido(ComponenteBurger burger) {
        Pedido pedido = new Pedido(secuencia.getAndIncrement(), burger);
        notificar(pedido);
        return pedido;
    }
}