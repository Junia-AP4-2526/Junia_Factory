package com.jad.pizzeria.pizzafactory;

import com.jad.pizzeria.pizza.AbstractPizza;
import com.jad.pizzeria.pizza.Pizzjad;

public class PizzjadFactory extends PizzaFactory {
    public PizzjadFactory() {
        super("Pizzjad");
    }

    @Override
    public AbstractPizza make() {
        return new Pizzjad();
    }
}
