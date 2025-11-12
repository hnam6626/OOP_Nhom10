package model;

import io.*;


public class Milk extends Product {
    public Milk(String id, double liters, double unitPrice) {
        super(id, "Sua", "L", liters, unitPrice);
    }
    public Milk(double liters, double unitPrice) {
        this(IdGenerator.nextProductId(), liters, unitPrice);
    }
    @Override
    public String getType() { return "Milk"; }
}
