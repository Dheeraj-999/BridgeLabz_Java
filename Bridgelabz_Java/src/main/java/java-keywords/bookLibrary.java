/*
 * Java Keywords - static, final, this, instanceof
 * Problem: Book Library System
 * Create a Book class using static for library name, final for ISBN, this in constructor,
 * and instanceof before displaying details.
 *
 * Author: Dheeraj Buchha
 * Date: 30-09-2026
 */

class Book {
    static String libraryName = "Central Library"; // static shared variable
    static int totalBooks = 0;

    String title;
    String author;
    final String isbn; // final unique identifier

    Book(String title, String author, String isbn) {
        this.title = title;   // use this for clarity
        this.author = author;
        this.isbn = isbn;
        totalBooks++;
    }

    // Static method to display library name
    static void displayLibraryName() {
        System.out.println("Library: " + libraryName);
    }

    /* Display book details */
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
    }

    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "James Gosling", "ISBN001");
        Book b2 = new Book("Clean Code", "Robert Martin", "ISBN002");

        Book.displayLibraryName();
        System.out.println();

        if (b1 instanceof Book) {
            b1.display();
        }
        System.out.println();
        if (b2 instanceof Book) {
            b2.display();
        }
        System.out.println("Total Books: " + Book.totalBooks);
    }
}
