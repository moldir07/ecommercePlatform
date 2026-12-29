import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order {
    private int id;
    private Shopper shopper;
    private List<Product> products = new ArrayList<>();

    public Order(int id, Shopper shopper) {
        this.id = id;
        this.shopper = shopper;
    }

    public int getId() { return id; }
    public Shopper getShopper() { return shopper; }
    public void setShopper(Shopper shopper) { this.shopper = shopper; }
    public List<Product> getProducts() { return new ArrayList<>(products); }

    public void addProduct(Product product) {
        if (product.isAvailable()) {
            products.add(product);
            product.setStockQuantity(product.getStockQuantity() - 1);
        } else {
            System.out.println(product.getName() + " is out of stock");
        }
    }

    public double getTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        String result = "Order #" + id + " by " + shopper.getName() + ":";
        for (Product p : products) {
            result += "\n  - " + p.getName() + " (" + p.getPrice() + " KZT)";
        }
        return result + "\n  Total: " + getTotal() + " KZT";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order)) return false;
        Order other = (Order) o;
        return id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}