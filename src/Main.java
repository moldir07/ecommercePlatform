public class Main {
    public static void main(String[] args) {
        Product laptop = new Product("Laptop", 350000, 5);
        Product phone = new Product("Phone", 200000, 10);
        Product mouse = new Product("Mouse", 8000, 0);

        Shopper aliya = new Shopper("Aliya", 500000);
        Shopper daniyar = new Shopper("Daniyar", 150000);

        Order first = new Order(1, aliya);
        first.addProduct(laptop);
        // Add the mouse only if it is in stock
        if (mouse.isAvailable()) {
            first.addProduct(mouse);
        } else {
            System.out.println(mouse.getName() + " is out of stock");
        }

        Order second = new Order(2, daniyar);
        second.addProduct(phone);

        System.out.println(aliya);
        System.out.println(daniyar);
        System.out.println(first);
        System.out.println(second);

        // Compare products
        System.out.println("Is laptop more expensive than phone? "
                + laptop.isMoreExpensiveThan(phone));

        // Compare orders
        if (first.getTotal() > second.getTotal()) {
            System.out.println("Order #1 is bigger");
        } else if (first.getTotal() < second.getTotal()) {
            System.out.println("Order #2 is bigger");
        } else {
            System.out.println("Orders are equal");
        }

        // Check whether shoppers can pay
        System.out.println(aliya.getName() + " can pay: " + aliya.canAfford(first.getTotal()));
        System.out.println(daniyar.getName() + " can pay: " + daniyar.canAfford(second.getTotal()));
    }
}