package manager;

import model.*;
import java.util.*;
import java.util.stream.Collectors;

public class AnimalManager {
    private final List<Animal> animals = new ArrayList<>();

    // Nhập n phần tử ban đầu (dành cho script/khởi tạo nhanh)
    public void addSampleData() {
        animals.add(new Cow("Bessie", 36, 450, 85, false));
        animals.add(new Chicken("Chíp", 8, 2.0, 70, false));
        animals.add(new Pig("peppa", 10, 90, 65, true));
    }

    public void add(Animal a) { if (a != null) animals.add(a); }

    public boolean removeById(String id) {
        return animals.removeIf(a -> a.getId().equalsIgnoreCase(id));
    }

    public Animal findById(String id) {
        for (Animal a : animals) if (a.getId().equalsIgnoreCase(id)) return a;
        return null;
    }

    // Overload tìm theo tên gần đúng (contains, không phân biệt hoa thường)
    public List<Animal> searchByName(String keyword) {
        return searchByName(keyword, true);
    }

    public List<Animal> searchByName(String keyword, boolean approximate) {
        if (keyword == null) return Collections.emptyList();
        String kw = keyword.trim().toLowerCase();
        return animals.stream().filter(a -> {
            String n = a.getName().toLowerCase();
            return approximate ? n.contains(kw) : n.equals(kw);
        }).collect(Collectors.toList());
    }

    public List<Animal> filterByType(String type) {
        return animals.stream()
                .filter(a -> a.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    public void update(String id, String newName, Integer newAge, Double newWeight, Integer newHealth, Boolean newMale) {
        Animal a = findById(id);
        if (a == null) return;
        if (newName != null && !newName.isEmpty()) a.setName(newName);
        if (newAge != null) a.setAgeMonths(newAge);
        if (newWeight != null) a.setWeightKg(newWeight);
        if (newHealth != null) a.setHealth(newHealth);
        if (newMale != null) a.setMale(newMale);
    }

    public List<Animal> listAll() { return new ArrayList<>(animals); }

    // Overload: cho ăn toàn đàn
    public void feedAll() { feedAll(1.0); } // mặc định 1 kg mỗi con

    public void feedAll(double kgPerAnimal) {
        for (Animal a : animals) a.feed(kgPerAnimal);
    }

    // Thu hoạch sản phẩm hằng ngày từ tất cả vật nuôi
    public List<Product> harvestDaily() {
        List<Product> res = new ArrayList<>();
        for (Animal a : animals) res.addAll(a.produceDaily());
        return res;
    }

    // Giết mổ heo theo id
    public Meat slaughterPig(String id, double meatPricePerKg) {
        Animal a = findById(id);
        if (a instanceof Pig) {
            return ((Pig) a).slaughter(meatPricePerKg);
        }
        return null;
    }

    // Thống kê: đếm theo loại
    public Map<String, Long> countByType() {
        return animals.stream().collect(Collectors.groupingBy(Animal::getType, Collectors.counting()));
    }

    // Thống kê: trung bình cân nặng theo loại
    public Map<String, Double> avgWeightByType() {
        Map<String, DoubleSummaryStatistics> stats = animals.stream()
                .collect(Collectors.groupingBy(Animal::getType,
                        Collectors.summarizingDouble(a -> a.getWeightKg())));
        Map<String, Double> result = new LinkedHashMap<>();
        for (Map.Entry<String, DoubleSummaryStatistics> e : stats.entrySet()) {
            result.put(e.getKey(), e.getValue().getAverage());
        }
        return result;
    }

    public void clear() { animals.clear(); }

    public List<Animal> getInternalList() { return animals; } // dùng cho Storage
}
