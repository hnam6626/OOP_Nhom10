package io;

import model.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Storage {
    private static final String SEP = "\\|";
    private static final String SEP_WRITE = "|";

    public static void saveAnimals(List<Animal> animals, String file) {
        List<String> lines = new ArrayList<>();
        for (Animal a : animals) lines.add(a.toCSV());
        writeAll(file, lines);
    }

    public static void saveProducts(List<Product> products, String file) {
        List<String> lines = new ArrayList<>();
        for (Product p : products) lines.add(p.toCSV());
        writeAll(file, lines);
    }

    private static void writeAll(String file, List<String> lines) {
        try {
            Files.write(Paths.get(file), lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    public static List<Animal> loadAnimals(String file) {
        List<Animal> res = new ArrayList<>();
        List<String> lines = readAll(file);
        for (String ln : lines) {
            if (ln.trim().isEmpty()) continue;
            String[] p = ln.split(SEP);
            if (p.length < 7) continue;
            String type = p[0];
            String id = p[1];
            String name = p[2];
            int age = parseInt(p[3], 0);
            double weight = parseDouble(p[4], 0);
            int health = parseInt(p[5], 50);
            boolean male = Boolean.parseBoolean(p[6]);

            Animal a = null;
            switch (type) {
                case "Cow":
                    a = new Cow(id, name, age, weight, health, male); break;
                case "Chicken":
                    a = new Chicken(id, name, age, weight, health, male); break;
                case "Pig":
                    a = new Pig(id, name, age, weight, health, male); break;
                default:
                    break;
            }
            if (a != null) res.add(a);
        }
        return res;
    }

    public static List<Product> loadProducts(String file) {
        List<Product> res = new ArrayList<>();
        List<String> lines = readAll(file);
        for (String ln : lines) {
            if (ln.trim().isEmpty()) continue;
            String[] p = ln.split(SEP);
            if (p.length < 6) continue;
            String type = p[0];
            String id = p[1];
            String name = p[2]; // không dùng vì subclasses đặt tên sẵn
            String unit = p[3];
            double qty = parseDouble(p[4], 0);
            double price = parseDouble(p[5], 0);
            Product pr = null;
            switch (type) {
                case "Milk": pr = new Milk(id, qty, price); break;
                case "Egg":  pr = new Egg(id, qty, price);  break;
                case "Meat": pr = new Meat(id, qty, price); break;
                default: break;
            }
            if (pr != null) res.add(pr);
        }
        return res;
    }

    private static List<String> readAll(String file) {
        try {
            Path path = Paths.get(file);
            if (!Files.exists(path)) return new ArrayList<>();
            return Files.readAllLines(path);
        } catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private static int parseInt(String s, int d) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return d; }
    }
    private static double parseDouble(String s, double d) {
        try { return Double.parseDouble(s.trim()); } catch (Exception e) { return d; }
    }
}
