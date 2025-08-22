package com.burgerfactory.factory.presets;
import com.burgerfactory.domain.Burger;
import com.burgerfactory.factory.BurgerFactory;

import java.util.List;

public enum BurgerVeganaFactory implements BurgerFactory {
    INSTANCE;

    @Override
    public Burger createBurger() {
        return new Burger.Builder()
                .pan("Pan Integral")
                .carne("Carne Vegana")
                .ingredientes(List.of("Lechuga", "Tomate", "Aguacate", "Pepinillos"))
                .salsas(List.of("Salsa Vegana", "Mostaza"))
                .precio(6.49)
                .build();
    }
}
