package model;

import io.*;


public class Egg extends Product {
    public Egg(String id, double count, double unitPrice) {
        super(id, "Trung", "Qua", count, unitPrice);
    }
    public Egg(double count, double unitPrice) {
        this(IdGenerator.nextProductId(), count, unitPrice);
    }
    @Override
    public String getType() { return "Egg"; }
}
