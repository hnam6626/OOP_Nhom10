package model;

import io.*;


public class Meat extends Product {
    public Meat(String id, double kg, double unitPrice) {
        super(id, "Thit", "kg", kg, unitPrice);
    }
    public Meat(double kg, double unitPrice) {
        this(IdGenerator.nextProductId(), kg, unitPrice);
    }
    @Override
    public String getType() { return "Meat"; }
}
