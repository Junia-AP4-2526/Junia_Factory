package com.jad.pizzeria.pizza;

public class Neapolitan extends AbstractPizza {
    private final boolean sliced;

    public Neapolitan(final boolean sliced) {
        super("Napolitaine");

        this.sliced = sliced;
    }
}
