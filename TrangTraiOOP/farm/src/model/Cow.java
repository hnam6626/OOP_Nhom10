package model;

import java.util.ArrayList;
import java.util.List;

public class Cow extends Animal {
    public Cow(String id, String name, int ageMonths, double weightKg, int health, boolean male) {
        super(id, name, ageMonths, weightKg, health, male);
    }
    public Cow(String name, int ageMonths, double weightKg, int health, boolean male) {
        super(name, ageMonths, weightKg, health, male);
    }

    @Override
    public String getType() { return "Cow"; }

    @Override
    public String sound() { return "Bo: Moo~"; }

    @Override
    public List<Product> produceDaily() {
        List<Product> res = new ArrayList<>();
        if (!male && health >= 50) {
            double liters = (health >= 80) ? 5.0 : (health >= 65 ? 3.5 : 2.0);
            res.add(new Milk(liters, 18000)); // 18k VND/L (có thể sửa trong menu)
        }
        return res;
    }
}
