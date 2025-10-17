package com.jad.pizzeria.pizzafactory;

import com.jad.pizzeria.pizza.AbstractPizza;
import com.jad.pizzeria.pizza.Calzone;

public class CalzoneFactory extends PizzaFactory {
    public CalzoneFactory() {
        super("Calzone");
    }

    @Override
    public AbstractPizza make() {
        return new Calzone();
    }
}
