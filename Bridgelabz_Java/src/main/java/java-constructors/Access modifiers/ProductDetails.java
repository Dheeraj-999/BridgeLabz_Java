/*
 * Java Constructors - Access Modifiers
 * Problem: Product Details
 * Create a Product class with public productId, protected productName, and private price.
 * Provide getter/setter for price and access members from another class.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Product {
    public int productId;       // public access
    protected String productName; // protected access
    private double price;       // private access

    // Setter for price
    public void setPrice(double price) {
        this.price = price;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }
}

public class ProductDetails {
    public static void main(String[] args) {
        Product product = new Product();

        product.productId = 1;
        product.productName = "Laptop"; // accessible in same package context
        product.setPrice(55000);

        /* Display product details */
        System.out.println("Product ID: " + product.productId);
        System.out.println("Product Name: " + product.productName);
        System.out.println("Price: " + product.getPrice());
    }
}
