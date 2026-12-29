import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private Shopper shopper;
    private List<Product> products = new ArrayList<>();

    public Order(int id, Shopper shopper) {
        this.id = id;
        this.shopper = shopper;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Shopper getShopper() { return shopper; }
    public void setShopper(Shopper shopper) { this.shopper = shopper; }
    public List<Product> getProducts() { return products; }
    public void setProducts(List<Product> products) { this.products = products; }

    public void addProduct(Product product) { products.add(product); }

    public double getTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Order #" + id + " by " + shopper.getName()
                + ": " + products + ", total: " + getTotal() + " KZT";
    }
}