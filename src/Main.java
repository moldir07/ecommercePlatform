import java.util.List;

public class Main {
    public static void main(String[] args) {
        Store store = new Store();

        // Polymorphism: different subclasses are stored as Product
        Product laptop = new Electronics(1, "Laptop", 350000, 5, 24);
        Product phone = new Electronics(2, "Phone", 200000, 10, 12);
        Product mouse = new Electronics(3, "Mouse", 8000, 0, 6);
        Product hoodie = new Clothing(4, "Hoodie", 15000, 7, "M");
        Product jacket = new Clothing(5, "Jacket", 40000, 3, "L");

        store.addProduct(laptop);
        store.addProduct(phone);
        store.addProduct(mouse);
        store.addProduct(hoodie);
        store.addProduct(jacket);

        print("All products", store.getProducts());
        print("Search: 'ph'", store.searchByName("ph"));
        print("Filter: Clothing", store.filterByCategory("Clothing"));
        print("Filter: up to 40000 KZT", store.filterByMaxPrice(40000));
        print("Sorted by price", store.sortByPrice());
        print("Sorted by name", store.sortByName());

        Shopper aliya = new Shopper("Aliya", 500000);
        Order order = new Order(1, aliya);
        order.addProduct(laptop);
        order.addProduct(mouse);
        order.addProduct(hoodie);

        System.out.println("\n" + order);
        System.out.println(aliya.getName() + " can pay: " + aliya.canAfford(order.getTotal()));

        // equals() and hashCode()
        Product sameLaptop = new Electronics(1, "Laptop", 350000, 5, 24);
        System.out.println("\nlaptop equals sameLaptop: " + laptop.equals(sameLaptop));
        System.out.println("Same hashCode: " + (laptop.hashCode() == sameLaptop.hashCode()));
        System.out.println("laptop equals phone: " + laptop.equals(phone));
    }

    private static void print(String title, List<Product> list) {
        System.out.println("\n--- " + title + " ---");
        for (Product p : list) {
            System.out.println(p); // calls the right toString()
        }
    }
}