package model;

import java.util.ArrayList;
import java.util.List;

public class Pig extends Animal {
    public Pig(String id, String name, int ageMonths, double weightKg, int health, boolean male) {
        super(id, name, ageMonths, weightKg, health, male);
    }
    public Pig(String name, int ageMonths, double weightKg, int health, boolean male) {
        super(name, ageMonths, weightKg, health, male);
    }

    @Override
    public String getType() { return "Pig"; }

    @Override
    public String sound() { return "Heo: Ut itt~"; }

    @Override
    public List<Product> produceDaily() {
        return new ArrayList<>(); // Heo không cho sản phẩm hàng ngày
    }

    // Giết mổ -> tạo thịt
    public Meat slaughter(double meatPricePerKg) {
        double yield = 0.45; // tỷ lệ thịt ~45% khối lượng
        double kg = this.weightKg * yield;
        return new Meat(kg, meatPricePerKg);
    }
}
