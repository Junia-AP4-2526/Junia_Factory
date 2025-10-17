package com.jad.pizzeria.pizzafactory;

import com.jad.pizzeria.pizza.AbstractPizza;
import com.jad.pizzeria.pizza.Neapolitan;

public class NeapolitanFactory extends PizzaFactory {
    @Override
    public AbstractPizza make() {
        return new Neapolitan(true);
    }
}
