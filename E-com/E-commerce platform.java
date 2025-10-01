import java.util.*;

class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return price * quantity;
    }

    public void displayProduct() {
        System.out.println(id + " | " + name + " | " + price + " | Qty: " + quantity);
    }
}

class ShoppingCart {
    private List<Product> cart = new ArrayList<>();

    public void addProduct(Product p) {
        cart.add(p);
    }

    public double calculateTotal() {
        double sum = 0;
        for (Product p : cart) {
            sum += p.getTotalPrice();
        }
        return sum;
    }

    public void displayCart() {
        System.out.println("\n===== CART DETAILS =====");
        for (Product p : cart) {
            p.displayProduct();
        }
    }
}

public class EcommerceApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();

        System.out.println("Enter number of products:");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter product id, name, price, quantity:");
            int id = sc.nextInt();
            String name = sc.next();
            double price = sc.nextDouble();
            int qty = sc.nextInt();

            Product p = new Product(id, name, price, qty);
            cart.addProduct(p);
        }

        cart.displayCart();

        double total = cart.calculateTotal();
        double discount = (total > 5000) ? total * 0.1 : 0;  // 10% discount if total > 5000
        double tax = total * 0.05;  // 5% tax
        double finalAmount = total - discount + tax;

        System.out.println("\n===== BILL SUMMARY =====");
        System.out.println("Subtotal: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Tax: " + tax);
        System.out.println("Final Amount Payable: " + finalAmount);
    }
}