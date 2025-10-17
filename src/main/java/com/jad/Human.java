package com.jad;

import com.jad.pizzeria.pizza.AbstractPizza;
import com.jad.pizzeria.pizzafactory.PizzaFactory;

public class Human {
    public void eat(AbstractPizza pizza) {
        System.out.println("Je mange une " + pizza.getName());
    }

    public AbstractPizza fetchPizza(PizzaFactory pizzeria, String pizzaName) {
        return pizzeria.make(pizzaName);
    }
}
