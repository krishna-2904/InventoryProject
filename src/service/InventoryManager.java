import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class InventoryManager {
    private final List<Product> products = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1); // Unique ID generator

    public synchronized void addProduct(Product p) {
        p.setId(idCounter.getAndIncrement()); // Assign unique ID
        products.add(p);
    }

    public synchronized void updateProduct(Product p) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == p.getId()) {
                products.set(i, p);
                break;
            }
        }
    }

    public synchronized void deleteProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }

    public synchronized List<Product> getProducts() {
        return new ArrayList<>(products);
    }
}
