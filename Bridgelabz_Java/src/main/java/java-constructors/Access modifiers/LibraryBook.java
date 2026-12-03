/*
 * Java Constructors - Access Modifiers
 * Problem: Library Book Access
 * Create a Book class with public title, protected author, and private price.
 * Use getter/setter for price and demonstrate access in a subclass.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Book {
    public String title;     // public - accessible everywhere
    protected String author; // protected - accessible in subclass
    private double price;    // private - needs getter/setter

    // Setter for price
    public void setPrice(double price) {
        this.price = price;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }
}

class EBook extends Book {
    double fileSizeMB;

    /* Display ebook details */
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + getPrice());
        System.out.println("File Size: " + fileSizeMB + " MB");
    }
}

public class LibraryBook {
    public static void main(String[] args) {
        EBook ebook = new EBook();

        ebook.title = "Java Basics";
        ebook.author = "James Gosling";
        ebook.setPrice(499);
        ebook.fileSizeMB = 5.2;

        ebook.display();
    }
}
