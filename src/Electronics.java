// Inheritance: Electronics is a Product
public class Electronics extends Product {
    private int warrantyMonths;

    public Electronics(int id, String name, double price, int stockQuantity, int warrantyMonths) {
        super(id, name, price, stockQuantity);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() { return warrantyMonths; }
    public void setWarrantyMonths(int warrantyMonths) { this.warrantyMonths = warrantyMonths; }

    @Override
    public String getCategory() { return "Electronics"; }

    @Override
    public String toString() {
        return super.toString() + ", warranty: " + warrantyMonths + " months";
    }
}