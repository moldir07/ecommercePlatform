import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Data pool: keeps all products in one place
public class Store {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        if (!products.contains(product)) { // uses equals()
            products.add(product);
        }
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    // Searching by part of the name
    public List<Product> searchByName(String text) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(text.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    // Filtering by category
    public List<Product> filterByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                result.add(p);
            }
        }
        return result;
    }

    // Filtering by maximum price
    public List<Product> filterByMaxPrice(double maxPrice) {
        List<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getPrice() <= maxPrice) {
                result.add(p);
            }
        }
        return result;
    }

    // Sorting
    public List<Product> sortByPrice() {
        List<Product> result = getProducts();
        result.sort(Comparator.comparingDouble(Product::getPrice));
        return result;
    }

    public List<Product> sortByName() {
        List<Product> result = getProducts();
        result.sort(Comparator.comparing(Product::getName));
        return result;
    }
}