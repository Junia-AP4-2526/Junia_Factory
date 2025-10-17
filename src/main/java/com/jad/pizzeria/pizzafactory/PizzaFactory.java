package com.jad.pizzeria.pizzafactory;

import com.jad.pizzeria.pizza.AbstractPizza;

public abstract class PizzaFactory {
    public static PizzaFactory calzoneFactory = new CalzoneFactory();
    public static PizzaFactory margheritaFactory = new MargheritaFactory();
    public static PizzaFactory neapolitanFactory = new NeapolitanFactory();

    public abstract AbstractPizza make();
}
