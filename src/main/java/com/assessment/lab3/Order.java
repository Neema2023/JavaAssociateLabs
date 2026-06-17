package com.assessment.lab3.model;

public class Order {

    public enum Type {
        BUY, SELL
    }

    private final String id;
    private final Type type;
    private final int quantity;

    public Order(String id, Type type, int quantity) {
        this.id = id;
        this.type = type;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public Type getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }
}