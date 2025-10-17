package com.jad.pizzeria.pizzafactory;

import com.jad.pizzeria.pizza.AbstractPizza;
import com.jad.pizzeria.pizza.Margherita;

public class MargheritaFactory extends PizzaFactory {
    public MargheritaFactory() {
        super("Margherita");
    }

    @Override
    public AbstractPizza make() {
        return new Margherita(true);
    }
}
