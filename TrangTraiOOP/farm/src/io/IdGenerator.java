package io;

import model.*;
import java.util.List;

public class IdGenerator {
    private static int animalSeq = 1000;
    private static int productSeq = 2000;

    public static synchronized String nextAnimalId() {
        return "AN" + (animalSeq++);
    }

    public static synchronized String nextProductId() {
        return "PR" + (productSeq++);
    }

    // Đồng bộ lại sequence sau khi load file (không bắt buộc, nhưng giúp tránh trùng ID)
    public static void bootstrap(List<Animal> animals, List<Product> products) {
        int maxAn = 1000, maxPr = 2000;
        if (animals != null) {
            for (Animal a : animals) {
                String id = a.getId();
                if (id != null && id.startsWith("AN")) {
                    try {
                        maxAn = Math.max(maxAn, Integer.parseInt(id.substring(2)) + 1);
                    } catch (Exception ignored) {}
                }
            }
        }
        if (products != null) {
            for (Product p : products) {
                String id = p.getId();
                if (id != null && id.startsWith("PR")) {
                    try {
                        maxPr = Math.max(maxPr, Integer.parseInt(id.substring(2)) + 1);
                    } catch (Exception ignored) {}
                }
            }
        }
        animalSeq = Math.max(animalSeq, maxAn);
        productSeq = Math.max(productSeq, maxPr);
    }
}
