package com.burgerfactory.app;

import com.burgerfactory.decorator.ChorizoExtra;
import com.burgerfactory.decorator.ComponenteBurger;
import com.burgerfactory.decorator.PepinilloExtra;
import com.burgerfactory.domain.Burger;
import com.burgerfactory.factory.BurgerFactory;
import com.burgerfactory.factory.presets.BurgerClasicaFactory;
import com.burgerfactory.factory.presets.BurgerDobleQuesoFactory;
import com.burgerfactory.factory.presets.BurgerVeganaFactory;
import com.burgerfactory.strategy.BicentenarioStrategy;
import com.burgerfactory.strategy.PorTutoStrategy;
import com.burgerfactory.observer.CocinaObserver;
import com.burgerfactory.observer.GestorPedidos;

import java.util.List;

public class Main {
    public static void main(String [] args){
//     La cadena de comida rápida com.burgerfactory.app.Burger Factory quiere una aplicación para administrar la preparación de sus hamburguesas de forma flexible y
//     escalable.

    // El sistema debe permitir:
    //      1.Construir hamburguesas personalizadas paso a paso (tipo de pan, carne, ingredientes, salsas)

        System.out.println("=== Sistema de Gestión de Hamburguesas ===");
            Burger burger = new Burger.Builder()
                    .pan("Integral")
                    .carne("Pollo")
                    .ingredientes(List.of("Lechuga", "Tomate", "Cebolla"))
                    .salsas(List.of("Mostaza", "Ketchup"))
                    .precio(8.50)
                    .build();
            System.out.println("Hamburguesa personalizada creada: " + burger);

            Burger burger1 = new Burger.Builder()
                    .pan("Pan de Ajo")
                    .carne("Carne de Res")
                    .ingredientes(List.of("Lechuga", "Tomate", "Cebolla", "Pepinillos"))
                    .salsas(List.of("Ketchup", "Mostaza", "Mayonesa"))
                    .precio(10.00)
                    .build();
            System.out.println("Hamburguesa personalizada creada: " + burger1);
        System.out.println("------------------------------------------");

    //      2.Crear hamburguesas predefinidas (Clásica, Doble Queso, Vegana) sin especificar los detalles manualmente
        System.out.println("=== Creación de Hamburguesitas Predefinida ===");
            BurgerFactory burgerFactory = BurgerClasicaFactory.INSTANCE;
            Burger burgerFabricada = burgerFactory.createBurger();
            System.out.println("Hamburguesa clásica creada: " + burgerFabricada);

            BurgerFactory burgerFactory1 = BurgerDobleQuesoFactory.INSTANCE;
            Burger burgerFabricada1 = burgerFactory1.createBurger();
            System.out.println("Hamburguesa Doble Queso creada: " + burgerFabricada1);

            BurgerFactory burgerFactory2 = BurgerVeganaFactory.INSTANCE;
            Burger burgerFabricada2 = burgerFactory2.createBurger();
            System.out.println("Hamburguesa Vegana creada: " + burgerFabricada2);

        System.out.println("------------------------------------------");

    //      3.Aplicar descuentos o cálculos de precio según promociones o días especiales

        System.out.println("=== Calcular precio con Descuento ===");
            double precioConDescuento = burger.calcularPrecioConDescuento(new BicentenarioStrategy());
            System.out.println("Precio original: $" + burger.getPrecio());
            System.out.println("Precio con descuento del 12%: $" + precioConDescuento);

            double precioConDescuento1 = burger1.calcularPrecioConDescuento(new PorTutoStrategy());
            System.out.println("Precio original: $" + burger1.getPrecio());
            System.out.println("Precio con descuento del 24%: $" + precioConDescuento1);
        System.out.println("------------------------------------------");

    //      4.Agregar ingredientes extra (bacon, doble queso, jalapeños) de manera dinámica sin modificar la clase base
        System.out.println("=== Agregar Ingredientes Extra ===");
            Burger burgerBase = new Burger.Builder()
                    .pan("Pancito Viena")
                    .carne("Carne de Res")
                    .ingredientes(List.of("Lechuga", "Tomate", "Cebolla"))
                    .salsas(List.of("Ketchup", "Mostaza"))
                    .precio(9.50)
                    .build();

        ComponenteBurger burgerConExtras = new ChorizoExtra(new ChorizoExtra(new PepinilloExtra(burgerBase)));
        System.out.println("Hamburguesa con extras: " + burgerConExtras.getDescripcion());
        System.out.println("Precio con extras: $" + burgerConExtras.getPrecio());

        // Descuento aplicado al precio con extras:
        double totalConBicentenario = new BicentenarioStrategy().aplicarDescuento(burgerConExtras.getPrecio());
        System.out.println("Precio con extras + Bicentenario: $" + totalConBicentenario);

    //      5.Notificar a la cocina cuando se agregue un nuevo pedido
        System.out.println("=== Notificación de nuevo pedido (Observer) ===");
        GestorPedidos gestor = new GestorPedidos();
        gestor.suscribir(new CocinaObserver());

        // Crear un pedido con la hamburguesa decorada
        gestor.crearPedido(burgerConExtras);
        gestor.crearPedido(burgerBase);

    // Requerimientos
    // Debe existir una clase base Hamburguesa con atributos:
    //      - Pan
    //      - Carne
    //      - Ingredientes
    //      - Precio

    // Usar Builder para la construcción paso a paso.
    // Usar Factory Method para hamburguesas prediseñadas.
    // Usar Strategy para definir distintos cálculos de precio final.
    // Usar Decorator para añadir ingredientes extra.
    // Usar Observer para simular que la cocina recibe la notificación de un nuevo pedido.

    // Mostrar un ejemplo de uso en un main() donde:
    //      Se cree una hamburguesa personalizada.
    //      Se cree una hamburguesa predefinida.
    //      Se le agreguen extras usando Decorator.
    //      Se aplique una estrategia de precio.
    //      Se notifique a la cocina.


    }
}
