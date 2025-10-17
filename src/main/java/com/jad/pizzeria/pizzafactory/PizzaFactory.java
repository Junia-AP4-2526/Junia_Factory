package com.jad.pizzeria.pizzafactory;

import com.jad.pizzeria.pizza.AbstractPizza;

import java.util.ArrayList;
import java.util.List;

public class PizzaFactory {

    private final String pizzaMade;
    private List<PizzaFactory> pizzaFactories = new ArrayList<>();

    public PizzaFactory() {
        this("");
    }

    protected PizzaFactory(final String pizzaMade) {
        this.pizzaMade = pizzaMade;
    }

    public void addPizzaFactory(PizzaFactory pizzaFactory) {
        this.pizzaFactories.add(pizzaFactory);
    }

    public AbstractPizza make(String pizzaName) {
        for (PizzaFactory pizzaFactory : this.pizzaFactories) {
            if (pizzaFactory.isThisPizzaMade(pizzaName)) return pizzaFactory.make();
        }
        return null;
    }

    private boolean isThisPizzaMade(String pizzaMade) {
        return (this.pizzaMade.equals(pizzaMade));
    }

    protected AbstractPizza make() {
        return null;
    }

    public List<String> getMenu() {
        List<String> menu = new ArrayList<>();
        for (PizzaFactory pizzaFactory : this.pizzaFactories) {
            menu.add(pizzaFactory.pizzaMade);
        }
        return menu;
    }
}
