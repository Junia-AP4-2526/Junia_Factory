package com.jad;

import com.jad.pizzeria.pizzafactory.*;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Human human = new Human();
        PizzaFactory pizzeria = new PizzaFactory();
        pizzeria.addPizzaFactory(new PizzjadFactory());
        pizzeria.addPizzaFactory(new CalzoneFactory());
        pizzeria.addPizzaFactory(new NeapolitanFactory());
        pizzeria.addPizzaFactory(new MargheritaFactory());
        for (int i = 0; i < 30; i++) {
            human.eat(human.fetchPizza(pizzeria,
                                       pizzeria.getMenu().get(new Random().nextInt(pizzeria.getMenu().size()))));
        }
    }
}