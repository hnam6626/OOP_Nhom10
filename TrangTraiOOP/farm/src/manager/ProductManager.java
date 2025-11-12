package manager;

import model.*;
import java.util.*;
import java.util.stream.Collectors;

public class ProductManager {
    private final List<Product> products = new ArrayList<>();

    public void add(Product p) { if (p != null) products.add(p); }

    public boolean removeById(String id) {
        return products.removeIf(p -> p.getId().equalsIgnoreCase(id));
    }

    public List<Product> listAll() { return new ArrayList<>(products); }

    public List<Product> searchByName(String keyword, boolean approximate) {
        if (keyword == null) return Collections.emptyList();
        String kw = keyword.trim().toLowerCase();
        return products.stream()
                .filter(p -> approximate ? p.getName().toLowerCase().contains(kw)
                                         : p.getName().equalsIgnoreCase(kw))
                .collect(Collectors.toList());
    }

    public Map<String, Long> countByType() {
        return products.stream()
                .collect(Collectors.groupingBy(Product::getType, Collectors.counting()));
    }

    public double totalRevenue() {
        double sum = 0;
        for (Product p : products) sum += p.revenue();
        return sum;
    }

    public void addAll(List<Product> ps) {
        if (ps != null) products.addAll(ps);
    }

    public void clear() { products.clear(); }

    public List<Product> getInternalList() { return products; } // cho Storage
}
