package ui;

import manager.*;
import io.*;
import model.*;
import java.util.*;

public class ConsoleMenu {
    private final Scanner sc = new Scanner(System.in);
    private final AnimalManager animalManager = new AnimalManager();
    private final ProductManager productManager = new ProductManager();
    private final String ANIMAL_FILE = "animals.csv";
    private final String PRODUCT_FILE = "products.csv";

    public void start() {
        // Tai du lieu neu co
        animalManager.clear();
        productManager.clear();
        animalManager.getInternalList().addAll(Storage.loadAnimals(ANIMAL_FILE));
        productManager.getInternalList().addAll(Storage.loadProducts(PRODUCT_FILE));
        IdGenerator.bootstrap(animalManager.getInternalList(), productManager.getInternalList());

        while (true) {
            System.out.println("\n==== TRANG TRAI CHAN NUOI ====");
            System.out.println("1. Quan ly vat nuoi");
            System.out.println("2. Cho an toan dan");
            System.out.println("3. Thu hoach san pham hang ngay");
            System.out.println("4. Giet mo heo");
            System.out.println("5. Quan ly san pham");
            System.out.println("6. Luu du lieu ra file");
            System.out.println("7. Doc du lieu tu file");
            System.out.println("8. Them du lieu mau nhanh");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": menuAnimals(); break;
                case "2": feedAllMenu(); break;
                case "3": harvestMenu(); break;
                case "4": slaughterMenu(); break;
                case "5": menuProducts(); break;
                case "6": saveAll(); break;
                case "7": loadAll(); break;
                case "8": animalManager.addSampleData(); pause(); break;
                case "0": System.out.println("Tam biet!"); return;
                default: System.out.println("Lua chon khong hop le!");
            }
        }
    }

    private void menuAnimals() {
        while (true) {
            System.out.println("\n-- VAT NUOI --");
            System.out.println("1. Them");
            System.out.println("2. Sua");
            System.out.println("3. Xoa");
            System.out.println("4. Tim kiem theo ten");
            System.out.println("5. Liet ke tat ca");
            System.out.println("6. Thong ke");
            System.out.println("7. Cho an mot con");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1": addAnimal(); break;
                case "2": updateAnimal(); break;
                case "3": deleteAnimal(); break;
                case "4": searchAnimal(); break;
                case "5": listAnimals(); break;
                case "6": statsAnimals(); break;
                case "7": feedOneAnimal(); break;
                case "0": return;
                default: System.out.println("Khong hop le!");
            }
        }
    }

    private void addAnimal() {
        System.out.println("Chon loai: 1.Bo  2.Ga  3.Heo");
        String t = sc.nextLine().trim();
        String name = prompt("Ten: ");
        int age = readInt("Tuoi (thang): ", 0, 600);
        double weight = readDouble("Can nang (kg): ", 0, 2000);
        int health = readInt("Suc khoe (0-100): ", 0, 100);
        boolean male = readBool("Gioi tinh (m/f): ");

        Animal a = null;
        if ("1".equals(t)) a = new Cow(name, age, weight, health, male);
        else if ("2".equals(t)) a = new Chicken(name, age, weight, health, male);
        else if ("3".equals(t)) a = new Pig(name, age, weight, health, male);

        if (a != null) {
            animalManager.add(a);
            System.out.println("Da them: " + a);
        } else {
            System.out.println("Loai khong hop le!");
        }
        pause();
    }

    private void updateAnimal() {
        String id = prompt("Nhap ID vat nuoi can sua: ");
        Animal a = animalManager.findById(id);
        if (a == null) { System.out.println("Khong tim thay!"); pause(); return; }

        String newName = prompt("Ten moi (bo trong neu giu nguyen): ");
        Integer newAge = readIntOpt("Tuoi moi (thang, Enter bo qua): ");
        Double newWeight = readDoubleOpt("Can nang moi (kg, Enter bo qua): ");
        Integer newHealth = readIntOpt("Suc khoe moi (0-100, Enter bo qua): ");
        Boolean newMale = readBoolOpt("Gioi tinh moi (m/f, Enter bo qua): ");

        animalManager.update(id, newName.isEmpty() ? null : newName, newAge, newWeight, newHealth, newMale);
        System.out.println("Sau khi sua: " + animalManager.findById(id));
        pause();
    }

    private void deleteAnimal() {
        String id = prompt("Nhap ID can xoa: ");
        System.out.println(animalManager.removeById(id) ? "Da xoa." : "Khong tim thay.");
        pause();
    }

    private void searchAnimal() {
        String kw = prompt("Tu khoa ten: ");
        boolean approx = readYesNo("Tim gan dung (y/n)? ");
        List<Animal> rs = animalManager.searchByName(kw, approx);
        if (rs.isEmpty()) System.out.println("Khong co ket qua.");
        else rs.forEach(System.out::println);
        pause();
    }

    private void listAnimals() {
        List<Animal> list = animalManager.listAll();
        if (list.isEmpty()) System.out.println("Danh sach trong.");
        else list.forEach(System.out::println);
        pause();
    }

    private void statsAnimals() {
        System.out.println("Dem theo loai:");
        animalManager.countByType().forEach((k,v) -> System.out.println(" - " + k + ": " + v));
        System.out.println("Trung binh can nang theo loai:");
        animalManager.avgWeightByType().forEach((k,v) -> System.out.printf(" - %s: %.1f kg%n", k, v));
        System.out.printf("Tong so ca the: %d (static COUNT=%d)%n", animalManager.listAll().size(), Animal.COUNT);
        pause();
    }

    private void feedOneAnimal() {
        String id = prompt("ID vat nuoi: ");
        Animal a = animalManager.findById(id);
        if (a == null) { System.out.println("Khong tim thay!"); pause(); return; }
        double kg = readDouble("Khoi luong thuc an (kg): ", 0, 100);
        a.feed(kg);
        System.out.println("Sau khi cho an: " + a);
        pause();
    }

    private void feedAllMenu() {
        double kg = readDouble("Khoi luong thuc an moi con (kg, mac dinh 1, Enter de dung 1): ", -1, 100);
        if (kg <= 0) animalManager.feedAll();
        else animalManager.feedAll(kg);
        System.out.println("Da cho an toan dan.");
        pause();
    }

    private void harvestMenu() {
        List<Product> daily = animalManager.harvestDaily();
        if (daily.isEmpty()) System.out.println("Hom nay khong co san pham.");
        else {
            productManager.addAll(daily);
            System.out.println("San pham thu hoach:");
            daily.forEach(System.out::println);
        }
        pause();
    }

    private void slaughterMenu() {
        String id = prompt("ID heo can giet mo: ");
        double price = readDouble("Gia thit (VND/kg): ", 0, 1_000_000);
        Meat m = animalManager.slaughterPig(id, price);
        if (m == null) {
            System.out.println("Khong tim thay heo hop le.");
        } else {
            productManager.add(m);
            animalManager.removeById(id);
            System.out.println("Da tao san pham: " + m + " va xoa heo khoi dan.");
        }
        pause();
    }

    private void menuProducts() {
        while (true) {
            System.out.println("\n-- SAN PHAM --");
            System.out.println("1. Liet ke");
            System.out.println("2. Tim kiem theo ten");
            System.out.println("3. Xoa theo ID");
            System.out.println("4. Thong ke tong gia tri");
            System.out.println("0. Quay lai");
            System.out.print("Chon: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1":
                    List<Product> list = productManager.listAll();
                    if (list.isEmpty()) System.out.println("Chua co san pham.");
                    else list.forEach(System.out::println);
                    pause();
                    break;
                case "2":
                    String kw = prompt("Tu khoa: ");
                    boolean approx = readYesNo("Tim gan dung (y/n)? ");
                    List<Product> rs = productManager.searchByName(kw, approx);
                    if (rs.isEmpty()) System.out.println("Khong co ket qua.");
                    else rs.forEach(System.out::println);
                    pause();
                    break;
                case "3":
                    String id = prompt("ID san pham: ");
                    System.out.println(productManager.removeById(id) ? "Da xoa." : "Khong tim thay.");
                    pause();
                    break;
                case "4":
                    System.out.println("Dem theo loai:");
                    productManager.countByType().forEach((k,v) -> System.out.println(" - " + k + ": " + v));
                    System.out.printf("Tong gia tri: %.0f VND (static COUNT=%d)%n",
                            productManager.totalRevenue(), Product.COUNT);
                    pause();
                    break;
                case "0": return;
                default: System.out.println("Khong hop le!");
            }
        }
    }

    private void saveAll() {
        Storage.saveAnimals(animalManager.getInternalList(), ANIMAL_FILE);
        Storage.saveProducts(productManager.getInternalList(), PRODUCT_FILE);
        System.out.println("Da luu vao " + ANIMAL_FILE + " va " + PRODUCT_FILE);
        pause();
    }

    private void loadAll() {
        animalManager.clear();
        productManager.clear();
        animalManager.getInternalList().addAll(Storage.loadAnimals(ANIMAL_FILE));
        productManager.getInternalList().addAll(Storage.loadProducts(PRODUCT_FILE));
        IdGenerator.bootstrap(animalManager.getInternalList(), productManager.getInternalList());
        System.out.println("Da doc du lieu tu file.");
        pause();
    }

    // ===== Helpers nhap lieu =====
    private String prompt(String msg) { System.out.print(msg); return sc.nextLine(); }

    private int readInt(String msg, int min, int max) {
        while (true) {
            try {
                System.out.print(msg);
                String s = sc.nextLine().trim();
                return Math.min(max, Math.max(min, Integer.parseInt(s)));
            } catch (Exception e) { System.out.println("Gia tri khong hop le!"); }
        }
    }

    private Integer readIntOpt(String msg) {
        System.out.print(msg);
        String s = sc.nextLine().trim();
        if (s.isEmpty()) return null;
        try { return Integer.parseInt(s); } catch (Exception e) { return null; }
    }

    private double readDouble(String msg, double min, double max) {
        while (true) {
            try {
                System.out.print(msg);
                String s = sc.nextLine().trim();
                if (s.isEmpty()) return min > 0 ? min : 1.0;
                double x = Double.parseDouble(s);
                return Math.min(max, Math.max(min, x));
            } catch (Exception e) { System.out.println("Gia tri khong hop le!"); }
        }
    }

    private Double readDoubleOpt(String msg) {
        System.out.print(msg);
        String s = sc.nextLine().trim();
        if (s.isEmpty()) return null;
        try { return Double.parseDouble(s); } catch (Exception e) { return null; }
    }

    private boolean readBool(String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("m") || s.equals("male") || s.equals("d")) return true;
            if (s.equals("f") || s.equals("female") || s.equals("c")) return false;
            System.out.println("Nhap m/f!");
        }
    }

    private Boolean readBoolOpt(String msg) {
        System.out.print(msg);
        String s = sc.nextLine().trim().toLowerCase();
        if (s.isEmpty()) return null;
        if (s.equals("m") || s.equals("male") || s.equals("d")) return true;
        if (s.equals("f") || s.equals("female") || s.equals("c")) return false;
        return null;
    }

    private boolean readYesNo(String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("y") || s.equals("yes")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Nhap y/n!");
        }
    }

    private void pause() {
        System.out.print("Nhan Enter de tiep tuc...");
        sc.nextLine();
    }
}
