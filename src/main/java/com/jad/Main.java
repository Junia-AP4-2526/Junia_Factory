package com.jad;

import com.jad.pizzeria.pizza.AbstractPizza;
import com.jad.pizzeria.pizzafactory.PizzaFactory;

public class Main {
    public static void main(String[] args) {
        Human human = new Human();

        AbstractPizza pizza = human.fetchPizza(PizzaFactory.calzoneFactory);
        human.eat(pizza);
    }
}