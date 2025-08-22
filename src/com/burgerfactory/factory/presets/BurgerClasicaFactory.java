package com.burgerfactory.factory.presets;
import com.burgerfactory.domain.Burger;
import com.burgerfactory.factory.BurgerFactory;

import java.util.List;

public enum BurgerClasicaFactory implements BurgerFactory {
    INSTANCE;

    @Override
    public Burger createBurger() {
        return new Burger.Builder()
                .pan("Pan Clásico")
                .carne("Carne de Res")
                .ingredientes(List.of("Lechuga", "Tomate", "Cebolla"))
                .salsas(List.of("Ketchup", "Mostaza"))
                .precio(5.99)
                .build();
    }
}
