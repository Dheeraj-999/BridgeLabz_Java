/*
 * Java Constructors - Instance, Class Variables, Methods
 * Problem: Mobile Store Inventory
 * Create a Mobile class with instance variables brand and price, and a static variable
 * totalMobiles. Use class method to display total mobiles in inventory.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Mobile {
    String brand;              // instance variable
    double price;              // instance variable
    static int totalMobiles = 0; // class variable

    Mobile(String brand, double price) {
        this.brand = brand;
        this.price = price;
        totalMobiles++; // update shared count
    }

    // Instance method displays mobile details
    void display() {
        System.out.println("Brand: " + brand + ", Price: " + price);
    }

    // Class method displays inventory count
    static void showInventory() {
        System.out.println("Total Mobiles in Inventory: " + totalMobiles);
    }

    public static void main(String[] args) {
        Mobile m1 = new Mobile("Samsung", 20000);
        Mobile m2 = new Mobile("Apple", 80000);

        m1.display();
        m2.display();
        Mobile.showInventory();
    }
}
