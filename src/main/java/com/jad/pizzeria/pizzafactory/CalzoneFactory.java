package com.jad.pizzeria.pizzafactory;

import com.jad.pizzeria.pizza.AbstractPizza;
import com.jad.pizzeria.pizza.Calzone;

class CalzoneFactory extends PizzaFactory {
    @Override
    public AbstractPizza make() {
        return new Calzone();
    }
}
