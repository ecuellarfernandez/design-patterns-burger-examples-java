package com.burgerfactory.domain;
import com.burgerfactory.decorator.ComponenteBurger;
import com.burgerfactory.strategy.DescuentoStrategy;

import java.util.List;
import java.util.Objects;

public class Burger implements ComponenteBurger {
    private final String pan;
    private final String carne;
    private final List<String> ingredientes;
    private final List<String> salsas;
    private final double precio;

    private Burger(Builder builder){
        this.pan = builder.pan;
        this.carne = builder.carne;
        this.ingredientes = List.copyOf(builder.ingredientes);
        this.precio = builder.precio;
        this.salsas = List.copyOf(builder.salsas);
    }

    public double calcularPrecioConDescuento(DescuentoStrategy strategy){
        Objects.requireNonNull(strategy);
        return strategy.aplicarDescuento(this.precio);
    }

    @Override
    public String toString() {
        return "Burger{" +
                "pan='" + pan + '\'' +
                ", carne='" + carne + '\'' +
                ", ingredientes=" + ingredientes +
                ", salsas=" + salsas +
                ", precio=" + precio +
                '}';
    }

    @Override
    public String getDescripcion() {
        return "Burger con pan " + pan + ", carne " + carne + ", ingredientes " + ingredientes +
                ", salsas " + salsas + ", precio " + precio;
    }

    @Override
    public double getPrecio() {
        return precio;
    }

    // Getters
    public String getPan() { return pan; }
    public String getCarne() { return carne; }
    public List<String> getIngredientes() { return ingredientes; }
    public List<String> getSalsas() { return salsas; }
    public double getPrecioRaw() { return precio; }

    public static class Builder{
        private String pan;
        private String carne;
        private List<String> ingredientes;
        private double precio;
        private List<String> salsas;

        public Burger.Builder pan(String pan){
            this.pan = pan;
            return this;
        }

        public Burger.Builder carne(String carne){
            this.carne = carne;
            return this;
        }

        public Burger.Builder ingredientes(List<String> ingredientes){
            this.ingredientes = Objects.requireNonNull(ingredientes);
            return this;
        }

        public Burger.Builder precio(double precio){
            this.precio = precio;
            return this;
        }

        public Burger.Builder salsas(List<String> salsas){
            this.salsas = Objects.requireNonNull(salsas);
            return this;
        }

        public Burger build(){
            if(pan == null || pan.isBlank()) throw new IllegalArgumentException("El pan es obligatorio");
            if(carne == null || carne.isBlank()) throw new IllegalArgumentException("La carne es obligatoria");
            if(ingredientes == null || ingredientes.isEmpty()) throw new IllegalArgumentException("El ingredientes es obligatorio");
            if(precio <= 0) throw new IllegalArgumentException("El precio debe ser mayor que cero");
            if(salsas == null || salsas.isEmpty()) throw new IllegalArgumentException("Las salsas son opcionales pero no pueden estar vacías");
            return new Burger(this);
        }
    }
}
