/*
 * Java Constructors - Instance, Class Variables, Methods
 * Problem: Book Library Counter
 * Create a Book class with instance variables title and author, and a static variable
 * totalBooks. Display book details and total books using class method.
 *
 * Author: Dheeraj Buchha
 * Date: 29-09-2026
 */

class Book {
    String title;           // instance variable
    String author;          // instance variable
    static int totalBooks = 0; // class variable

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        totalBooks++; // track total books
    }

    // Instance method to display book details
    void display() {
        System.out.println("Title: " + title + ", Author: " + author);
    }

    // Class method to display total count
    static void displayTotalBooks() {
        System.out.println("Total Books: " + totalBooks);
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java Programming", "James Gosling");
        Book b2 = new Book("Clean Code", "Robert Martin");
        Book b3 = new Book("Effective Java", "Joshua Bloch");

        b1.display();
        b2.display();
        b3.display();
        Book.displayTotalBooks(); // show class variable
    }
}
