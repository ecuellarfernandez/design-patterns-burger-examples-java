package com.burgerfactory.observer;

import com.burgerfactory.decorator.ComponenteBurger;

import java.time.LocalDateTime;
import java.util.Objects;

public class Pedido {
    private final int id;
    private final ComponenteBurger burger;
    private final double total;
    private final LocalDateTime fecha;

    public Pedido(int id, ComponenteBurger burger) {
        this.id = id;
        this.burger = Objects.requireNonNull(burger, "La hamburguesa no puede ser nula");
        this.total = Math.round(burger.getPrecio() * 100.0) / 100.0;
        this.fecha = LocalDateTime.now();
    }

    public int getId() { return id; }
    public ComponenteBurger getBurger() { return burger; }
    public double getTotal() { return total; }
    public LocalDateTime getFecha() { return fecha; }

    @Override
    public String toString() {
        return "Pedido #" + id + " - total $" + total + " (" + fecha + ")";
    }
}