package semester1.practice14.task37;

import java.util.*;

public class ProductRegistry {
    private final Map<String, Double> productPrices = new HashMap<>();
    private final NavigableMap<Double, List<String>> priceIndex = new TreeMap<>();
    public void addProduct(String sku, double price) {
        if (sku == null || sku.isBlank()) {
            return;
        }
        Double oldPrice = productPrices.put(sku, price);
        if (oldPrice != null) {
            List<String> oldList = priceIndex.get(oldPrice);
            if (oldList != null) {
                oldList.remove(sku);
                if (oldList.isEmpty()) {
                    priceIndex.remove(oldPrice);
                }
            }
        }
        priceIndex.computeIfAbsent(price, p -> new ArrayList<>()).add(sku);
    }
    public Double getPriceBySku(String sku) {
        return productPrices.get(sku); // O(1)
    }
    public NavigableMap<Double, List<String>> findByPriceRange(double minPrice, double maxPrice) {
        return priceIndex.subMap(minPrice, true, maxPrice, true); // O(log n)
    }

}

