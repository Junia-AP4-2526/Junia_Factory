package com.jad.pizzeria.pizza;

public class Margherita extends AbstractPizza {
    private final boolean sliced;

    public Margherita(final boolean sliced) {
        super("Margaritaaa");
        this.sliced = sliced;
    }
}
