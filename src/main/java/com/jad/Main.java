package com.jad;

import com.jad.pizzeria.pizza.AbstractPizza;
import com.jad.pizzeria.pizzafactory.MargheritaFactory;

public class Main {
    public static void main(String[] args) {
        Human human = new Human();

        AbstractPizza pizza = human.fetchPizza(new MargheritaFactory());
        human.eat(pizza);
    }
}