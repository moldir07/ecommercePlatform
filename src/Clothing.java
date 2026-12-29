// Inheritance: Clothing is a Product
public class Clothing extends Product {
    private String size;

    public Clothing(int id, String name, double price, int stockQuantity, String size) {
        super(id, name, price, stockQuantity);
        this.size = size;
    }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    @Override
    public String getCategory() { return "Clothing"; }

    @Override
    public String toString() {
        return super.toString() + ", size: " + size;
    }
}