package com.jad.pizzeria.pizza;

public abstract class AbstractPizza {
    private final String name;

    public String getName() {
        return this.name;
    }

    protected AbstractPizza(final String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "AbstractPizza{" +
                "name='" + getName() + '\'' +
                '}';
    }
}
