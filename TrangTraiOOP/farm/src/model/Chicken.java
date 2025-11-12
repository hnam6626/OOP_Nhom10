package model;

import java.util.ArrayList;
import java.util.List;

public class Chicken extends Animal {
    public Chicken(String id, String name, int ageMonths, double weightKg, int health, boolean male) {
        super(id, name, ageMonths, weightKg, health, male);
    }
    public Chicken(String name, int ageMonths, double weightKg, int health, boolean male) {
        super(name, ageMonths, weightKg, health, male);
    }

    @Override
    public String getType() { return "Chicken"; }

    @Override
    public String sound() { return "Ga: Cuc ta cuc tac!"; }

    @Override
    public List<Product> produceDaily() {
        List<Product> res = new ArrayList<>();
        if (!male && health >= 40) {
            double eggs = (health >= 80) ? 2 : 1; // 1-2 trứng/ngày
            res.add(new Egg(eggs, 3500)); // 3.5k VND/quả
        }
        return res;
    }
}
