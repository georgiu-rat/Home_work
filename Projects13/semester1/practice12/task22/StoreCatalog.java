package semester1.practice12.task22;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class StoreCatalog {
    private HashMap<String, Product> productsBySku = new HashMap<>();
    public boolean addProduct(Product p) {
        if (p == null || p.getSku() == null || productsBySku.containsKey(p.getSku())) {
            return false;
        }
        productsBySku.put(p.getSku(), p);
        return true;
    }
    public Product findBySku(String sku) {
        return productsBySku.get(sku);
    }
    public void removeExpensive(double maxPrice) {
        Iterator<Map.Entry<String, Product>> it = productsBySku.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Product> entry = it.next();
            if (entry.getValue().getPrice() > maxPrice) {
                it.remove();
            }
        }
    }
    public double getAveragePrice() {
        if (productsBySku.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Product product : productsBySku.values()) {
            sum += product.getPrice();
        }
        return sum / productsBySku.size();
    }
    public HashMap<String, Product> getProductsCopy() {
        return new HashMap<>(productsBySku);
    }
}

