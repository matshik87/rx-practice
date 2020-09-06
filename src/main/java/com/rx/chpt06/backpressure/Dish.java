package com.rx.chpt06.backpressure;

public class Dish {
    private final byte[] oneKB = new byte[1_024];
    private final int id;

    public Dish(int id) {
        this.id = id;
        System.out.printf("Created: %d\n", id);
    }

    @Override
    public String toString() {
        return String.valueOf(id);
    }
}
