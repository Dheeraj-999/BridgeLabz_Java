/*
 * Java Keywords - static, final, this, instanceof
 * Problem: Product Inventory System
 * Create a Product class using static for store name, final for product ID,
 * this in constructor, and instanceof before displaying details.
 *
 * Author: Dheeraj Buchha
 * Date: 30-09-2026
 */

class Product {
    static String storeName = "Mega Store"; // static shared variable
    static int totalProducts = 0;

    String productName;
    double price;
    final int productId; // final - cannot be changed

    Product(String productName, double price, int productId) {
        this.productName = productName; // this resolves ambiguity
        this.price = price;
        this.productId = productId;
        totalProducts++;
    }

    // Static method to show total products
    static void displayTotalProducts() {
        System.out.println("Total Products: " + totalProducts);
    }

    /* Display product details */
    void display() {
        System.out.println("Store: " + storeName);
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Product p1 = new Product("Laptop", 55000, 1);
        Product p2 = new Product("Phone", 25000, 2);

        if (p1 instanceof Product) {
            p1.display();
        }
        System.out.println();
        if (p2 instanceof Product) {
            p2.display();
        }
        System.out.println();
        Product.displayTotalProducts();
    }
}
