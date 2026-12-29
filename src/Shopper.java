import java.util.Objects;

public class Shopper {
    private String name;
    private double balance;

    public Shopper(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public boolean canAfford(double amount) { return balance >= amount; }

    @Override
    public String toString() {
        return name + ", balance: " + balance + " KZT";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Shopper)) return false;
        Shopper other = (Shopper) o;
        return Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}