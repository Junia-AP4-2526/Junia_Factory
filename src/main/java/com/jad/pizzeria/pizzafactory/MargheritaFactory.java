package com.jad.pizzeria.pizzafactory;

import com.jad.pizzeria.pizza.AbstractPizza;
import com.jad.pizzeria.pizza.Margherita;

class MargheritaFactory extends PizzaFactory {
    @Override
    public AbstractPizza make() {
        return new Margherita(true);
    }
}
