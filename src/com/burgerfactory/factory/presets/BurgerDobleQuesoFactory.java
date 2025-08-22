package com.burgerfactory.factory.presets;

import com.burgerfactory.domain.Burger;
import com.burgerfactory.factory.BurgerFactory;

import java.util.List;

public enum BurgerDobleQuesoFactory implements BurgerFactory {
    INSTANCE;

    @Override
    public Burger createBurger() {
        return new Burger.Builder()
                .pan("Pan de Ajo")
                .carne("Carne de Res")
                .ingredientes(List.of("Queso Cheddar", "Queso Suizo"))
                .salsas(List.of("Salsa BBQ", "Mayonesa"))
                .precio(7.99)
                .build();
    }
}
