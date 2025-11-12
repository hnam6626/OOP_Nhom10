package model;

import io.*;
import java.util.ArrayList;
import java.util.List;

public abstract class Animal extends Entity implements Feedable, Productive {
    protected int ageMonths;     // tuổi (tháng)
    protected double weightKg;   // cân nặng
    protected int health;        // 0..100
    protected boolean male;      // true=đực, false=cái
    public static int COUNT = 0;

    public Animal(String id, String name, int ageMonths, double weightKg, int health, boolean male) {
        super(id, name);
        this.ageMonths = Math.max(0, ageMonths);
        this.weightKg  = Math.max(0, weightKg);
        this.health    = Math.min(100, Math.max(0, health));
        this.male      = male;
        COUNT++;
    }

    public Animal(String name, int ageMonths, double weightKg, int health, boolean male) {
        this(IdGenerator.nextAnimalId(), name, ageMonths, weightKg, health, male);
    }

    public String getName() { return name; }
    public int getAgeMonths() { return ageMonths; }
    public double getWeightKg() { return weightKg; }
    public int getHealth() { return health; }
    public boolean isMale() { return male; }

    public void setAgeMonths(int m) { this.ageMonths = Math.max(0, m); }
    public void setWeightKg(double w) { this.weightKg = Math.max(0, w); }
    public void setHealth(int h) { this.health = Math.min(100, Math.max(0, h)); }
    public void setMale(boolean male) { this.male = male; }

    // Mặc định: cho ăn -> tăng cân và sức khỏe một chút
    @Override
    public void feed(double kg) {
        if (kg <= 0) return;
        this.weightKg += kg * 0.05; // hấp thụ ~5%
        this.health = Math.min(100, this.health + (int)Math.round(kg));
    }

    // Sản phẩm hằng ngày (mặc định: không có)
    @Override
    public List<Product> produceDaily() {
        return new ArrayList<>();
    }

    public abstract String getType();
    public abstract String sound();

    public String toCSV() {
        return String.join("|", getType(), id, name,
                String.valueOf(ageMonths),
                String.valueOf(weightKg),
                String.valueOf(health),
                String.valueOf(male));
    }

    @Override
    public String toString() {
        return String.format("%s - %s (id=%s, %d thang, %.1f kg, suc khoe=%d, %s)",
                getType(), name, id, ageMonths, weightKg, health, male ? "duc" : "cai");
    }
}
