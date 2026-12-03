/*
 * Java Inheritance - Multilevel Inheritance
 * Problem: Food, Fruit, and Mango
 * Create a multilevel chain Food -> Fruit -> Mango with attributes at each level.
 *
 * Author: Dheeraj Buchha
 * Date: 03-10-2026
 */

class Food {
    String name;

    Food(String name) {
        this.name = name;
    }
}

class Fruit extends Food {
    String taste;

    Fruit(String name, String taste) {
        super(name);
        this.taste = taste;
    }
}

class Mango extends Fruit {
    String variety;

    Mango(String name, String taste, String variety) {
        super(name, taste);
        this.variety = variety;
    }

    /* Display mango details */
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Taste: " + taste);
        System.out.println("Variety: " + variety);
    }
}

public class FoodChain {
    public static void main(String[] args) {
        Mango mango = new Mango("Mango", "Sweet", "Alphonso");
        mango.display();
    }
}
